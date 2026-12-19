package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.mechanisms.TestServo;

@TeleOp
public class useServo extends OpMode {

    TestServo bench = new TestServo();

    @Override
    public void init() {
    bench.init(hardwareMap);
    }

    @Override
    public void loop() {

        bench.setServoPos(gamepad1.right_trigger);
        bench.setServoRot(gamepad1.left_trigger);


    if(gamepad1.a){
        bench.setServoPos(0);
    }
    else {
        bench.setServoPos(1.0);
    }

    if(gamepad1.b){
        bench.setServoRot(1.0);
    }
    else{bench.setServoRot(0);}
    }
}
