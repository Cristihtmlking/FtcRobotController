package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.DCTS;
import org.firstinspires.ftc.teamcode.mechanisms.TestBenchIMU;
@Disabled
@TeleOp
public class imuPractice extends OpMode{

    double heading;
    TestBenchIMU bench = new TestBenchIMU();
    DCTS motor = new DCTS();

    @Override
    public void init() {
        bench.init(hardwareMap);
    }

    @Override
    public void loop() {
        heading=bench.heading();
        telemetry.addData("heading", heading);
  /*  if(heading<=0.5 && heading>=-0.5)motor.setMotorSpeed(0.0);
    else if(heading>0.5)motor.setMotorSpeed(-1.0);
    else motor.setMotorSpeed(1.0);*/
    }
}
