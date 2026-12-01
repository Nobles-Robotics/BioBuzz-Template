package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;


@TeleOp(name = "MainTeleOp", group = "TeleOp")
public class MainTeleOp extends LinearOpMode {

    @Override
    public void runOpMode() {
        // Get and initialize motors
        DcMotor motor = hardwareMap.get(DcMotor.class, "motor");

        // Wait for "Start" to be pressed on the driver station
        waitForStart();

        // This is the main "loop" of the teleop and what runs every "loop"
        while (opModeIsActive()) {
            if (gamepad1.xWasPressed()) {
                motor.setPower(1);
            }
            if (gamepad1.yWasPressed()) {
                motor.setPower(-1);
            }
            if (gamepad1.aWasPressed()) {
                motor.setPower(0);
            }

            telemetry.addLine("hello world");
            telemetry.update();
        }
    }
}
