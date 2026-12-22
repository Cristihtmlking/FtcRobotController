package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class DCMot {
    private DcMotor motor;
    private double ticksPerRev;

    public void init(HardwareMap hwMap){
        motor=hwMap.get(DcMotor.class, "motor");
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        motor.setDirection(DcMotorSimple.Direction.FORWARD);

        ticksPerRev=motor.getMotorType().getTicksPerRev();
    }
    public void setMotorSpeed(double speed){
        //(-1.0; 1 .0)
        motor.setPower(speed);
    }
    public double getMotorRevs(){
        return motor.getCurrentPosition()/ticksPerRev;
    }

    public void zeroPowerBeh(DcMotor.ZeroPowerBehavior zPwrBeh){
        motor.setZeroPowerBehavior(zPwrBeh);
    }
}
