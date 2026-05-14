package com.kushal.arogyasahaya.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.kushal.arogyasahaya.entities.AshaVisitEntity;

import java.util.List;

@Dao
public interface AshaVisitDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(AshaVisitEntity visit);

    @Query("SELECT * FROM asha_visit_table ORDER BY visitDate ASC")
    LiveData<List<AshaVisitEntity>> getAllVisits();
}
