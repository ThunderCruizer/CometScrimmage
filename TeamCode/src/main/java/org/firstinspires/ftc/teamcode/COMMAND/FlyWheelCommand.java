package org.firstinspires.ftc.teamcode.COMMAND;

import com.arcrobotics.ftclib.command.CommandBase;
import org.firstinspires.ftc.teamcode.SUBSYSTEM.FlyWheel_Subsytem;

/** Continuously runs the existing flywheel RPM controller until interrupted. */
public class FlyWheelCommand extends CommandBase {
    private final FlyWheel_Subsytem flywheel;
    private final double targetRPM;
    private final double kP;
    private final double kI;
    private final double kD;
    private final double kF;

    public FlyWheelCommand(FlyWheel_Subsytem flywheel, double targetRPM,
                           double kP, double kI, double kD, double kF) {
        this.flywheel = flywheel;
        this.targetRPM = targetRPM;
        this.kP = kP;
        this.kI = kI;
        this.kD = kD;
        this.kF = kF;
        addRequirements(flywheel);
    }

    @Override
    public void execute() {
        flywheel.spinUp(targetRPM, kP, kI, kD, kF);
    }

    @Override
    public void end(boolean interrupted) {
        flywheel.stop();
    }
}
