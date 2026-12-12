/*
 * Copyright (C) 2026 FioRed OS - Created by Fioren (Leshoraa)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.hardware.camera2.CameraManager;
import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Minimalist monochrome privacy dot indicator (Android 12+ style)
 * that lights up whenever any app actively uses the Camera or Microphone.
 */
public class PrivacyDotView extends View {

    private final Paint mDotPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mRingPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Handler mMainHandler = new Handler(Looper.getMainLooper());
    private final Set<String> mActiveCameras = new HashSet<>();

    private CameraManager mCameraManager;
    private AudioManager mAudioManager;
    private boolean mMicActive = false;

    private final CameraManager.AvailabilityCallback mCameraCallback =
            new CameraManager.AvailabilityCallback() {
                @Override
                public void onCameraAvailable(String cameraId) {
                    mActiveCameras.remove(cameraId);
                    updateVisibility();
                }

                @Override
                public void onCameraUnavailable(String cameraId) {
                    mActiveCameras.add(cameraId);
                    updateVisibility();
                }
            };

    private final AudioManager.AudioRecordingCallback mAudioCallback =
            new AudioManager.AudioRecordingCallback() {
                @Override
                public void onRecordingConfigChanged(List<AudioRecordingConfiguration> configs) {
                    mMicActive = configs != null && !configs.isEmpty();
                    updateVisibility();
                }
            };

    public PrivacyDotView(Context context) {
        this(context, null);
    }

    public PrivacyDotView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public PrivacyDotView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        mDotPaint.setColor(0xFFFFFFFF);
        mDotPaint.setStyle(Paint.Style.FILL);
        mRingPaint.setColor(0x880E0E10);
        mRingPaint.setStyle(Paint.Style.FILL);
        setVisibility(GONE);
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            mCameraManager = (CameraManager) getContext().getSystemService(Context.CAMERA_SERVICE);
            if (mCameraManager != null) {
                mCameraManager.registerAvailabilityCallback(mCameraCallback, mMainHandler);
            }
        } catch (Exception ignored) {
        }
        try {
            mAudioManager = (AudioManager) getContext().getSystemService(Context.AUDIO_SERVICE);
            if (mAudioManager != null) {
                mAudioManager.registerAudioRecordingCallback(mAudioCallback, mMainHandler);
            }
        } catch (Exception ignored) {
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            if (mCameraManager != null) {
                mCameraManager.unregisterAvailabilityCallback(mCameraCallback);
            }
        } catch (Exception ignored) {
        }
        try {
            if (mAudioManager != null) {
                mAudioManager.unregisterAudioRecordingCallback(mAudioCallback);
            }
        } catch (Exception ignored) {
        }
    }

    private void updateVisibility() {
        final boolean active = !mActiveCameras.isEmpty() || mMicActive;
        mMainHandler.post(() -> {
            if (active) {
                if (getVisibility() != VISIBLE) {
                    setAlpha(0f);
                    setVisibility(VISIBLE);
                    animate().alpha(1f).setDuration(200).start();
                }
            } else if (getVisibility() == VISIBLE) {
                animate().alpha(0f).setDuration(200)
                        .withEndAction(() -> setVisibility(GONE)).start();
            }
        });
    }

    @Override
    protected void onDraw(Canvas canvas) {
        float cx = getWidth() * 0.5f;
        float cy = getHeight() * 0.5f;
        float r = Math.min(cx, cy);
        canvas.drawCircle(cx, cy, r, mRingPaint);
        canvas.drawCircle(cx, cy, r * 0.78f, mDotPaint);
    }
}
