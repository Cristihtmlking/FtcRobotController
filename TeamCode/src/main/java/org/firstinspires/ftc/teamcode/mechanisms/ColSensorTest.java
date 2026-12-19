package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;

import org.firstinspires.ftc.robotcontroller.external.samples.SensorColor;
import org.firstinspires.ftc.robotcore.external.Telemetry;

public class ColSensorTest {

    NormalizedColorSensor colSens;

    public enum DetectedColor{
        BLUE,
        RED,
        YELLOW,
        UNKNOWN

    }
    //private SensorColor colSens;

   public void init(HardwareMap hwMap){
        colSens = hwMap.get(NormalizedColorSensor.class, "color_sensor");
        colSens.setGain(1);
    }
    public DetectedColor detectedColor(Telemetry telemetry){
        NormalizedRGBA colors = colSens.getNormalizedColors();
        float normRed, normGreen, normBlue;
        normRed = colors.red/ colors.alpha;
        normGreen = colors.green/ colors.alpha;
        normBlue = colors.blue/ colors.alpha;

        telemetry.addData("Red   = ", normRed);
        telemetry.addData("Green = ", normGreen);
        telemetry.addData("Blue  = ", normBlue);
/*
    R   = > < <
    G/Y = > > <
    B   = < < >

 */
        return DetectedColor.UNKNOWN;
    }


}
