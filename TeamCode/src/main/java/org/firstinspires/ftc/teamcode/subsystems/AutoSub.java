package org.firstinspires.ftc.teamcode.subsystems;


import com.pedropathing.math.Pose;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Auto.BlueAuto;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import com.pedropathing.paths.Path;
import com.pedropathing.api.PoseFactory;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.ivy.Command;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.ivy.Command;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.opMode;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;
import com.pedropathing.utils.Timer;


// THIS ENTIRE FILE IS CURRENTLY UNUSED! DON'T WORRY ABOUT THIS YET


public class AutoSub {



    private Follower follower;

    private ShooterSub shooter;
    private PoseFactory p = PoseFactory.degrees();
    public Timer pathTimer = new Timer();
    public AutoStatus autoStatus;

    private final Pose startPose = p.of(0, 0, 0);
    private final Pose shootPose = p.of(65, -132, 90);
    private final Pose pose1 = p.of(30, -130, 90);
    private final Pose parkPose = p.of(12, 96, 90); // TODO
    private final Pose pose2 = p.of(20, -60, 90);
    private final Pose pose3 = p.of(69, 420, 0); // TODO


    private Path goToScore() {
        return line(pose1, shootPose).linear(pose1, shootPose);
    }
    private Path parkPartOne() { return line(shootPose, pose3).linear(shootPose, pose3); }
    private Path parkPartTwo() { return line(pose3, parkPose).linear(pose3, parkPose); }

    private Path startTo1() {
        return line(startPose, pose1).linear(startPose, pose1);
    }
    private Path pose1to2() {
        return line(pose1, pose2).linear(pose1, pose2);
    }

    public void setAutoStatus(AutoStatus status) {
        autoStatus = status;
        pathTimer.reset();
    }

    // private Command autoRoutine() {
    //    return sequential(
    //            follow(follower, auto.startToPose1()),
    //            follow(follower, auto.pose1to2()),
    //            follow(follower, auto.pose2to3())
    //    );
    //}

    private Command autoPartOne() {
        return sequential(
                follow(follower, startTo1()),
                follow(follower, goToScore())
        );
    }

    private Command autoPartTwo() {
        return sequential(
                follow(follower, parkPartOne()),
                follow(follower, parkPartTwo())
        );
    }

    public enum AutoStatus {
        GOING_TO_SHOOT,
        SHOOTING,
        PARKING
    }
    public void statusUpdate(AutoStatus autoStatus) {
        switch (autoStatus) {
            case GOING_TO_SHOOT:
                schedule(autoPartOne());
                follower.update();
                Scheduler.execute();
                setAutoStatus(AutoStatus.SHOOTING);
                break;

            case SHOOTING:
                while (pathTimer.seconds() < 10) {
                    shooter.revFlywheel(true);
                    telemetry.addLine("Shooting...");
                }
                setAutoStatus(AutoStatus.PARKING);
                break;

            case PARKING:
                schedule(autoPartTwo());
                follower.update();
                Scheduler.execute();
        }
    }


}
