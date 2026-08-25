package org.firstinspires.ftc.teamcode.pedropathing;

import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.InstantCommand;

import org.firstinspires.ftc.teamcode.util.SubsystemContainer;

/**
 * This class contains all robot trajectories
 */
public class Trajectories {
    private final SubsystemContainer container;

    public Trajectories(SubsystemContainer subsystemContainer) {
        this.container = subsystemContainer;
    }

    // Example Trajectory
    private Command exampleTrajectory() {
        return new InstantCommand();
    }
}
