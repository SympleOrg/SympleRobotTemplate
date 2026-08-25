package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.Command;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.driveTrain.MecanumDriveSubsystem;
import org.firstinspires.ftc.teamcode.util.SubsystemContainer;
import org.firstinspires.ftc.teamcode.util.TeamColor;

public class AutoRobotController extends RobotControllerBase {

    private final TeamColor teamColor;
    private final SubsystemContainer container;

    private Command autoCommand;

    public AutoRobotController(HardwareMap hMap, Telemetry telemetry, Gamepad driverController, Gamepad actionController, String logFilePrefix, boolean logData, TeamColor teamColor) {
        super(hMap, telemetry, driverController, actionController, logFilePrefix, logData);

        if(teamColor == null) {
            RuntimeException exception = new RuntimeException("Team color cannot be null!");
            this.getDataLogger().addThrowable(exception);
            throw exception;
        }

        this.teamColor = teamColor;

        this.container = new SubsystemContainer(
                new MecanumDriveSubsystem(this.getHardwareMap(), this.getTelemetry(), this.getDataLogger())
        );
    }

    @Override
    public void createKeyBindings() {

    }

    @Override
    public void initialize() {
        // Should initialize autoCommand here
    }

    @Override
    public void initializeLoop() {

    }

    @Override
    public void postInitialize() {
        if (this.autoCommand != null) {
            this.autoCommand.schedule();
        }
    }

    @Override
    public void run() {

    }

    @Override
    public void postRun() {

    }

    public static class Builder extends RobotControllerBase.Builder<Builder> {
        private TeamColor teamColor;

        public Builder() {
            this.logFilePrefix = "Auto";
        }

        public Builder setTeamColor(TeamColor teamColor) {
            this.teamColor = teamColor;
            return this;
        }

        @Override
        protected Builder me() {
            return this;
        }

        @Override
        public AutoRobotController build() {
            return new AutoRobotController(this.hardwareMap, this.telemetry, this.driverController, this.actionController, this.logFilePrefix, this.logData, this.teamColor);
        }
    }
}
