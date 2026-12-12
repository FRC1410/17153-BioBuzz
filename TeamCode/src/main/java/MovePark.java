import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Subsystem.Drivetrain;

@Autonomous
public class MovePark extends LinearOpMode {
    private final Drivetrain drivetrain = new Drivetrain();

    @Override
    public void runOpMode() throws InterruptedException {
        this.drivetrain.init(hardwareMap);
        drivetrain.mechanumDrive(1,1,0,false);
        sleep(1000);
        drivetrain.mechanumDrive(0,0,0,false);
    }
}
