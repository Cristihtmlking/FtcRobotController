package org.firstinspires.ftc.teamcode.mechanisms;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class SensorDistance {

    private SensorDistance distance;

    public void init(HardwareMap hwMap){
        distance = hwMap.get(SensorDistance.class, "sensor_distance");
    }

    public double getDistance(){
        return distance.getDistance();
    }
}
