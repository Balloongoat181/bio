package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.constants.IntakeConstants;

public class IntakeSub {

    private DcMotor swyftWheels;

    public void init(HardwareMap hardwareMap) {
        swyftWheels = hardwareMap.get(DcMotor.class, IntakeConstants.INTAKE_SWYFT);
    }

    public void intakeIn(double power) { swyftWheels.setPower(-power); }

    public void intakeOut(boolean leftTrigger) {
        if (leftTrigger) {
            swyftWheels.setPower(0.4);
        }
    }
}
