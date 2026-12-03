package org.firstinspires.ftc.teamcode.hardware;

public interface IGamepad {
	float getLeftStickX();

	float getLeftStickY();

	float getRightStickX();

	float getRightStickY();

	float getLeftTrigger();

	default boolean isLeftTriggerPressed() {
		return getLeftTrigger() > 0.0f;
	}

	float getRightTrigger();

	default boolean isRightTriggerPressed() {
		return getRightTrigger() > 0.0f;
	}
}
