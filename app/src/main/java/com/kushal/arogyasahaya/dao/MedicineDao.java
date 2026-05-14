package com.kushal.arogyasahaya.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.kushal.arogyasahaya.entities.MedicineEntity;

import java.util.List;

@Dao
public interface MedicineDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(MedicineEntity medicine);

    @Update
    void update(MedicineEntity medicine);

    @Delete
    void delete(MedicineEntity medicine);

    @Query("SELECT * FROM medicine_table ORDER BY id DESC")
    LiveData<List<MedicineEntity>> getAllMedicines();
    
    @Query("SELECT * FROM medicine_table")
    List<MedicineEntity> getAllMedicinesSync();
}
