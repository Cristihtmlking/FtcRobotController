package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.mechanisms.DCMot;
@Disabled
@TeleOp
public class DcMotorPractice extends OpMode {

    DCMot bench = new DCMot();
    DCMot motor = new DCMot();

    @Override
    public void init() {
        bench.init(hardwareMap);
    }

    @Override
    public void loop() {
        bench.setMotorSpeed(0.1);

       // if (gamepad1.y) {
          //  bench.zeroPowerBeh(DcMotor.ZeroPowerBehavior.BRAKE);
        //}
        //if (gamepad1.x) {
            bench.zeroPowerBeh(DcMotor.ZeroPowerBehavior.FLOAT);
        //}
    }
}