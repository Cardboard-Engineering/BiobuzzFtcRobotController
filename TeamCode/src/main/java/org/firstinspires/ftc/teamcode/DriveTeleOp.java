package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.teamcode.hardware.BasicGamepad;
import org.firstinspires.ftc.teamcode.hardware.IDriveHardware;
import org.firstinspires.ftc.teamcode.hardware.IGamepad;
import org.firstinspires.ftc.teamcode.hardware.SwyftDriveV2Hardware;

@TeleOp(name="Drive TeleOp")
@SuppressWarnings("unused")
public class DriveTeleOp extends LinearOpMode {
	@Override
	public void runOpMode() {
		telemetry.addData("Status", "Initialising");
		telemetry.update();

		IDriveHardware driveHardware = new SwyftDriveV2Hardware(hardwareMap, 4.0f);
		IGamepad gamepad = new BasicGamepad(gamepad1);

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

			driveHardware.drive(gamepad.getLeftStickX(), gamepad.getLeftStickY(), gamepad.getRightStickX(), deltaTime);

			telemetry.addData("Status", "Running");
			telemetry.update();
		}
	}
}
