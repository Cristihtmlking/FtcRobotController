package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class UseRobotLocOpMode extends OpMode {
    RobotLocationPractice robotLocationPractice= new RobotLocationPractice(0);
    @Override
    public void init(){
        robotLocationPractice.setAngle(0);
        robotLocationPractice.setX(0);
        robotLocationPractice.setY(0);
    }
    @Override
    public void loop(){
        telemetry.addData("Current Heading", robotLocationPractice.getHeading());
        telemetry.addData("Current Angle", robotLocationPractice.getAngle());
        if(gamepad1.a)
            robotLocationPractice.turnRobot(0.1);
        if(gamepad1.b)
            robotLocationPractice.turnRobot(-0.1);
    if(gamepad1.dpad_right){
        robotLocationPractice.changeX(0.1);
    }
    else if(gamepad1.dpad_left){
            robotLocationPractice.changeX(-0.1);
        }
    else if(gamepad1.dpad_down){
            robotLocationPractice.changeY(-0.1);
        }
        if(gamepad1.dpad_up){
            robotLocationPractice.changeY(0.1);
        }
        telemetry.addData("dpad x axis", robotLocationPractice.getX());
        telemetry.addData("dpad y axis", robotLocationPractice.getY());
    }
}
