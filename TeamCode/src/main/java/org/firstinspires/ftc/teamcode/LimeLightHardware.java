package org.firstinspires.ftc.teamcode;



import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.lhssa.ftc.teamcode.pedroPathing.AllianceColor;

public class LimeLightHardware {
    private final Limelight3A limelight;

    public LimeLightHardware(OpMode opMode, int pipelineNumber){
        limelight = opMode.hardwareMap.get(Limelight3A.class, "limelight");
        limelight.pipelineSwitch(pipelineNumber);

        limelight.start();
    }

    public LLResult getLimelightResult(){
        LLResult llResult;
        llResult = limelight.getLatestResult();
        return llResult;
    }

}