package org.firstinspires.ftc.teamcode.subsystems;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.constants.IntakeConstants;

public class IntakeSub {

    private DcMotor swyftWheels;

    public void init(HardwareMap hardwareMap) {
        swyftWheels = hardwareMap.get(DcMotor.class, IntakeConstants.INTAKE_SWYFT);
    }

    public void intakeIn(double power) {
            swyftWheels.setPower(-power); // maybe have to invert
    }

    public void intakeOut(boolean leftTrigger) {
        if (leftTrigger) {
            swyftWheels.setPower(0.5);
        }
    }

    public void intakeReverse(double power) {
        swyftWheels.setPower(-power);
    }

    public void intakeStop() {
        swyftWheels.setPower(0);
    }
}
