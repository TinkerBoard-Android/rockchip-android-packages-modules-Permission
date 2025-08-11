/*
 * Copyright 2025 Rockchip Limited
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

package com.android.permissioncontroller.safetycenter.receiver;

//---------rk-code----------
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.android.permissioncontroller.safetycenter.ui.SafetyCenterActivity;
import java.lang.ref.WeakReference;

public class SafetyCenterReceiver extends BroadcastReceiver {

    public static final String INTENT_ACTION_NAME_REQUEST_FOCUS = "com.android.permissioncontroller.safetycenter.REQUEST_FOCUS";

    private WeakReference<SafetyCenterActivity> safetyCenterActivityRef;

    public SafetyCenterReceiver(SafetyCenterActivity safetyCenterActivity) {
        this.safetyCenterActivityRef = new WeakReference<>(safetyCenterActivity);
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        final String action = intent.getAction();
        if (INTENT_ACTION_NAME_REQUEST_FOCUS.equals(action)) {
            if (safetyCenterActivityRef != null && safetyCenterActivityRef.get() != null) {
                safetyCenterActivityRef.get().doRequestFocus();
            }
        }
    }

    public void register(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(INTENT_ACTION_NAME_REQUEST_FOCUS);
        context.registerReceiver(this, intentFilter, Context.RECEIVER_EXPORTED);
    }

    public void unregister(Context context) {
        context.unregisterReceiver(this);
    }
}
// --------------------------