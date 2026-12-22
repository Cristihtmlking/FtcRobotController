package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.mechanisms.ColSensorTest;
@Disabled
@TeleOp
public class testCol extends OpMode {

    ColSensorTest bench = new ColSensorTest();
    ColSensorTest.DetectedColor detectedColor;

    @Override
    public void init() {
    bench.init(hardwareMap);
    }

    @Override
    public void loop() {
    detectedColor=bench.detectedColor(telemetry);
    telemetry.addData("color", detectedColor);
    
    }
}
