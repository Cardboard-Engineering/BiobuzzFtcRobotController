package org.firstinspires.ftc.teamcode.hardware;

import com.qualcomm.robotcore.hardware.Gamepad;

public class BasicGamepad implements IGamepad {
	public static final float STICK_THRESHOLD =  0.05f;
	public static final float TRIGGER_THRESHOLD = 0.05f;

	private final Gamepad mGamepad;

	public BasicGamepad(Gamepad gamepad) {
		mGamepad = gamepad;
	}

	@Override
	public float getLeftStickX() {
		float leftX = mGamepad.left_stick_x;
		return Math.abs(leftX) >= STICK_THRESHOLD ? (leftX - STICK_THRESHOLD) / (1.0f - STICK_THRESHOLD) : 0.0f;
	}

	@Override
	public float getLeftStickY() {
		float leftY = mGamepad.left_stick_y;
		return Math.abs(leftY) >= STICK_THRESHOLD ? (leftY - STICK_THRESHOLD) / (1.0f - STICK_THRESHOLD) : 0.0f;
	}

	@Override
	public float getRightStickX() {
		float rightX = mGamepad.right_stick_x;
		return Math.abs(rightX) >= STICK_THRESHOLD ? (rightX - STICK_THRESHOLD) / (1.0f - STICK_THRESHOLD) : 0.0f;
	}

	@Override
	public float getRightStickY() {
		float rightY = mGamepad.right_stick_y;
		return Math.abs(rightY) >= STICK_THRESHOLD ? (rightY - STICK_THRESHOLD) / (1.0f - STICK_THRESHOLD) : 0.0f;
	}

	@Override
	public float getLeftTrigger() {
		float leftTrigger = mGamepad.left_trigger;
		return Math.abs(leftTrigger) >= TRIGGER_THRESHOLD ? (leftTrigger - TRIGGER_THRESHOLD) / (1.0f - TRIGGER_THRESHOLD) : 0.0f;
	}

	@Override
	public float getRightTrigger() {
		float rightTrigger = mGamepad.right_trigger;
		return Math.abs(rightTrigger) >= TRIGGER_THRESHOLD ? (rightTrigger - TRIGGER_THRESHOLD) / (1.0f - TRIGGER_THRESHOLD) : 0.0f;
	}
}
