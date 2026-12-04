
package org.firstinspires.ftc.teamcode;


import com.pedropathing.utils.Timer;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class RobotHardware {
   // public Limelight3A limelight;
    public DcMotorEx shooterMotor;
   // public DcMotor shooterIntakeMotor;

    public OpMode myOpMode;

    public double power = 200 ;
   private DcMotorEx intakeMotor;
    private DcMotor transferIn = null;
    private DcMotor transferUp = null;
    private Timer shooterTimer;
    private boolean isShooterStarted = false;


    // ---- INITS ----



    public RobotHardware(OpMode opmode) {
        myOpMode = opmode;
        init();
    }

    private void init() {
        initMotors();
        //initLimelight();
        myOpMode.telemetry.addData(">", "Hardware Initialized");
        myOpMode.telemetry.update();
        shooterTimer = new Timer();
    }



    // ---------------- MOTORS ----------------
    private void initMotors() {
        intakeMotor   = myOpMode.hardwareMap.get(DcMotorEx.class, "intakeMotor");
        intakeMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        shooterMotor = myOpMode.hardwareMap.get(DcMotorEx.class, "shooterMotor");
        shooterMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        transferIn = myOpMode.hardwareMap.get(DcMotor.class, "transferIn");
        transferIn.setDirection(DcMotorSimple.Direction.FORWARD);
        transferUp = myOpMode.hardwareMap.get(DcMotor.class, "transferUp");
        transferUp.setDirection(DcMotor.Direction.FORWARD);

        // shooterIntakeMotor = myOpMode.hardwareMap.get(DcMotor.class, "shooterIntakeMotor");
       // shooterIntakeMotor.setDirection(DcMotorSimple.Direction.REVERSE);

    }

    public void transferUpOn(){
        transferUp.setPower(1);
    }

    public void transferUpOff(){
        transferUp.setPower(0);
    }

    public void intakeOn() {
        intakeMotor.setVelocity(200, AngleUnit.DEGREES);
        transferIn.setPower(1);
    }
    public void intakeOff() {
        intakeMotor.setPower(0);
        transferIn.setPower(0);
    }
    public void outtakeOn(){
        intakeMotor.setPower(-0.3);
        transferIn.setPower(-0.5);
        transferUp.setPower(-1);

    }
    public void shooterON(){shooterMotor.setPower(0.66);}
    public void shooterOFF(){shooterMotor.setPower(0);}



    // ---------------- LIMELIGHT ----------------
/*    private void initLimelight() {
        limelight = myOpMode.hardwareMap.get(Limelight3A.class, "limelight");
        limelight.start();
    }

    public LLResult getLimelightResult(){
        LLResult llResult = limelight.getLatestResult();
        return llResult;

    } */




    // ---------------- Timers ----------------

    public boolean shootUntilComplete() {
        boolean isComplete;
        boolean isShootTime;
        shooterON();
        if(!isShooterStarted){
            shooterTimer.reset();
            isShooterStarted = true;
        }
        isShootTime = shooterTimer.milliseconds() > 1500;
        isComplete = shooterTimer.milliseconds() > 4000;

        if (isShootTime){
            transferUpOn();
        }
        if(isComplete){
            shooterOFF();
            isShooterStarted = false;
        }
        return isComplete;

    }



    // ---------------- SHOOTER ----------------

    // ---------------- Turret ------------------

}


