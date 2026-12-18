package org.firstinspires.ftc.teamcode.subsystems;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.constants.DriveBaseConstants;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.IMU;

public class DriveBaseSub {

    private DcMotor driveMotorFL, driveMotorFR, driveMotorBL, driveMotorBR;
    private double heading;

    // maybe add a deadband
    private IMU imu;

    public void init(HardwareMap hardwareMap) {
        // hardware mapping
        driveMotorFL = hardwareMap.get(DcMotor.class, DriveBaseConstants.DB_MOTOR_FL);
        driveMotorFR = hardwareMap.get(DcMotor.class, DriveBaseConstants.DB_MOTOR_FR);
        driveMotorBL = hardwareMap.get(DcMotor.class, DriveBaseConstants.DB_MOTOR_BL);
        driveMotorBR = hardwareMap.get(DcMotor.class, DriveBaseConstants.DB_MOTOR_BR);

        // RUN_USING_ENCODER sets it to aim towards target velocity, encoder verifies that it is doing that. You'll probably want this
        // driveMotorFL.setMode((DcMotor.RunMode.RUN_USING_ENCODER));
        // driveMotorFR.setMode((DcMotor.RunMode.RUN_USING_ENCODER));
        //driveMotorBR.setMode((DcMotor.RunMode.RUN_USING_ENCODER));
        // driveMotorBL.setMode((DcMotor.RunMode.RUN_USING_ENCODER));

        driveMotorFL.setDirection(DriveBaseConstants.LEFT_DIR);
        driveMotorBL.setDirection(DriveBaseConstants.LEFT_DIR);
        driveMotorFR.setDirection(DriveBaseConstants.RIGHT_DIR);
        driveMotorBR.setDirection(DriveBaseConstants.RIGHT_DIR);

        // Brake mode
        driveMotorFL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        driveMotorFR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        driveMotorBR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        driveMotorBL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        // This thing may or may not be useful?

        // orientation of robot using the control hub & USB-C port
        // sideways on the wall in our robot
        //imu = hardwareMap.get(IMU.class, "imu"); // THIS CAN BE NAMED SOMETHIME COMPLETELY DIFFERENT!! PLS CHECK!!
        //RevHubOrientationOnRobot revOrientation = new RevHubOrientationOnRobot(
        //        RevHubOrientationOnRobot.LogoFacingDirection.LEFT, // assumes it's on right wall facing inwards
        //        RevHubOrientationOnRobot.UsbFacingDirection.BACKWARD // same as last line
        //);

        //imu.initialize(new IMU.Parameters(revOrientation));

    }

    public void drive(double forward, double strafe, double rotate) {
        //double motorFLPower = forward + strafe + rotate;
        //double motorFRPower = forward - strafe - rotate;
        //double motorBRPower = forward + strafe - rotate;
        //double motorBLPower = forward - strafe + rotate;

        double motorFLPower = forward + strafe + rotate;
        double motorFRPower = -forward - strafe - -rotate;
        double motorBRPower = -forward + strafe - -rotate;
        double motorBLPower = forward - strafe + rotate;


        double maxPower = 1.0;

        // normalize
        maxPower = Math.max(maxPower, Math.abs(motorFLPower));
        maxPower = Math.max(maxPower, Math.abs(motorFRPower));
        maxPower = Math.max(maxPower, Math.abs(motorBRPower));
        maxPower = Math.max(maxPower, Math.abs(motorBLPower));

        driveMotorFL.setPower(motorFLPower / maxPower);
        driveMotorFR.setPower(-motorFRPower / maxPower);
        driveMotorBR.setPower(-motorBRPower / maxPower);
        driveMotorBL.setPower(motorBLPower / maxPower);

    }

    public void driveFieldOriented(double forward, double strafe, double rotate, double heading) {


        // if you think of the unit circle this all makes perfect sense
        double theta = Math.atan2(forward, strafe);
        double radius = Math.hypot(strafe, forward);

        // gets current angle and converts
        theta = AngleUnit.normalizeRadians(theta - -heading);

        // translate polar coordinates back into cartisian coordinates
        double newForward = radius * Math.sin(theta);
        double newStrafe = radius * Math.cos(theta);

        this.drive(newForward, newStrafe, -rotate);
    }

    public void zeroOdometry(boolean x_button, GoBildaPinpointDriver pinpoint) {
        if (x_button) {
            pinpoint.setHeading(0, AngleUnit.RADIANS);
        }
    }

    public void stopDriveBase() {
        driveMotorFL.setPower(0);
        driveMotorFR.setPower(0);
        driveMotorBL.setPower(0);
        driveMotorBR.setPower(0);
    }

}
