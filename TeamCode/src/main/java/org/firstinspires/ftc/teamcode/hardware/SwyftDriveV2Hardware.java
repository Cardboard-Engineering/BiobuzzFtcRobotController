package org.firstinspires.ftc.teamcode.hardware;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class SwyftDriveV2Hardware implements IDriveHardware {
	private final DcMotor mFrontLeft;
	private final DcMotor mFrontRight;
	private final DcMotor mBackLeft;
	private final DcMotor mBackRight;
	private final float mMaxChange;
	private float mPreviousFrontLeft;
	private float mPreviousFrontRight;
	private float mPreviousBackLeft;
	private float mPreviousBackRight;

	public SwyftDriveV2Hardware(HardwareMap hardwareMap, float maxChange) {
		mFrontLeft = hardwareMap.get(DcMotor.class, "front_left_wheel");
		mFrontRight = hardwareMap.get(DcMotor.class, "front_right_wheel");
		mBackLeft = hardwareMap.get(DcMotor.class, "back_left_wheel");
		mBackRight = hardwareMap.get(DcMotor.class, "back_right_wheel");

		mFrontRight.setDirection(DcMotor.Direction.REVERSE);
		mBackRight.setDirection(DcMotor.Direction.FORWARD);

		mFrontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
		mFrontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
		mBackLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
		mBackRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

		mMaxChange = maxChange;
	}

	private float getPower(float target, float previous, float deltaTime) {
		float maxChange = mMaxChange * deltaTime;
		if (target > previous && target - previous > maxChange) {
			target = previous + maxChange;
		}
		else if (target < previous && previous - target > maxChange) {
			target = previous - maxChange;
		}
		return target;
	}

	@Override
	public void drive(float x, float y, float rx, float deltaTime) {
		float denominator = Math.max(Math.abs(x) + Math.abs(y) + Math.abs(rx), 1.0f);
		mPreviousFrontLeft = getPower((y + x + rx) / denominator, mPreviousFrontLeft, deltaTime);
		mFrontLeft.setPower(mPreviousFrontLeft);
		mPreviousFrontRight = getPower((y - x + rx) / denominator, mPreviousFrontRight, deltaTime);
		mFrontRight.setPower(mPreviousFrontRight);
		mPreviousBackLeft = getPower((y - x - rx) / denominator, mPreviousBackLeft, deltaTime);
		mBackLeft.setPower(mPreviousBackLeft);
		mPreviousBackRight = getPower((y + x - rx) / denominator, mPreviousBackRight, deltaTime);
		mBackRight.setPower(mPreviousBackRight);
	}
}
