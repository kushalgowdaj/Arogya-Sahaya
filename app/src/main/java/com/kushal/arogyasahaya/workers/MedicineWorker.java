package com.kushal.arogyasahaya.workers;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.kushal.arogyasahaya.notifications.NotificationHelper;

public class MedicineWorker extends Worker {

    public MedicineWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    @NonNull
    @Override
    public Result doWork() {
        String medicineName = getInputData().getString("medicineName");
        String dosage = getInputData().getString("dosage");
        
        if (medicineName == null) medicineName = "Medicine";
        if (dosage == null) dosage = "";

        NotificationHelper.createNotificationChannel(getApplicationContext());
        NotificationHelper.showNotification(
                getApplicationContext(),
                "Arogya-Sahaya Reminder",
                "Time to take: " + medicineName + " (" + dosage + ")"
        );

        return Result.success();
    }
}
