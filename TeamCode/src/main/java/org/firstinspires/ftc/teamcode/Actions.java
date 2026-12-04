package org.firstinspires.ftc.teamcode;


import com.pedropathing.math.Pose;

public interface Actions {
    Pose getStartPose();
    String GetMessage();

    void update();
    boolean isComplete();

}
