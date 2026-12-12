package org.firstinspires.ftc.teamcode.autos;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Subsystem.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystem.Spindexer;
import org.firstinspires.ftc.teamcode.Subsystem.Turret;
import org.firstinspires.ftc.teamcode.Util.RobotStates;
import org.firstinspires.ftc.teamcode.Vision.Vision;
import org.firstinspires.ftc.teamcode.dynamite.DynOpMode;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@Autonomous
public class BasicMoveAuto extends DynOpMode {
    @Override
    public boolean loadFromUSB() {
        return false;
    }
    @Override
    public String getScriptPath() {
        return "BasicMoveAuto.dyn";
    }
    @Override
    public Follower buildFollower() {
        return Constants.create(hardwareMap);
    }

    Drivetrain drivetrain = new Drivetrain();
    Spindexer dexer = new Spindexer();
    Turret turret = new Turret();
    Vision vision;

    @Override
    public void onInit() {
        vision = new Vision(hardwareMap);

        turret.init(hardwareMap,vision,newTelemetry);
        drivetrain.init(hardwareMap);
        dexer.init(hardwareMap);

        registerJFunc("startShooter",this::spoolSooter);
        registerJFunc("stopShooter",this::stopShooter);

        registerJFunc("runDexer", this::runDexer);
        registerJFunc("stopDexer", this::stopDexer);

        registerJFunc("moveForward",this::moveDriveForward);
        registerJFunc("stopDrive",this::stopDrive);
    }

    public void spoolSooter(){
        turret.shootTurret(RobotStates.Turret.TurretSpeeds.HALF);
    }
    public void stopShooter(){
        turret.shootTurret(RobotStates.Turret.TurretSpeeds.STOP);
    }

    public void runDexer(){
        dexer.run();
    }
    public void stopDexer(){
        dexer.stop();
    }

    public void moveDriveForward(){
        // DYN CALLS THIS TO MAKE THE ROBOT GO FORWARD
        drivetrain.mechanumDrive(
                0,
                -1, // -1 b/c FTC docs say that stick forward -> stick-y = negative
                0,
                false
        );
    }
    public void stopDrive(){
        drivetrain.mechanumDrive(
                0,
                0,
                0,
                false
        );
    }

    @Override
    public void onLoop() {
        dexer.updatePos();
    }
    @Override
    public void updateFollower() {}
}
