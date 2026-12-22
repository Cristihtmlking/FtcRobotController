package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.DCTS;
@Disabled
@TeleOp
public class TouchSensorPractice extends OpMode {

    DCTS bench = new DCTS();
    @Override
    public void init(){
    bench.init(hardwareMap);
    }

    @Override
    public void loop(){
    telemetry.addData("Touch sensor state", bench.isTouchSensorPressed());
    if(bench.isTouchSensorPressed())telemetry.addData("Touch sensor state", "pressed");
    else telemetry.addData("Touch sensor state", "released");
    }
}
