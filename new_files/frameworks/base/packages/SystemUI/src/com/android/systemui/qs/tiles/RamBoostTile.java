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

package com.android.systemui.qs.tiles;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.service.quicksettings.Tile;
import android.widget.Toast;

import com.android.internal.logging.nano.MetricsProto.MetricsEvent;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile.State;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.tileimpl.QSTileImpl;

import java.util.List;

/**
 * 1-Tap RAM Boost QS Tile tailored for 2 GB RAM devices.
 */
public class RamBoostTile extends QSTileImpl<State> {

    private final Handler mUiHandler = new Handler(Looper.getMainLooper());

    public RamBoostTile(QSHost host) {
        super(host);
    }

    @Override
    public State newTileState() {
        return new State();
    }

    @Override
    public void handleSetListening(boolean listening) {
        if (listening) {
            refreshState();
        }
    }

    @Override
    protected void handleClick() {
        ActivityManager am = (ActivityManager) mContext.getSystemService(Context.ACTIVITY_SERVICE);
        if (am == null) return;

        ActivityManager.MemoryInfo before = new ActivityManager.MemoryInfo();
        am.getMemoryInfo(before);

        List<ActivityManager.RunningAppProcessInfo> procs = am.getRunningAppProcesses();
        int killed = 0;
        if (procs != null) {
            for (ActivityManager.RunningAppProcessInfo p : procs) {
                if (p.importance >= ActivityManager.RunningAppProcessInfo.IMPORTANCE_BACKGROUND
                        && p.pkgList != null) {
                    for (String pkg : p.pkgList) {
                        if (pkg != null
                                && !pkg.equals("com.android.systemui")
                                && !pkg.equals("com.android.launcher3")
                                && !pkg.equals("android")) {
                            am.killBackgroundProcesses(pkg);
                            killed++;
                        }
                    }
                }
            }
        }
        System.gc();

        final int killedCount = killed;
        final long beforeMb = before.availMem / (1024 * 1024);
        mUiHandler.postDelayed(() -> {
            ActivityManager.MemoryInfo after = new ActivityManager.MemoryInfo();
            am.getMemoryInfo(after);
            long afterMb = after.availMem / (1024 * 1024);
            long freedMb = Math.max(0, afterMb - beforeMb);
            String msg = freedMb > 0
                    ? "FioRed Boost: +" + freedMb + " MB freed (" + afterMb + " MB free)"
                    : "FioRed Boost: " + killedCount + " bg apps cleared (" + afterMb + " MB free)";
            Toast.makeText(mContext, msg, Toast.LENGTH_SHORT).show();
            refreshState();
        }, 350);
    }

    @Override
    public Intent getLongClickIntent() {
        return new Intent(Settings.ACTION_INTERNAL_STORAGE_SETTINGS);
    }

    @Override
    public CharSequence getTileLabel() {
        return "RAM Boost";
    }

    @Override
    protected void handleUpdateState(State state, Object arg) {
        state.label = "RAM Boost";
        state.icon = ResourceIcon.get(R.drawable.ic_qs_ram_boost);
        state.state = Tile.STATE_INACTIVE;
        state.contentDescription = state.label;
    }

    @Override
    public int getMetricsCategory() {
        return MetricsEvent.QS_PANEL;
    }
}
