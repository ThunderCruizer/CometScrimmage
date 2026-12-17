package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.SUBSYSTEM.DriveSubsystem;
import org.firstinspires.ftc.teamcode.SUBSYSTEM.FlyWheel_Subsytem;

@TeleOp(name = "TeleOp")
public class TeleOp1 extends OpMode {

    public DriveSubsystem driveSubsystem = new DriveSubsystem();
    public FlyWheel_Subsytem flyWheelSubsytem = new FlyWheel_Subsytem();

    public double rpm = 1200;
    public double kP = 0;
    public double kI = 0;
    public double kD = 0;
    public double kF = 0;





    @Override
    public void init() {

        driveSubsystem.init(hardwareMap);
        flyWheelSubsytem.init(hardwareMap);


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
            flyWheelSubsytem.spinUp(rpm, kP, kI, kD, kF);
        }
        else{
            flyWheelSubsytem.spinUp(0,kP, kI, kD, kF);
        }

    }
}
