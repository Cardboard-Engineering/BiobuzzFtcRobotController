package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;
import org.firstinspires.ftc.teamcode.hardware.IDriveHardware;
import org.firstinspires.ftc.teamcode.hardware.SwyftDriveV2Hardware;

@TeleOp(name="Full throttle TeleOp")
@SuppressWarnings("unused")
public class FullThrottleTeleOp extends LinearOpMode {
	@Override
	public void runOpMode() {
		telemetry.addData("Status", "Initialising");
		telemetry.update();

		Gamepad gamepad = gamepad1;

		IDriveHardware driveHardware = new SwyftDriveV2Hardware(hardwareMap);

		telemetry.addData("Status", "Waiting for start");
		telemetry.update();

		waitForStart();

		telemetry.addData("Status", "Starting");
		telemetry.update();

		while (opModeIsActive()) {
			driveHardware.drive(0.0f, gamepad.right_trigger_pressed ? 1.0f : 0.0f, 0.0f);

			telemetry.addData("Status", "Running");
			telemetry.update();
		}
	}
}
