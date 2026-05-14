package com.kushal.arogyasahaya.notifications;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
            // Re-schedule all alarms here by querying Room Database
            // This would normally start a WorkManager task to re-read from DB
        }
    }
}
