package frc.robot.Subsystem;

import com.ctre.phoenix6.CANBus;
import spikeslib.dashboard.PublishedField;
import spikeslib.motors.TalonFXWrapper;

public class Arm {
    private final TalonFXWrapper talonFXWrapper;
    private static Arm instance;

    public static Arm GetInstance(){
        if (instance != null){
            return instance;
        }
        instance = new Arm(new TalonFXWrapper(-1, new CANBus("")));
        return instance;
    }

    private Arm(TalonFXWrapper talonFXWrapper){
        this.talonFXWrapper = talonFXWrapper;
    }

}
