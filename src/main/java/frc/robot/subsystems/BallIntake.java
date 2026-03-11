package frc.robot.subsystems;

import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.controls.StaticBrake;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.units.measure.LinearVelocity;
import edu.wpi.first.wpilibj2.command.Subsystem;
import frc.robot.Constants.HardwareConstants;
import frc.robot.generated.TunerConstants;

import java.io.ObjectInputFilter.Config;
//import com.revrobotics.config.SparkBaseConfig;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.units.measure.*;
import static edu.wpi.first.units.Units.*;


import edu.wpi.first.wpilibj2.command.Subsystem;

public class BallIntake implements Subsystem {
    public static TalonFX algaeIntakeTop = new TalonFX(HardwareConstants.ALGAETOP_CAN);
    public static TalonFX algaeIntakeBottom = new TalonFX(HardwareConstants.ALGAEBOTTOM_CAN);
    /*public BallIntake(){
        algaeIntake = new SparkMax(9, MotorType.kBrushed);
    }*/
    //public static final LinearVelocity SPEED = MetersPerSecond.of(4.73);
    //public static final double SPEED = TunerConstants.kSpeedAt12Volts.in(MetersPerSecond); // kSpeedAt12Volts

    public static int TopOn = -1;
    public static int BottomOn = -1;
    public void setIntakeVelocity(double speed){
        algaeIntakeTop.set(speed);
        algaeIntakeBottom.set(speed);
       
    }


    public void ballin(){
        if (TopOn > 0)    
            algaeIntakeTop.set(50);
        if (BottomOn > 0)
            algaeIntakeBottom.set(1);
    }

    public void ballout(){
        if (TopOn > 0)    
            algaeIntakeTop.set(-50);
        if (BottomOn > 0)
            algaeIntakeBottom.set(-1);
    } 
    public void ballstop(){
        algaeIntakeTop.set(0);
        algaeIntakeBottom.set(0);
    
    }
    public void TopPower(){
        TopOn = -TopOn;
    }
    public void BottomPower(){
        BottomOn = -BottomOn;
    }
}
