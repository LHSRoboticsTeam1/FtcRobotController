package org.firstinspires.ftc.teamcode;


import com.pedropathing.math.Pose;
import com.pedropathing.utils.Timer;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;

import org.firstinspires.ftc.teamcode.teamPedroPathing.TeamPoses;
import org.lhssa.ftc.teamcode.pedroPathing.HeadingInterpolationType;
import org.lhssa.ftc.teamcode.pedroPathing.PedroMotion;
import org.lhssa.ftc.teamcode.pedroPathing.PedroPather;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TooManyListenersException;

public class HiveUpAction implements Actions {
    private String telemetryMessage;
    private int currentAction = 0;
    private final PedroMotion pedroMotion;
    private final RobotHardware robotHardware;
    private final LimeLightHardware limeLightHardware;
    private boolean isComplete = false;
    private final PedroPather pedroPather;
    private Timer intakeDelayTimer;
    public HiveUpAction(RobotHardware robotHardware, PedroMotion pedroMotion, PedroPather pedroPather, LimeLightHardware limeLightHardware){
        this.robotHardware = robotHardware;
        this.limeLightHardware = limeLightHardware;
        this.pedroMotion = pedroMotion;
        this.pedroPather = pedroPather;
        this.intakeDelayTimer = new Timer();
    }
    @Override
    public String GetMessage() {
        return telemetryMessage;
    }
    @Override
    public Pose getStartPose(){
        return TeamPoses.startHiveUpPose;
    }

    @Override
    public void update() {

        switch (currentAction) {
            case 0:
                robotHardware.intakeOn();
                telemetryMessage = "Shooting";
                if (robotHardware.shootUntilComplete()) {
                    currentAction = 1;
                }
                break;
            case 1:
                telemetryMessage = "transfer Off";
                robotHardware.transferUpOff();
                currentAction = 2;
                break;
            case 2:
                telemetryMessage = "Going to Garden";
                pedroMotion.goPath(pedroPather.pathBetween(HeadingInterpolationType.LINEAR,
                        TeamPoses.startHiveUpPose,
                        TeamPoses.midGardenPose,
                        TeamPoses.endGardenPose
                ));
                if (pedroMotion.isPathComplete()) {
                    currentAction = 3;
                    intakeDelayTimer.reset();
                }
                break;
            case 3:
                if(intakeDelayTimer.seconds() >= 1) {
                    currentAction = 4;
                }
               break;

            case 4:
                telemetryMessage = "Going to Shooting";
                robotHardware.intakeOff();
                pedroMotion.goPath(pedroPather.pathBetween(HeadingInterpolationType.LINEAR,
                        TeamPoses.endGardenPose,
                        TeamPoses.midGardenPose,
                        TeamPoses.startHiveUpPose
                ));

                if (pedroMotion.isPathComplete()) {
                    currentAction = 5;
                }

                break;
            case 5:
                telemetryMessage = "waiting for hive up";
                LLResult llResult = limeLightHardware.getLimelightResult();
                if (llResult.isValid()) {
                    List<Integer> numList = new ArrayList<>();
                    List<LLResultTypes.FiducialResult> fiducialResult = llResult.getFiducialResults();
                    for (LLResultTypes.FiducialResult result : fiducialResult) {
                        numList.add(result.getFiducialId());
                    }
                    telemetryMessage = "Tag IDs" + Arrays.toString(numList.toArray());
                }
                //if (limeLightHardware.getLimelightResult().isValid()) {
                if (llResult.isValid()) {
                    currentAction = 6;
                }
                break;
            case 6:
                telemetryMessage = "Shooting";
                if (robotHardware.shootUntilComplete()) {
                    currentAction = 7;
                }
                break;
            case 7:
                telemetryMessage = "Going to Park";
                pedroMotion.goPath(pedroPather.pathBetween(
                        HeadingInterpolationType.TANGENT,
                        TeamPoses.startHiveUpPose,
                        TeamPoses.midParkPose,
                        TeamPoses.parkPose
                ));
                robotHardware.intakeOff();
                robotHardware.transferUpOff();
                if (pedroMotion.isPathComplete()) {
                    currentAction = 8;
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
