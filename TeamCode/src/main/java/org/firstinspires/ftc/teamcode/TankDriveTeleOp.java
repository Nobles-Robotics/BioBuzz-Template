package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

/***
 * Example of a 6-wheel Tank Drive TeleOp
 */
@TeleOp(name = "Tank Drive TeleOp", group = "TeleOp")
public class TankDriveTeleOp extends LinearOpMode {

    @Override
    public void runOpMode() {
        // Get and initialize motors
        DcMotor leftFront = hardwareMap.get(DcMotor.class, "leftFront");
        DcMotor leftMiddle = hardwareMap.get(DcMotor.class, "leftMiddle");
        DcMotor leftBack = hardwareMap.get(DcMotor.class, "leftBack");
        DcMotor rightFront = hardwareMap.get(DcMotor.class, "rightFront");
        DcMotor rightMiddle = hardwareMap.get(DcMotor.class, "rightMiddle");
        DcMotor rightBack = hardwareMap.get(DcMotor.class, "rightBack");

        // Reverse right-side motors
        rightFront.setDirection(DcMotor.Direction.REVERSE);
        rightMiddle.setDirection(DcMotor.Direction.REVERSE);
        rightBack.setDirection(DcMotor.Direction.REVERSE);

        // More setup to have the motors brake when not powered
        leftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftMiddle.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightMiddle.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        // Wait for "Start" to be pressed on the driver station
        waitForStart();

        // This is the main "loop" of the teleop and what runs every "loop"
        while (opModeIsActive()) {
            // Get the current gamepad inputs
            double drive = -gamepad1.left_stick_y;
            double turn = gamepad1.right_stick_x;

            // Run calculations to determine power for each side
            double leftPower = drive + turn;
            double rightPower = drive - turn;

            double maxPower = Math.max(Math.abs(leftPower), Math.abs(rightPower));

            if (maxPower > 1.0) {
                leftPower /= maxPower;
                rightPower /= maxPower;
            }

            // Set the power for each motor
            leftFront.setPower(leftPower);
            leftMiddle.setPower(leftPower);
            leftBack.setPower(leftPower);
            rightFront.setPower(rightPower);
            rightMiddle.setPower(rightPower);
            rightBack.setPower(rightPower);

            // Print out the telemetry (information for the driver station)
            telemetry.addData("Left / Right", "%.2f / %.2f", leftPower, rightPower);
            telemetry.update();
        }
    }
}
