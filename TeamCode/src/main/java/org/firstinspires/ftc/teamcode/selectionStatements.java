package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
@Disabled
@TeleOp
public class selectionStatements extends OpMode {
    @Override
    public void init(){

    }
    @Override
    public void loop(){
        boolean aButton=gamepad1.a;
        float ms=1;
    if(!aButton){
        ms*=0.5;
    }
    }
}
