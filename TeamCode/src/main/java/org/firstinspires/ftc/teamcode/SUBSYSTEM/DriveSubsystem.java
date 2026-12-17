package org.firstinspires.ftc.teamcode.SUBSYSTEM;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

public class DriveSubsystem extends SubsystemBase {

    public DcMotorEx backLeft;
    public DcMotorEx backRight;
    public DcMotorEx frontLeft;
    public DcMotorEx frontRight;

    private IMU imu;

    public void init(HardwareMap hardwareMap) {

        backLeft = hardwareMap.get(DcMotorEx.class, "bl");

        backRight = hardwareMap.get(DcMotorEx.class, "br");

        frontLeft = hardwareMap.get(DcMotorEx.class, "fl");

        frontRight = hardwareMap.get(DcMotorEx.class, "fr");

        //set their names ^

        backLeft.setDirection(DcMotorSimple.Direction.FORWARD);

        backRight.setDirection(DcMotorSimple.Direction.REVERSE);

        frontLeft.setDirection(DcMotorSimple.Direction.FORWARD);

        frontRight.setDirection(DcMotorSimple.Direction.REVERSE);

        //set their direction ^

        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        //encoder stuff

        backRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        backLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        frontRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        frontLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        imu = hardwareMap.get(IMU.class,"imu");

    }

    public void drive (double forward, double strafe, double rotate){

        forward = Math.pow(forward, 1);
        strafe  = Math.pow(strafe,  1);
        rotate  = Math.pow(rotate,  1);


        double fl = forward + strafe + rotate;
        double bl = forward - strafe + rotate;
        double fr = forward - strafe - rotate;
        double br = forward + strafe - rotate;

        double max = Math.max(Math.abs(fl), Math.max(Math.abs(bl), Math.max(Math.abs(fr), Math.abs(br))));

        if (max > 1.0)
        {
            fl /= max;
            bl /= max;
            fr /= max;
            br /= max;}

        frontLeft.setPower(fl);
        frontRight.setPower(fr);
        backLeft.setPower(bl);
        backRight.setPower(br);

    }




}
