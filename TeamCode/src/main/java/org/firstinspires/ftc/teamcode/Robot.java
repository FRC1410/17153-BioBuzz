package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.Util.ControlScheme.*;
import static org.firstinspires.ftc.teamcode.Util.RobotStates.Turret.HoodStates.UP;
import static org.firstinspires.ftc.teamcode.Util.RobotStates.Turret.HoodStates.HALFWAY;
import static org.firstinspires.ftc.teamcode.Util.RobotStates.Turret.HoodStates.LOW;
import static org.firstinspires.ftc.teamcode.Util.RobotStates.Turret.TurretSpeeds.HALF;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystem.Turret;
import org.firstinspires.ftc.teamcode.Util.ControlScheme;
import org.firstinspires.ftc.teamcode.Util.RobotStates;
import org.firstinspires.ftc.teamcode.Vision.Vision;


import org.firstinspires.ftc.teamcode.Subsystem.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystem.Intake;
import org.firstinspires.ftc.teamcode.Util.ControlScheme;
import org.firstinspires.ftc.teamcode.Util.Toggle;

import org.firstinspires.ftc.teamcode.Subsystem.Spindexer;
import org.firstinspires.ftc.teamcode.Util.ControlScheme;
import org.firstinspires.ftc.teamcode.Util.RobotStates;

@TeleOp
public class Robot extends OpMode {
    private final Spindexer dexter = new Spindexer();
    private final Drivetrain drivetrain = new Drivetrain();
    private final ControlScheme controlScheme = new ControlScheme();

    private final Turret turret = new Turret();
    private Vision vision;
    private final Intake intake = new Intake();

    @Override
    public void init() {
        ControlScheme.initDriver(gamepad1);
        ControlScheme.initOperator(gamepad2);

        this.drivetrain.init(hardwareMap);

        this.intake.init(hardwareMap);
        this.vision = new Vision(hardwareMap);
        telemetry.update();
        turret.init(hardwareMap, vision, telemetry);
        ControlScheme.initDriver(gamepad1);
        ControlScheme.initOperator(gamepad2);
        this.dexter.init(hardwareMap);
    }
    public void doTelemetry() {
//        this.hoodServo.hoodTelem(telemetry);
//        this.shooter.addTelemetry(telemetry);
        this.dexter.addTelemetry(telemetry);
//        this.drivetrain.drivetrainData(telemetry);
        telemetry.update();
    }

    @Override
    public void loop() {
        this.drivetrain.mechanumDrive(
                ControlScheme.DRIVE_STRAFE.get(),
                ControlScheme.DRIVE_FB.get(),
                ControlScheme.DRIVE_ROTATE.get(),
                ControlScheme.DRIVE_SLOW_MODE.get()
        );

        this.intake.runIntake(ControlScheme.INTAKE_IN.get() - ControlScheme.INTAKE_OUT.get());
        if (Math.abs(ControlScheme.SPIN_TURRET_Y.get()) + Math.abs(ControlScheme.SPIN_TURRET_X.get()) > 0.1){
            this.turret.setTargetPos(
//                Math.max(Math.min(
                    (Math.atan2(
                            ControlScheme.SPIN_TURRET_Y.get(), ControlScheme.SPIN_TURRET_X.get()
                    ) / (Math.PI * 2))
//                ,1), -1)
            ); // Div by 2pi to turn radians into revolutions
        }
        this.turret.visionLoop();
        this.turret.goToTargetPos();


        if(ControlScheme.SHOOT_TURRET.get()> 0.05 ){
            if(ControlScheme.SHOOT_TURRET.get() < .51){
                this.turret.shootTurret(HALF);
            }else{
                this.turret.shootTurret(RobotStates.Turret.TurretSpeeds.FULL);
            }
        }else{
            this.turret.shootTurret(RobotStates.Turret.TurretSpeeds.STOP);
        }

        this.dexter.updatePos();
        if(DEXTER_P1.get()){
            System.out.println("HI");
            this.dexter.gotoPos(RobotStates.SpindexerStates.P1);
        }
        if(DEXTER_P2.get()){
            System.out.println("HEWO");
            this.dexter.gotoPos(RobotStates.SpindexerStates.P2);
        }
        if(DEXTER_P3.get()){
            System.out.println("WEEEE");
            this.dexter.gotoPos(RobotStates.SpindexerStates.P3);
        }
        if(DEXTER_P4.get()){
            System.out.println("WA");
            this.dexter.gotoPos(RobotStates.SpindexerStates.P4);
        }
        if(DEXTER_RUN.get()){
            this.dexter.run();
        }
        if(DEXTER_STOP.get()){
            this.dexter.stop();
        }
        doTelemetry();

        if(TURRET_HOOD_HIGH.get()){
            this.turret.setHoodServoPos(UP);
        }
        if(TURRET_HOOD_HALF.get()){
            this.turret.setHoodServoPos(HALFWAY);
        }
        if(TURRET_HOOD_LOW.get()){
            this.turret.setHoodServoPos(LOW);
        }
    }
}