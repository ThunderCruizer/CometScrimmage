package org.firstinspires.ftc.teamcode.SUBSYSTEM;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

/** Basic servo-operated transfer gate. */
public class TransferSubsystem extends SubsystemBase {
    private final Servo transferServo;

    private static final double SERVO_CLOSED_POSITION = 0.3;
    private static final double SERVO_OPEN_POSITION = 0.48;

    public TransferSubsystem(HardwareMap hardwareMap) {
        transferServo = hardwareMap.get(Servo.class, "transfer");
    }

    public void open() {
        transferServo.setPosition(SERVO_OPEN_POSITION);
    }

    public void close() {
        transferServo.setPosition(SERVO_CLOSED_POSITION);
    }
}
