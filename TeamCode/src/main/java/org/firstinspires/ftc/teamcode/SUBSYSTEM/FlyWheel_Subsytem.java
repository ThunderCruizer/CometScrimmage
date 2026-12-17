package org.firstinspires.ftc.teamcode.SUBSYSTEM;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.arcrobotics.ftclib.controller.PIDController;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;

public class FlyWheel_Subsytem {

    public DcMotorEx shooter;

    public double max_RPM = 6000;

    private PIDController pid;

    private VoltageSensor voltageSensor;
    public void init(HardwareMap hardwareMap){

        shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        shooter.setDirection(DcMotorSimple.Direction.FORWARD);
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        pid = new PIDController(0,0,0);
    }


    public void spinUp (double rpm, double kP, double kI, double kD, double kF) {


        double targetRPM = rpm;
        double actualRPM = shooter.getVelocity() * 60.0 / 28; // Ticks/rev is 28 for bare motor;

        //Update PID values every tick
        pid.setPID(kP, kI, kD);

        //FeedForward
        double ff = kF * (targetRPM / max_RPM);

        //Voltage Compensation
        double voltageScale = 12.0 / voltageSensor.getVoltage();

        //Clamp
        double power = ff + pid.calculate(actualRPM, targetRPM);


        power *= voltageScale;


        power = Math.max(-1, Math.min(1, power));

        shooter.setPower(power);

    }

}
