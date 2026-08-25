package org.firstinspires.ftc.teamcode.util;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class SympleServo extends ServoEx {

    /**
     * The main constructor for the ServoEx object.
     * @param hwMap hardwareMap
     * @param id the ID of the servo as configured
     * @param min the minimum angle of the servo in the specified angle unit (when the servo is set to 0)
     * @param max the maximum angle of the servo in the specified angle unit (when the servo is set to 1)
     */
    public SympleServo(HardwareMap hwMap, String id, double min, double max) {
        super(hwMap, id, min, max);
    }

    /**
     *
     * @param hwMap hardwareMap
     * @param id the ID of the servo as configured
     * @param range the range of the servo (from when the servo is set to 0 to 1)
     */
    public SympleServo(HardwareMap hwMap, String id, double range) {
        super(hwMap, id, 0.0, range);
    }

    public SympleServo(HardwareMap hwMap, String id) {
        super(hwMap, id);
    }

    public SympleServo() {
        super();
    }

    @Override
    public void disable() {
        this.getController().setServoPwmDisable(this.getPortNumber());
        super.disable();
    }

    public void enable() {
        this.getController().setServoPwmEnable(this.getPortNumber());
    }
}
