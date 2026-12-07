package org.firstinspires.ftc.teamcode.subsystems;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.constants.IntakeConstants;
import org.firstinspires.ftc.teamcode.constants.ShooterConstants;

public class ShooterSub {
    private int targetRPM;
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


    public void shoot(double tps, boolean feederToggle, double trigger, IntakeSub intake) {
        if (trigger != 0) {
            flywheel.setVelocity(tps);

            if (feederToggle) {
                intake.intakeIn(-0.5);
                feeder.setPower(0.5);
            }
        }
        else {
            flywheel.setVelocity(0);
            feeder.setPower(0);
        }
    }

    public void reverseFooder(boolean a_toggle) {
        if (a_toggle) {
            flywheel.setPower(-0.4);
            feeder.setPower(-0.4);
        }
    }

    public double calcRPM(double tpr, int trpm) {
        return (trpm * tpr) / 60;
    }

}