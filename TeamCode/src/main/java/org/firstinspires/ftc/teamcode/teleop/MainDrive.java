package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.constants.DriveBaseConstants;
import org.firstinspires.ftc.teamcode.constants.ShooterConstants;
import org.firstinspires.ftc.teamcode.subsystems.DriveBaseSub;
import org.firstinspires.ftc.teamcode.subsystems.IntakeSub;
import org.firstinspires.ftc.teamcode.subsystems.ShooterSub;

@TeleOp
public class MainDrive extends OpMode {

    DriveBaseSub drive = new DriveBaseSub();
    ShooterSub shooter = new ShooterSub();

    IntakeSub intake = new IntakeSub();
    private GoBildaPinpointDriver pinpoint;

    @Override
    public void init() {
        drive.init(hardwareMap);
        shooter.init(hardwareMap);
        intake.init(hardwareMap);

        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, DriveBaseConstants.DB_PINPOINT);
        
        shooter.setPidfCoefficients(
                ShooterConstants.p,
                ShooterConstants.i,
                ShooterConstants.d,
                ShooterConstants.f
        );
    }

    public void start() {
        pinpoint.resetPosAndIMU();
    }


    @Override
    public void loop() {

        /**
         * Big glaring issues that are easy to fix
         * 1. Slow down intake so balls stop falling out (and put a churro there for mechanical fix)
         * 2. Do PID Tuning
         * 3. Pedro pathing
         * 4. Get a working auto SOON so we can get more ranking points
         *      Leave starting position & go to parking zone
         */


        // basic drive control
        float forward = gamepad1.left_stick_y;
        float strafe = gamepad1.left_stick_x;
        float rotate = gamepad1.right_stick_x;


        // odometry
        pinpoint.update();
        double heading = pinpoint.getHeading(AngleUnit.RADIANS);
        drive.zeroOdometry(gamepad1.x, pinpoint);
        drive.driveFieldOriented(forward, strafe, rotate, heading);

        // intake control
        intake.intakeIn(gamepad1.left_trigger * 0.50);
        intake.intakeOut(gamepad1.left_bumper);

        // Shooter Control
        shooter.switchRpm(gamepad1.aWasPressed());
        shooter.revFlywheel(gamepad1.b);

        // PID
        shooter.setPidfCoefficients(
                ShooterConstants.p,
                ShooterConstants.i,
                ShooterConstants.d,
                ShooterConstants.f
        );
        shooter.setVelocity((ShooterConstants.targetRpm / 60) * 28);
        telemetry.addData("RPM: ", (shooter.getTps() / ShooterConstants.tpr) * 60);
        telemetry.addData("Target RPM: ", ShooterConstants.targetRpm);

        // Shooter Feed Control
        shooter.feed((shooter.getTps() / ShooterConstants.tpr) * 60, intake);

    }
}


