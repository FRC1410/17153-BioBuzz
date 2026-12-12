package org.firstinspires.ftc.teamcode.Util;

public class Tuning {
    public interface Turret{
        double TURRET_SPIN_P = 2.5;
        double TURRET_SPIN_I = 0.0;
        double TURRET_SPIN_D = 0.0;

        double TURRET_AIM_P = 1.0;
        double TURRET_AIM_I = 0.0;
        double TURRET_AIM_D = 0.0;
    }
    public static double DEXTER_P = (double) 8 / 8192;
    public static double DEXTER_I = 0.0;
    public static double DEXTER_D = 0.0;
}
