package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;

import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.teamcode.hardware.IDriveHardware;
import org.firstinspires.ftc.teamcode.hardware.SwyftDriveV2Hardware;

@TeleOp(name="Drive TeleOp")
@SuppressWarnings("unused")
public class DriveTeleOp extends LinearOpMode {
	@Override
	public void runOpMode() {
		telemetry.addData("Status", "Initialising");
		telemetry.update();

		Gamepad gamepad = gamepad1;

		IDriveHardware driveHardware = new SwyftDriveV2Hardware(hardwareMap, 2.0f);

		ElapsedTime elapsedTime = new ElapsedTime();
		float lastTime = 0.0f;

		telemetry.addData("Status", "Waiting for start");
		telemetry.update();

		waitForStart();

		telemetry.addData("Status", "Starting");
		telemetry.update();

		elapsedTime.reset();
		while (opModeIsActive()) {
			float time = (float) elapsedTime.seconds();
			float deltaTime = time - lastTime;
			lastTime = time;

			driveHardware.drive(gamepad.left_stick_x, gamepad.left_stick_y, gamepad.right_stick_x, deltaTime);

			telemetry.addData("Status", "Running");
			telemetry.update();
		}
	}
}
