package org.firstinspires.ftc.teamcode.autos;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Subsystem.Spindexer;
import org.firstinspires.ftc.teamcode.Subsystem.Turret;
import org.firstinspires.ftc.teamcode.Util.RobotStates;
import org.firstinspires.ftc.teamcode.Vision.Vision;
import org.firstinspires.ftc.teamcode.dynamite.DynOpMode;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@Autonomous
public class BasicAuto extends DynOpMode {
    @Override
    public boolean loadFromUSB() {
        return false;
    }
    @Override
    public String getScriptPath() {
        return "BasicAuto.dyn";
    }
    @Override
    public Follower buildFollower() {
        return Constants.create(hardwareMap);
    }

    Spindexer dexer = new Spindexer();
    Turret turret = new Turret();
    Vision vision;

    @Override
    public void onInit() {
        vision = new Vision(hardwareMap);

        turret.init(hardwareMap,vision,newTelemetry);
        dexer.init(hardwareMap);

        registerJFunc("startShooter",this::spoolSooter);
        registerJFunc("stopShooter",this::stopShooter);

        registerJFunc("runDexer", this::runDexer);
        registerJFunc("stopDexer", this::stopDexer);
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

    @Override
    public void onLoop() {
        dexer.updatePos();
    }
    @Override
    public void updateFollower() {}
}
