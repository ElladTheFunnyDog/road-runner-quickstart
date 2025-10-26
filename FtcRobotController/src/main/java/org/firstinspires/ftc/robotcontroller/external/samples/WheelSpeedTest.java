package org.firstinspires.ftc.robotcontroller.external.samples;

//Import Shit. Not Important
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp(name = "Wheel Speed Test", group = "Test Stuff")
public class WheelSpeedTest extends LinearOpMode {
    private double speed = 0.5;

    private DcMotor wheel1, wheel2;

    @Override
    public void runOpMode() throws InterruptedException
    {
        //Start-Up
        wheel1 = hardwareMap.get(DcMotor.class, "wheel1");
        wheel2 = hardwareMap.get(DcMotor.class, "wheel2");

        wheel1.setDirection(DcMotorSimple.Direction.FORWARD);
        wheel2.setDirection(DcMotorSimple.Direction.REVERSE);

        waitForStart();

        while(opModeIsActive())
        {
            speed += gamepad1.left_stick_x * 0.01;

            //Speed Cap
            if(speed > 1)
                speed = 1;
            else if(speed < 0)
                speed = 0;

            //I AM SPEED! (ok it's not THAT fast)
            wheel1.setPower(speed);
            wheel2.setPower(speed);

            telemetry.update();
        }
    }
}
