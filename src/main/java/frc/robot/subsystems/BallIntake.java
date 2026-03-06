package frc.robot.subsystems;

import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.controls.StaticBrake;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.Subsystem;
import frc.robot.Constants.HardwareConstants;

import java.io.ObjectInputFilter.Config;
//import com.revrobotics.config.SparkBaseConfig;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.Subsystem;

public class BallIntake implements Subsystem {
    public static TalonFX algaeIntakeTop = new TalonFX(HardwareConstants.ALGAETOP_CAN);
    public static TalonFX algaeIntakeBottom = new TalonFX(HardwareConstants.ALGAEBOTTOM_CAN);
    /*public BallIntake(){
        algaeIntake = new SparkMax(9, MotorType.kBrushed);
    }*/

    public void setIntakeVelocity(double speed){
        algaeIntakeTop.set(speed);
        algaeIntakeBottom.set(speed);
       
    }


    public void ballin(){
        algaeIntakeTop.set(100);
        algaeIntakeBottom.set(3);
    }

    public void ballout(){
        algaeIntakeTop.set(-100);
        algaeIntakeBottom.set(-3);
    } 
    public void ballstop(){
        algaeIntakeTop.set(0);
        algaeIntakeBottom.set(0);
    
    } 
}
