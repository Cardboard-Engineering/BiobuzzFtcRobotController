package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;

@TeleOp(name="Servo Test TeleOp")
@SuppressWarnings("unused")
public class ServoTestTeleOp extends LinearOpMode {
	@Override
	public void runOpMode() {
		CRServo servo = hardwareMap.get(CRServo.class, "test_servo");

		waitForStart();

		double power = 0.0;
		while (opModeIsActive()) {
			if (gamepad1.dpadLeftWasPressed()) {
				power = -1.0;
			}
			else if (gamepad1.dpadRightWasPressed()) {
				power = 1.0;
			}
			else if (gamepad1.dpadUpWasPressed()) {
				power = 0.0f;
			}
			servo.setPower(power);
		}
	}
}
