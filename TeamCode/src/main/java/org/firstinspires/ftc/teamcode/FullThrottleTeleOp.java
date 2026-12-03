package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.teamcode.hardware.BasicGamepad;
import org.firstinspires.ftc.teamcode.hardware.IDriveHardware;
import org.firstinspires.ftc.teamcode.hardware.IGamepad;
import org.firstinspires.ftc.teamcode.hardware.SwyftDriveV2Hardware;

@TeleOp(name="Full throttle TeleOp")
@SuppressWarnings("unused")
public class FullThrottleTeleOp extends LinearOpMode {
	@Override
	public void runOpMode() {
		telemetry.addData("Status", "Initialising");
		telemetry.update();

		IDriveHardware driveHardware = new SwyftDriveV2Hardware(hardwareMap, 2.0f);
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

			driveHardware.drive(0.0f, gamepad.isRightTriggerPressed() ? 1.0f : 0.0f, deltaTime);

			telemetry.addData("Status", "Running");
			telemetry.update();
		}
	}
}
