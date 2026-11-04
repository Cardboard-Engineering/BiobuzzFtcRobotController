package org.firstinspires.ftc.teamcode.hardware;

public interface IDriveHardware {
	default void drive(float x, float y, float deltaTime) {
		drive(x, y, 0.0f, deltaTime);
	}

	void drive(float x, float y, float rx, float deltaTime);
}
