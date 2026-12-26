package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class MecanumD {
    private DcMotor frontLeft, frontRight, backLeft, backRight;

    IMU imu = new IMU();

    public void init(HardwareMap hwMap){
        frontLeft=hwMap.get(DcMotor.class,"front_left_motor");
        frontRight=hwMap.get(DcMotor.class,"front_right_motor");
        backLeft=hwMap.get(DcMotor.class,"back_left_motor");
        backRight=hwMap.get(DcMotor.class,"back_right_motor");
        //left hand is reversed
        frontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        backLeft.setDirection(DcMotorSimple.Direction.REVERSE);

        frontLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

    }

    public void drive(double forward, double strafe, double rotate){
        double frontLeftPower=forward + strafe + rotate;
        double backLeftPower=forward - strafe + rotate;
        double frontRightPower=forward - strafe - rotate;
        double backRightPower=forward +strafe - rotate;

        double maxPower=1.0;
        double maxSpeed=1.0;
         maxPower= Math.max(maxPower, Math.abs(frontLeftPower));
         maxPower= Math.max(maxPower, Math.abs(backLeftPower));
         maxPower= Math.max(maxPower, Math.abs(frontRightPower));
         maxPower= Math.max(maxPower, Math.abs(backRightPower));

        frontLeft.setPower(maxSpeed*frontLeftPower/maxPower);
        frontRight.setPower(maxSpeed*frontRightPower/maxPower);
        backLeft.setPower(maxSpeed*backLeftPower/maxPower);
        backRight.setPower(maxSpeed*backRightPower/maxPower);
    }
    public void driveFieldRelative(double forward, double strafe, double rotate){
        double theta=Math.atan2(forward, strafe);
        double r = Math.hypot(strafe, forward);

        theta = AngleUnit.normalizeRadians(theta - imu.heading()  );


        double newForward = r*Math.sin(theta);
        double newStrafe = r*Math.cos(theta);
        this.drive(newForward, newStrafe, rotate);

    }
}
