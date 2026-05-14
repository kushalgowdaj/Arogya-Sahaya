package com.kushal.arogyasahaya.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.kushal.arogyasahaya.entities.VitalLogEntity;

import java.util.List;

@Dao
public interface VitalLogDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(VitalLogEntity vitalLog);

    @Query("SELECT * FROM vital_log_table ORDER BY timestamp DESC")
    LiveData<List<VitalLogEntity>> getAllVitals();
    
    @Query("SELECT * FROM vital_log_table ORDER BY timestamp DESC LIMIT 7")
    LiveData<List<VitalLogEntity>> getLast7DaysVitals();
}
