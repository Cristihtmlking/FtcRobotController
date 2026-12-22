package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
@Disabled
@TeleOp
public class RumblePractice extends OpMode {
    //boolean active=0, activeNow;
    double endGameStart;
    boolean isEndGame;
    @Override
    public void init() {

    }

    public void start(){
        endGameStart = getRuntime() + 90;
    }

    @Override
    public void loop() {

        if(endGameStart>=getRuntime() && !isEndGame){gamepad1.rumbleBlips(3); isEndGame=true;}
    /*    activenow=gamepad1.a;
            if(activeNow && !active){gamepad1.rumble(1.0,0,10);
             }
            active=activeNow;*/
    }
}
