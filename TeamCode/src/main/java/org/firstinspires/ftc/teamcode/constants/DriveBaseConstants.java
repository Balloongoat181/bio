package org.firstinspires.ftc.teamcode.constants;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import org.firstinspires.ftc.teamcode.pedro.procedures.PinpointTuner;

public class DriveBaseConstants {

    // Could just have DriveBaseSub link straight to the string and not the var
    public final static String DB_MOTOR_FL = "frontLeft";
    public final static String DB_MOTOR_FR = "frontRight";
    public final static String DB_MOTOR_BL = "backLeft";
    public final static String DB_MOTOR_BR = "backRight";

    public final static String DB_PINPOINT = "pinpoint";

    // directions for strafer db
    public final static DcMotor.Direction LEFT_DIR = DcMotor.Direction.FORWARD;
    public final static DcMotor.Direction RIGHT_DIR = DcMotor.Direction.REVERSE;

}
