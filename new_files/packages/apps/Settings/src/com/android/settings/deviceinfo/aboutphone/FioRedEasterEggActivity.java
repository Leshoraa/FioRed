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

package com.android.settings.deviceinfo.aboutphone;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/**
 * Interactive monochrome FioRed OS Easter Egg with touch-reactive 3D gyro comets.
 */
public class FioRedEasterEggActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(
                WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(new FioRedGyroView(this));
    }

    private static class FioRedGyroView extends View {
        private final Paint mOrbitPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint mCometPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint mLogoPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint mTitlePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint mSubPaint = new Paint(Paint.ANTI_ALIAS_FLAG);

        private float mAngle = 0f;
        private float mSpeed = 0.035f;
        private float mTiltOffset = 0f;
        private int mTapCount = 0;

        public FioRedGyroView(Context context) {
            super(context);
            mOrbitPaint.setStyle(Paint.Style.STROKE);
            mOrbitPaint.setStrokeWidth(2.5f);
            mOrbitPaint.setColor(0x33FFFFFF);

            mCometPaint.setStyle(Paint.Style.FILL);

            mLogoPaint.setColor(0xFFFFFFFF);
            mLogoPaint.setTextAlign(Paint.Align.CENTER);
            mLogoPaint.setTypeface(Typeface.create("sans-serif-black", Typeface.BOLD));

            mTitlePaint.setColor(0xFFFFFFFF);
            mTitlePaint.setTextAlign(Paint.Align.CENTER);
            mTitlePaint.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));

            mSubPaint.setColor(0xFF9E9EA4);
            mSubPaint.setTextAlign(Paint.Align.CENTER);
            mSubPaint.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {
            int action = event.getActionMasked();
            if (action == MotionEvent.ACTION_DOWN) {
                mTapCount++;
                mSpeed = Math.min(0.16f, mSpeed + 0.025f);
            } else if (action == MotionEvent.ACTION_MOVE) {
                float normX = (event.getX() / Math.max(1, getWidth())) - 0.5f;
                mTiltOffset = normX * 45f;
            }
            return true;
        }

        @Override
        protected void onDraw(Canvas canvas) {
            canvas.drawColor(0xFF000000);
            float w = getWidth();
            float h = getHeight();
            float cx = w * 0.5f;
            float cy = h * 0.42f;
            float rx = w * 0.34f;
            float ry = rx * 0.36f;

            // Smoothly decay boost speed back to calm orbital glide
            mSpeed += (0.035f - mSpeed) * 0.02f;
            mAngle += mSpeed;

            // Orbit 1 (+34 deg) and Orbit 2 (-34 deg, counter-rotating)
            drawOrbitAndComet(canvas, cx, cy, rx, ry, 34f + mTiltOffset, mAngle, 1f);
            drawOrbitAndComet(canvas, cx, cy, rx, ry, -34f - mTiltOffset, -mAngle * 1.15f + 2.1f, -1f);

            // Center F. Monolith
            mLogoPaint.setTextSize(w * 0.19f);
            Paint.FontMetrics fm = mLogoPaint.getFontMetrics();
            float textY = cy - (fm.ascent + fm.descent) * 0.5f;
            canvas.drawText("F.", cx, textY, mLogoPaint);

            // Typography below
            mTitlePaint.setTextSize(w * 0.068f);
            mTitlePaint.setLetterSpacing(0.18f);
            canvas.drawText("FioRed OS", cx, cy + rx * 1.15f, mTitlePaint);

            mSubPaint.setTextSize(w * 0.034f);
            canvas.drawText("v1.0 Obsidian  •  Fioren (Leshoraa)", cx, cy + rx * 1.38f, mSubPaint);
            canvas.drawText("Based on LineageOS 16.0  •  hermes", cx, h * 0.90f, mSubPaint);
            if (mTapCount > 0) {
                canvas.drawText("Orbit Boost ×" + mTapCount, cx, h * 0.94f, mSubPaint);
            }

            postInvalidateOnAnimation();
        }

        private void drawOrbitAndComet(Canvas canvas, float cx, float cy,
                float rx, float ry, float tiltDeg, float angle, float dir) {
            canvas.save();
            canvas.translate(cx, cy);
            canvas.rotate(tiltDeg);
            canvas.drawOval(-rx, -ry, rx, ry, mOrbitPaint);

            for (int k = 14; k >= 0; k--) {
                float a = angle - dir * k * 0.085f;
                float px = (float) Math.cos(a) * rx;
                float py = (float) Math.sin(a) * ry;
                float frac = 1f - (k / 15f);
                int alpha = Math.round(frac * frac * 255f);
                mCometPaint.setColor((alpha << 24) | 0x00FFFFFF);
                float radius = (k == 0) ? 10f : (2.5f + frac * 6f);
                canvas.drawCircle(px, py, radius, mCometPaint);
            }
            canvas.restore();
        }
    }
}
