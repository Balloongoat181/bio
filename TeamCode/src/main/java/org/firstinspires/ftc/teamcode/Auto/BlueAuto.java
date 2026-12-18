package org.firstinspires.ftc.teamcode.Auto;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.pedropathing.utils.Timer;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import org.firstinspires.ftc.teamcode.constants.ShooterConstants;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.AutoSub;
import org.firstinspires.ftc.teamcode.subsystems.ShooterSub;
import com.pedropathing.paths.Path;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.ivy.Command;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import static com.pedropathing.ivy.groups.Groups.sequential;

@Autonomous
public class BlueAuto extends OpMode {


    private Follower follower;
    private ShooterSub shooter = new ShooterSub();
    private final PoseFactory p = PoseFactory.degrees();
    private Pose robotPose;
    private Timer pathTimer = new Timer();
    private AutoSub autoSub = new AutoSub();
    private AutoSub.AutoStatus autoStatus;
    private final Pose startPose = p.of(0, 0, 0);
    private final Pose shootPose = p.of(65, -134, 90); // Robot will go here from pose1

    // I know the following is very bad naming convention
    private final Pose pose1 = p.of(30, -130, 90); // Robot will go here from start position
    private final Pose pose3 = p.of(65, -10, 0); // Robot will go here from shootPose

    private final Pose parkPose = p.of(3, -10, 90); // Robot will go here from pose3
    private final Pose pose2 = p.of(20, -60, 90);


    private Path goToScore() {
        return line(pose1, shootPose).linear(pose1, shootPose);
    }
    private Path park() {
        return line(startPose, parkPose).linear(shootPose, parkPose);
    }
    private Path startTo1() {
        return line(startPose, pose1).linear(startPose, pose1);
    }
    private Path pose1to2() {
        return line(pose1, pose2).linear(pose1, pose2);
    }
    private Path parkPartOne() { return line(shootPose, pose3).linear(shootPose, pose3); }
    private Path parkPartTwo() { return line(pose3, parkPose).linear(pose3, parkPose); }

    private Command autoPartOne() {
        return sequential(
                follow(follower, startTo1()),
                follow(follower, goToScore())
        );
    }

    private Command autoPartTwo() { // The coordinates for this guy are wrong, pls fix that
        return sequential(
                follow(follower, parkPartOne()),
                follow(follower, parkPartTwo())
        );
    }


    @Override
    public void init() {
        Scheduler.reset();
        shooter.init(hardwareMap);
        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();
    }


    @Override
    public void start() {
        schedule(autoPartOne());
    }


    @Override
    public void loop() {

        follower.update();

        while (pathTimer.seconds() < 9) { // This is way too much time, shorten down to maybe like 6 seconds?
            Scheduler.execute();
            follower.update();

            robotPose = p.of(follower.pose().x(), follower.pose().y(), follower.pose().heading());
            telemetry.addData("X: ", robotPose.y());
            telemetry.addData("Y: ", robotPose.x());
            telemetry.addData("Heading: ", robotPose.heading());
            telemetry.addData("Time: ", pathTimer.seconds());
        }

        while (pathTimer.seconds() > 9 && pathTimer.seconds() < 16) {
            shooter.revFlywheel(true);
            shooter.setVelocity((ShooterConstants.targetRpm / 60) * 28);
            schedule(autoPartTwo());
        }

        while (pathTimer.seconds() > 16 && pathTimer.seconds() < 28) {
            follower.update();
            Scheduler.execute();

            robotPose = p.of(follower.pose().x(), follower.pose().y(), follower.pose().heading());
            telemetry.addData("X: ", robotPose.y());
            telemetry.addData("Y: ", robotPose.x());
            telemetry.addData("Heading: ", robotPose.heading());
            telemetry.addData("Time: ", pathTimer.seconds());
        }

    }
}
