package org.firstinspires.ftc.teamcode.SUBSYSTEM;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

/** Basic two-motor intake with intake, outtake, and off controls. */
public class IntakeSubsystem extends SubsystemBase {
    private final DcMotorEx intakeLeft;
    private final DcMotorEx intakeRight;

    public IntakeSubsystem(HardwareMap hardwareMap) {
        intakeLeft = hardwareMap.get(DcMotorEx.class, "intakeLeft");
        intakeRight = hardwareMap.get(DcMotorEx.class, "intakeRight");

        intakeLeft.setDirection(DcMotorSimple.Direction.FORWARD);
        intakeLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intakeLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        intakeRight.setDirection(DcMotorSimple.Direction.REVERSE);
        intakeRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intakeRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    public void intake() {
        intakeLeft.setPower(1.0);
        intakeRight.setPower(1.0);
    }

    public void outtake() {
        intakeLeft.setPower(-0.8);
        intakeRight.setPower(-0.8);
    }

    public void off() {
        intakeLeft.setPower(0);
        intakeRight.setPower(0);
    }
}
