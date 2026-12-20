package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.TestBench;
import org.firstinspires.ftc.teamcode.mechanisms.TestBenchIMU;

@TeleOp
public class imuPractice extends OpMode{

    double heading;
    TestBenchIMU bench = new TestBenchIMU();
    TestBench motor = new TestBench();

    @Override
    public void init() {
        bench.init(hardwareMap);
    }

    @Override
    public void loop() {
    heading=bench.heading();
        telemetry.addData("heading", heading);
    if(heading<=0.5 && heading>=-0.5)motor.setMotorSpeed(0.0);
    else if(heading>0.5)motor.setMotorSpeed(-1.0);
    else motor.setMotorSpeed(1.0);
    }
}
