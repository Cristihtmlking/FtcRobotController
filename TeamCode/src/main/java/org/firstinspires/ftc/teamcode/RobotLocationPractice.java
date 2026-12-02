package org.firstinspires.ftc.teamcode;

public class RobotLocationPractice {
    double angle;
    public RobotLocationPractice(double angle){
        this.angle=angle;}
       public double getHeading() {
        double angle = this.angle;
           while (angle > 180)
           {angle -= 360;}
           while (angle<=180)
           {angle+= 360;}
           return angle;
    }

    public void turnRobot(double angleChange){
        angle+=angleChange;
    }
    public void setAngle(double angle){
    this.angle=angle;
    }

    public double getAngle(){

        return this.angle;
    }

    double x;
    public double getX(){
        return this.x;
    }
    public void setX(double x){
        this.x=x;
    }
    public void changeX(double dx){
        x+=dx;
    }
    double y;
    public void setY(double y){
        this.y=y;
    }
    public double getY(){
        return this.y;
    }
    public void changeY(double dy){
        y+=dy;
    }
}
