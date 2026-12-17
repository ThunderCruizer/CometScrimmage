package org.firstinspires.ftc.teamcode.COMMAND;

import com.arcrobotics.ftclib.command.CommandBase;

import org.firstinspires.ftc.teamcode.SUBSYSTEM.FlyWheel_Subsytem;

/** Runs the flywheel controller continuously while scheduled. */
public class FlyWheelCommand extends CommandBase {
    private final FlyWheel_Subsytem flywheel;
    private final double targetRpm;
    private final double kP;
    private final double kI;
    private final double kD;
    private final double kF;

    public FlyWheelCommand(FlyWheel_Subsytem flywheel, double targetRpm,
                           double kP, double kI, double kD, double kF) {
        this.flywheel = flywheel;
        this.targetRpm = targetRpm;
        this.kP = kP;
        this.kI = kI;
        this.kD = kD;
        this.kF = kF;
        addRequirements(flywheel);
    }

    @Override
    public void execute() {
        flywheel.spinUp(targetRpm, kP, kI, kD, kF);
    }

    @Override
    public void end(boolean interrupted) {
        flywheel.stop();
    }
}
