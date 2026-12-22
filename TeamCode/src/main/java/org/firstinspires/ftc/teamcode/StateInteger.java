package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.mechanisms.DCTS;
@Autonomous
public class StateInteger extends OpMode {

    DCTS nod = new DCTS();

    enum State{
        WAITFOR_A,
        WAITFOR_B,
        WAITFOR_X,
        FINISHED
    };
State state =State.WAITFOR_A;
    @Override
    public void init() {
        nod.init(hardwareMap);
        state=State.WAITFOR_A;
    }

    @Override
    public void loop() {
        telemetry.addData("state", state);
        switch(state){
            case WAITFOR_A:{
            telemetry.addLine("to exit state press a");
            if(gamepad1.a)state=State.WAITFOR_B;}break;
            case WAITFOR_B:{
            telemetry.addLine("To exit state press b");
            if(gamepad1.b)state=State.WAITFOR_X;}break;
            case WAITFOR_X:{
            telemetry.addLine("To exit state press x");
            if(gamepad1.x)state=State.FINISHED;
            }break;
        default:
                telemetry.addLine("auto state machine finished");
        }
    }
}
