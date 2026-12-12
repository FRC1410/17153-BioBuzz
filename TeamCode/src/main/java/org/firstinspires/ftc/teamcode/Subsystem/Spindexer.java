package org.firstinspires.ftc.teamcode.Subsystem;

import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.FORWARD;
import static org.firstinspires.ftc.teamcode.Util.Constants.Turret.TICKS_PER_TURRET_REVOLUTION;
import static org.firstinspires.ftc.teamcode.Util.ID.SPINDEXER_ID;
import static org.firstinspires.ftc.teamcode.Util.ID.SPINSERVOID;
import static org.firstinspires.ftc.teamcode.Util.ID.TRANSFERSERVOID;
import static org.firstinspires.ftc.teamcode.Util.Tuning.*;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Util.PIDController;
import org.firstinspires.ftc.teamcode.Util.RobotStates;
import org.firstinspires.ftc.teamcode.Util.RobotStates.SpindexerStates;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.CRServoImpl;
import com.qualcomm.robotcore.hardware.CRServoImplEx;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.MotorControlAlgorithm;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.ServoImplEx;
import com.qualcomm.robotcore.util.ElapsedTime;

import java.util.concurrent.TimeUnit;

public class Spindexer {
    private DcMotorEx dexter;
    private CRServoImpl spinServo;
    private ServoImplEx transferServo;
    private PIDController dexterController;
    private int pos;
    private int desiredPos = 0;
    private String thingy; //Testing thing for telemetry to put stuff in that's basically it
    private RobotStates.SpindexerStates dexterState;
    private ElapsedTime dexertimer = new ElapsedTime(ElapsedTime.Resolution.SECONDS);

    public void init(HardwareMap hardwareMap){
        this.dexter = hardwareMap.get(DcMotorEx.class, SPINDEXER_ID);
//        this.dexter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(DEXTER_P, DEXTER_I, DEXTER_D, 0.1, MotorControlAlgorithm.PIDF));
//        this.dexter.setPositionPIDFCoefficients(DEXTER_P);
        this.spinServo = hardwareMap.get(CRServoImpl.class, SPINSERVOID);
        this.spinServo.setDirection(FORWARD);
        this.transferServo = hardwareMap.get(ServoImplEx.class, TRANSFERSERVOID);
//        this.dexter.setZeroPowerBehavior();
        this.dexterController = new PIDController(DEXTER_P, DEXTER_I, DEXTER_D);
        this.dexterState = SpindexerStates.P1;
    }

    /**
     * Starts continuous rotation of dexer
     */
    public void run(){
        dexertimer.reset();
        this.dexter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        dexterState = SpindexerStates.ROTATING;

    }

    /**
     * Stops continuous rotation of dexer
     */
    public void stop(){
        dexertimer.reset();
        dexterState = SpindexerStates.NEUTRAL;
    }

    /**
     * Tells the spindexer to go to a desired encoder tick(out of 8192 on a throughbore or 28 if just using the REV motor)
     * @param state this is the state you want the dexer to go to, based off of your statemachine
     */
    public void gotoPos(RobotStates.SpindexerStates state){
        this.dexterState = state;
//        this.dexter.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
//
    }

    /**
     * This is where we actually update the power being sent places based on states changed in other files, with the exception being {@link #gotoPos}
     */
    public void updatePos(){
        if(!(this.dexterState == SpindexerStates.NEUTRAL || this.dexterState == SpindexerStates.ROTATING)) {
//            this.thingy = "hi";
            this.pos = this.dexter.getCurrentPosition() % 8192;
            double targetPos = switch (this.dexterState) {
                case P1 -> 0;
                case P2 -> 2048;
                case P3 -> 4096;
                case P4 -> 6144;
                default -> 0;
            };
//            double calc = dexterController.calculate(
//                    targetPos,
//                    pos / TICKS_PER_TURRET_REVOLUTION
//            );
            double calc;
            double error;
            if (pos - targetPos > 4096) {
                error = targetPos + 8192 - pos;
                calc = error * DEXTER_P;
            } else if (pos - targetPos < -4096) {
                error = -targetPos + 8192 + pos;
                calc = error * DEXTER_P;
            } else {
                error = pos - targetPos;
                calc = -error * DEXTER_P;
            }

            if (Math.abs(error) > 50) {
                this.dexter.setPower(Math.max(-0.5, Math.min(0.5, -calc)));
            } else {
                this.dexter.setPower(0);
            }
//            if (pos == desiredPos) {
//                this.dexter.setPower(0);
//            }
        }else{
            //this.thingy = "bongo";
            switch (dexterState){
                case NEUTRAL:
                    this.dexter.setPower(0);
                    this.spinServo.setPower(0);
                    if(this.dexertimer.time() > 0.6) {
                        this.transferServo.setPosition(0.5);
                    }
                    break;
                case ROTATING:
                    this.spinServo.setPower(1);
                    this.transferServo.setPosition(-0.5);
                    if(dexertimer.time() > .6) {
                        this.dexter.setPower(-.7);
                        //this.thingy = "I WOULD ROTATE IF I WORKED BUT NU UH";
                    }

                    this.dexterState = SpindexerStates.P1;

                    break;
            }
        }

    }

    /**
     * Adds telemetry to telemetry. . .
     * @param telemetry feed in your {@link Telemetry} object here
     */
    public void addTelemetry(Telemetry telemetry) {
        telemetry.addData("State", this.dexterState);
        telemetry.addData("Busy", this.dexter.isBusy());
        telemetry.addData("OUTPUT", this.dexter.getPower());
        telemetry.addData("DESIRED", this.dexter.getTargetPosition());
        telemetry.addData("DEBUG", this.transferServo.getPosition());
    }

}
