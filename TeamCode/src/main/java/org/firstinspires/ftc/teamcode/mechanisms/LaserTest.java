package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.AnalogInput;

@TeleOp(name = "Laser Test")
public class LaserTest extends LinearOpMode {
    @Override
    public void runOpMode() {
        AnalogInput laser = hardwareMap.get(AnalogInput.class, "laser");
        waitForStart();

        while (opModeIsActive()) {
            double volts = laser.getVoltage();
            telemetry.addData("Volts", volts);
            telemetry.addData("Distance (mm)", volts / 3.3 * 1000);
            telemetry.update();
        }
    }
}