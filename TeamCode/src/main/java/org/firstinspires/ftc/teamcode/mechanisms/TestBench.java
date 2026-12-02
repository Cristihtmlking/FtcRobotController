package org.firstinspires.ftc.teamcode.mechanisms;


import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;


public class TestBench {
    private DigitalChannel touchSensor;

    private DcMotor motor;// name it smth obvious and explicit;
    private double ticksPerRev;

    public void init(HardwareMap hwMap){ //needs to match exactly the config page

        touchSensor= hwMap.get(DigitalChannel.class, "touch_sensor");
        touchSensor.setMode(DigitalChannel.Mode.INPUT);


        motor=hwMap.get(DcMotor.class, "motor");
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        motor.setDirection(DcMotorSimple.Direction.FORWARD);

        ticksPerRev=motor.getMotorType().getTicksPerRev();

    }
    public boolean isTouchSensorReleased(){
        return touchSensor.getState();
    }
    public boolean isTouchSensorPressed(){
        return !touchSensor.getState();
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
