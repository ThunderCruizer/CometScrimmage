package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.SUBSYSTEM.DriveSubsystem;
import org.firstinspires.ftc.teamcode.SUBSYSTEM.FlyWheel_Subsytem;

@Config
@TeleOp(name = "TeleOp")
public class TeleOp1 extends OpMode {

    public DriveSubsystem driveSubsystem = new DriveSubsystem();
    public FlyWheel_Subsytem flyWheelSubsytem = new FlyWheel_Subsytem();

    public static double targetrpm = 1200;

    public static double kP = 0;
    public static double kI = 0;
    public static double kD = 0;
    public static double kF = 1.0;





    @Override
    public void init() {

        driveSubsystem.init(hardwareMap);
        flyWheelSubsytem.init(hardwareMap);

        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());


    }

    @Override
    public void loop() {

        //drivetrain controls
        double drive = -gamepad1.left_stick_y;
        double strafe = gamepad1.left_stick_x;
        double rotate = gamepad1.right_stick_x;

        driveSubsystem.drive(drive,strafe, rotate);

        Boolean shoot = gamepad1.a;


        if(shoot) {
            flyWheelSubsytem.spinUp(targetrpm, kP, kI, kD, kF);
        }
        else{
            flyWheelSubsytem.stop();
        }

        double currentTarget = shoot ? targetrpm : 0;
        double actualRPM = flyWheelSubsytem.getRPM();

        telemetry.addData("Flywheel Enabled", shoot);
        telemetry.addData("Target RPM", currentTarget);
        telemetry.addData("Actual RPM", "%.0f", actualRPM);
        telemetry.addData("RPM Error", "%.0f", currentTarget - actualRPM);
        telemetry.update();

    }
}
