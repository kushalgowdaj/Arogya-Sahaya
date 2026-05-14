package com.kushal.arogyasahaya.notifications;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class AlarmReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        String medicineName = intent.getStringExtra("medicineName");
        String dosage = intent.getStringExtra("dosage");
        
        if (medicineName == null) {
            medicineName = "Medicine Time";
        }
        
        NotificationHelper.createNotificationChannel(context);
        NotificationHelper.showNotification(context, "Arogya-Sahaya Reminder", "It's time to take: " + medicineName + " (" + dosage + ")");
    }
}
