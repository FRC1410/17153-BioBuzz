package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.Util.ControlScheme.DEXTER_P1;
import static org.firstinspires.ftc.teamcode.Util.ControlScheme.DEXTER_P2;
import static org.firstinspires.ftc.teamcode.Util.ControlScheme.DEXTER_P3;
import static org.firstinspires.ftc.teamcode.Util.ControlScheme.DEXTER_P4;
import static org.firstinspires.ftc.teamcode.Util.ControlScheme.DEXTER_RUN;
import static org.firstinspires.ftc.teamcode.Util.ControlScheme.DEXTER_STOP;
import static org.firstinspires.ftc.teamcode.Util.Tuning.*;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystem.Spindexer;
import org.firstinspires.ftc.teamcode.Subsystem.Turret;
import org.firstinspires.ftc.teamcode.Util.ControlScheme;
import org.firstinspires.ftc.teamcode.Util.RobotStates;
import org.firstinspires.ftc.teamcode.Util.Toggle;
import org.firstinspires.ftc.teamcode.Vision.Vision;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

@TeleOp
public class PIDTuner extends OpMode {

    private final Spindexer dexter = new Spindexer();
    double[] increments = {0.0001, 0.001, 0.01, 0.1, 1, 10};
    int incrementsIndex = 3;

    @Override
    public void init() {
        ControlScheme.initDriver(gamepad1);
        ControlScheme.initOperator(gamepad2);
        telemetry.update();
        this.dexter.init(hardwareMap);
    }
    public void doTelemetry() {
//        this.hoodServo.hoodTelem(telemetry);
//        this.shooter.addTelemetry(telemetry);
        this.dexter.addTelemetry(telemetry);
//        this.drivetrain.drivetrainData(telemetry);
        telemetry.addLine(
                "P: " + DEXTER_P +
                        "\nIncrement: " + increments[incrementsIndex]
        );
        telemetry.addLine(
                "I: " + DEXTER_I +
                        "\nIncrement: " + increments[incrementsIndex]
        );
        telemetry.addLine(
                "D: " + DEXTER_D +
                        "\nIncrement: " + increments[incrementsIndex]
        );
        telemetry.update();
    }
    @Override
    public void loop() {
        doTelemetry();

        if (gamepad2.yWasPressed()) {
            DEXTER_P += increments[incrementsIndex % 6];
        } else if (gamepad2.aWasPressed()){
            DEXTER_P -= increments[incrementsIndex % 6];
        } else if (gamepad2.bWasPressed()){
            DEXTER_I += increments[incrementsIndex % 6];
        } else if (gamepad2.xWasPressed()){
            DEXTER_I -= increments[incrementsIndex % 6];
        }

        if (gamepad2.rightStickButtonWasPressed()) {
            incrementsIndex += 1;
        } else if (gamepad2.leftStickButtonWasPressed()) {
            incrementsIndex -= 1;
        }


        this.dexter.updatePos();
        if(DEXTER_P1.get()){
            this.dexter.gotoPos(RobotStates.SpindexerStates.P1);
        }
        if(DEXTER_P2.get()){
            this.dexter.gotoPos(RobotStates.SpindexerStates.P2);
        }
        if(DEXTER_P3.get()){
            this.dexter.gotoPos(RobotStates.SpindexerStates.P3);
        }
        if(DEXTER_P4.get()){
            this.dexter.gotoPos(RobotStates.SpindexerStates.P4);
        }
        if(DEXTER_RUN.get()){
            this.dexter.run();
        }
        if(DEXTER_STOP.get()){
            this.dexter.stop();
        }

    }
}