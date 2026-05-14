package com.kushal.arogyasahaya.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.kushal.arogyasahaya.dao.AshaVisitDao;
import com.kushal.arogyasahaya.dao.MedicineDao;
import com.kushal.arogyasahaya.dao.ProfileDao;
import com.kushal.arogyasahaya.dao.VitalLogDao;
import com.kushal.arogyasahaya.entities.AshaVisitEntity;
import com.kushal.arogyasahaya.entities.MedicineEntity;
import com.kushal.arogyasahaya.entities.ProfileEntity;
import com.kushal.arogyasahaya.entities.VitalLogEntity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {
        ProfileEntity.class, 
        MedicineEntity.class, 
        VitalLogEntity.class, 
        AshaVisitEntity.class
    }, version = 1, exportSchema = false)
public abstract class ArogyaDatabase extends RoomDatabase {

    public abstract ProfileDao profileDao();
    public abstract MedicineDao medicineDao();
    public abstract VitalLogDao vitalLogDao();
    public abstract AshaVisitDao ashaVisitDao();

    private static volatile ArogyaDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public static ArogyaDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (ArogyaDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            ArogyaDatabase.class, "arogya_database")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
