package org.firstinspires.ftc.teamcode;

import com.pedropathing.math.Pose;

import org.firstinspires.ftc.teamcode.teamPedroPathing.TeamPoses;
import org.lhssa.ftc.teamcode.pedroPathing.HeadingInterpolationType;
import org.lhssa.ftc.teamcode.pedroPathing.PedroMotion;
import org.lhssa.ftc.teamcode.pedroPathing.PedroPather;

public class HiveDownActions implements Actions{
    private String telemetryMessage;
    private int currentAction = 0;
    private final PedroMotion pedroMotion;
    private final RobotHardware robotHardware;
    private final LimeLightHardware limeLightHardware;
    private boolean isComplete = false;
    private final PedroPather pedroPather;
    public HiveDownActions(RobotHardware robotHardware, PedroMotion pedroMotion, PedroPather pedroPather, LimeLightHardware limeLightHardware){
        this.robotHardware = robotHardware;
        this.limeLightHardware = limeLightHardware;
        this.pedroMotion = pedroMotion;
        this.pedroPather = pedroPather;
    }
    @Override
    public String GetMessage() {
        return telemetryMessage;
    }
    @Override
    public Pose getStartPose(){
        return TeamPoses.startHiveDownPose;
    }
    @Override
    public void update() {

        switch (currentAction){
            case 0:
                telemetryMessage = "waiting for hive to be up";
                if(limeLightHardware.getLimelightResult().isValid()){
                    currentAction = 1;
                }
                break;
            case 1:
                telemetryMessage = "shooting";
                if(robotHardware.shootUntilComplete()){
                    currentAction = 2;
                }
                break;
            case 2:
                telemetryMessage = "going to park";
                pedroMotion.goPath(pedroPather.pathBetween(
                    HeadingInterpolationType.LINEAR,
                        TeamPoses.startHiveDownPose,
                        TeamPoses.parkPose
                ));
                if(pedroMotion.isPathComplete()){
                    currentAction = 3;
                    isComplete = true;
                }

                break;
        }
    }

    @Override
    public boolean isComplete() {
     return isComplete;

    }
}
