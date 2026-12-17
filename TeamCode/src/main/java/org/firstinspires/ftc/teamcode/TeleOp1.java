package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.command.button.GamepadButton;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.COMMAND.DriveCommand;
import org.firstinspires.ftc.teamcode.COMMAND.FlyWheelCommand;
import org.firstinspires.ftc.teamcode.SUBSYSTEM.DriveSubsystem;
import org.firstinspires.ftc.teamcode.SUBSYSTEM.FlyWheel_Subsytem;
import org.firstinspires.ftc.teamcode.SUBSYSTEM.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.SUBSYSTEM.TransferSubsystem;

@Config
@TeleOp(name = "TeleOp")
public class TeleOp1 extends CommandOpMode {
    private DriveSubsystem driveSubsystem;
    private FlyWheel_Subsytem flyWheelSubsystem;
    private IntakeSubsystem intakeSubsystem;
    private TransferSubsystem transferSubsystem;
    private GamepadEx gamepad1Ex;

    public static double targetrpm = 2000;
    public static double kP = 0.0002;
    public static double kI = 0;
    public static double kD = 0;
    public static double kF = 1.45;

    private boolean flywheelEnabled = false;
    private boolean intakeRequested = false;

    @Override
    public void initialize() {
//        driveSubsystem = new DriveSubsystem();
        flyWheelSubsystem = new FlyWheel_Subsytem();
        intakeSubsystem = new IntakeSubsystem(hardwareMap);
        transferSubsystem = new TransferSubsystem(hardwareMap);
//        driveSubsystem.init(hardwareMap);
        flyWheelSubsystem.init(hardwareMap);
        gamepad1Ex = new GamepadEx(gamepad1);

        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

//        new DriveCommand(
//                driveSubsystem,
//                () -> (double) -gamepad1.left_stick_y,
//                () -> (double) gamepad1.left_stick_x,
//                () -> (double) gamepad1.right_stick_x
//        ).schedule();

        flyWheelSubsystem.setDefaultCommand(new RunCommand(() -> {
            if (flywheelEnabled) {
                flyWheelSubsystem.spinUp(targetrpm, kP, kI, kD, kF);
            } else {
                flyWheelSubsystem.stop();
            }
        }, flyWheelSubsystem));

        intakeSubsystem.setDefaultCommand(new RunCommand(() -> {
            if (gamepad1.left_trigger > 0.1) {
                intakeSubsystem.outtake();
            } else if (intakeRequested || gamepad1.right_trigger > 0.1) {
                intakeSubsystem.intake();
            } else {
                intakeSubsystem.off();
            }
        }, intakeSubsystem));

        new GamepadButton(gamepad1Ex, GamepadKeys.Button.A)
                .whenPressed(new InstantCommand(() -> {
                    intakeRequested = true;
                    transferSubsystem.open();
                }))
                .whenReleased(new InstantCommand(() -> {
                    intakeRequested = false;
                    transferSubsystem.close();
                }));
        new GamepadButton(gamepad1Ex, GamepadKeys.Button.X)
                .whenPressed(new InstantCommand(() -> flywheelEnabled = true));
        new GamepadButton(gamepad1Ex, GamepadKeys.Button.Y)
                .whenPressed(new InstantCommand(() -> flywheelEnabled = false));
    }

    @Override
    public void run() {
        super.run();

        double currentTarget = flywheelEnabled ? targetrpm : 0;
        double actualRPM = flyWheelSubsystem.getRPM();
        telemetry.addData("Flywheel Enabled", flywheelEnabled);
        telemetry.addData("Target RPM", currentTarget);
        telemetry.addData("Actual RPM", "%.0f", actualRPM);
        telemetry.addData("RPM Error", "%.0f", currentTarget - actualRPM);
        telemetry.update();
    }
}
