package org.firstinspires.ftc.teamcode.Util;

public class IDs {
    public static final String FRONT_LEFT_MOTOR_ID = "0";
    public static final String BACK_LEFT_MOTOR_ID = "2";
    public static final String FRONT_RIGHT_MOTOR_ID = "3";
    public static final String BACK_RIGHT_MOTOR_ID = "4";
    public static final String CONTROL_HUB_IMU = "IMU";
    public interface Turret{
        String TURRET_SPIN_MOTOR_ID = "Turret Spin"; // runs the thing that makes the shooty spinny thing spin
        String TURRET_MOTOR_ID = "Turret"; // runs the shooty spinny thing
        String HOOD_SERVO_ID = "Hood";
    }

    public interface Vision{
        String CAM_ID = "Webcam 1";
    }


    public static final String INTAKE_MOTOR_ID = "Intake";
}
