/*
 * Copyright (C) 2026 FioRed OS
 * Copyright (C) 2026 FioRed OS - Modified by Fioren (Leshoraa)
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

import android.content.Intent;
import android.os.SystemProperties;
import android.service.quicksettings.Tile;

import com.android.internal.logging.nano.MetricsProto.MetricsEvent;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile.State;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.tileimpl.QSTileImpl;

public class PerformanceTile extends QSTileImpl<State> {

    private static final String PROP_SPECTRUM_PROFILE = "persist.spectrum.profile";
    private static final int PROFILE_BATTERY = 1;
    private static final int PROFILE_BALANCED = 3;
    private static final int PROFILE_GAMING = 5;

    public PerformanceTile(QSHost host) {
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

    private int getCurrentProfile() {
        int profile = SystemProperties.getInt(PROP_SPECTRUM_PROFILE, PROFILE_BALANCED);
        if (profile == PROFILE_BATTERY || profile == 2) {
            return PROFILE_BATTERY;
        }
        if (profile == PROFILE_GAMING || profile == 4) {
            return PROFILE_GAMING;
        }
        return PROFILE_BALANCED;
    }

    @Override
    protected void handleClick() {
        int current = getCurrentProfile();
        int next;
        if (current == PROFILE_BALANCED) {
            next = PROFILE_GAMING;
        } else if (current == PROFILE_GAMING) {
            next = PROFILE_BATTERY;
        } else {
            next = PROFILE_BALANCED;
        }
        SystemProperties.set(PROP_SPECTRUM_PROFILE, Integer.toString(next));
        refreshState();
    }

    @Override
    public Intent getLongClickIntent() {
        return new Intent(Intent.ACTION_POWER_USAGE_SUMMARY);
    }

    @Override
    public CharSequence getTileLabel() {
        return "Performance";
    }

    @Override
    protected void handleUpdateState(State state, Object arg) {
        int profile = getCurrentProfile();
        if (profile == PROFILE_GAMING) {
            state.label = "Gaming";
            state.icon = ResourceIcon.get(R.drawable.ic_qs_perf_gaming);
            state.state = Tile.STATE_ACTIVE;
        } else if (profile == PROFILE_BATTERY) {
            state.label = "Battery";
            state.icon = ResourceIcon.get(R.drawable.ic_qs_perf_battery);
            state.state = Tile.STATE_ACTIVE;
        } else {
            state.label = "Balanced";
            state.icon = ResourceIcon.get(R.drawable.ic_qs_perf_balanced);
            state.state = Tile.STATE_INACTIVE;
        }
        state.contentDescription = state.label;
    }

    @Override
    public int getMetricsCategory() {
        return MetricsEvent.QS_PANEL;
    }
}
