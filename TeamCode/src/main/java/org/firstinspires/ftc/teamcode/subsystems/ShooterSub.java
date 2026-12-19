package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.constants.IntakeConstants;
import org.firstinspires.ftc.teamcode.constants.ShooterConstants;

public class ShooterSub {
    private DcMotorEx flywheel;
    private DcMotorEx feeder;

    public void init(HardwareMap hardwareMap) {
        flywheel = hardwareMap.get(DcMotorEx.class, ShooterConstants.SH_FLYWHEEL);
        flywheel.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheel.setDirection(DcMotorSimple.Direction.REVERSE);
        flywheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        feeder = hardwareMap.get(DcMotorEx.class, IntakeConstants.INTAKE_FEEDER);
    }


    // TODO, make it so the shooter can shoot

    public void setVelocity(double tps) {
        flywheel.setVelocity(tps);
    }

    public void reverseFlywheel() {
        flywheel.setPower(-0.4); // may have to invert
    }

    public void reverseFeeder() {
        feeder.setPower(-0.4); // may have to reverse
    }

    public double getTps() {
        return flywheel.getVelocity();
    }

    public void setPidfCoefficients(double p, double i, double d, double f) {
        flywheel.setVelocityPIDFCoefficients(p, i, d, f);
    }

    private int selectedRpm = 3200;

    public void feed(double flywheelRPM, IntakeSub intakeSub) {
        if (ShooterConstants.targetRpm > 0 && flywheelRPM > ShooterConstants.targetRpm - 50) {
            feeder.setPower(0.5);
            intakeSub.intakeIn(0.75);
        } else {
            feeder.setPower(0.0);
        }
    }

    public void switchRpm(boolean a_button) {
        if (a_button) {
            if (selectedRpm == 3200) {
                selectedRpm = 3100;
            } else {
                selectedRpm = 3200;
            }
        }
    }


    /*public void setTargetRpm(int rpm) {
        ShooterConstants.targetRpm = rpm;
    }
**/
    public void revFlywheel(boolean b_button) {
        if (b_button) {
            ShooterConstants.targetRpm = selectedRpm;
        } else {
            ShooterConstants.targetRpm = 1000;
        }
    }

}