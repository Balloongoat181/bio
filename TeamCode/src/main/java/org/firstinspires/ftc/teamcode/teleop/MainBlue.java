package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.constants.DriveBaseConstants;
import org.firstinspires.ftc.teamcode.subsystems.DriveBaseSub;
import org.firstinspires.ftc.teamcode.subsystems.IntakeSub;
import org.firstinspires.ftc.teamcode.subsystems.ShooterSub;


@TeleOp
public class MainBlue extends OpMode {
    DriveBaseSub drive = new DriveBaseSub();
    ShooterSub shooter = new ShooterSub();
    IntakeSub intake = new IntakeSub();
    private GoBildaPinpointDriver pinpoint;
    private final double ticksPerRev = 2800;


    private float strafe;
    private float forward;
    private float rotate;
    private double heading;
    private double shooterSpeed;
    private boolean feederToggle;
    private boolean intakeDirToggle;



    @Override
    public void init() {
        drive.init(hardwareMap);
        shooter.init(hardwareMap);
        intake.init(hardwareMap);

        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, DriveBaseConstants.DB_PINPOINT);
    }

    public void start() {
        pinpoint.resetPosAndIMU();
        shooterSpeed = shooter.calcRPM(ticksPerRev, 30);
    }


    @Override
    public void loop() {

        // may have to flip around some values, good luck future me
        forward = gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;
        pinpoint.update();
        heading = pinpoint.getHeading(AngleUnit.RADIANS);

        drive.driveFieldOriented(forward, strafe, rotate, heading);

        feederToggle = gamepad1.b;
        intakeDirToggle = gamepad1.left_bumper;

        if (gamepad1.dpad_down) {
            shooterSpeed -= 1;
        } else if (gamepad1.dpad_up) {
            shooterSpeed += 1;
        }

        telemetry.addData("Shooter Speed: ", shooterSpeed);


        // intake control, left trigger = 1, b button = reverse
        intake.intakeIn(gamepad1.left_trigger*0.75);
        intake.intakeOut(gamepad1.left_bumper);

        // shooter control
        shooter.shoot(shooterSpeed, feederToggle, gamepad1.right_trigger, intake);
        shooter.reverseFooder(gamepad1.a);

        // add a button to allow to driver to zero out odometry pos
        // pinpoint.setHeading(0, AngleUnit.DEGREES);


        // THREADING!!!!
    }
}


