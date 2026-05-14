package com.kushal.arogyasahaya.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.kushal.arogyasahaya.entities.ProfileEntity;

@Dao
public interface ProfileDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(ProfileEntity profile);

    @Update
    void update(ProfileEntity profile);

    @Query("SELECT * FROM profile_table LIMIT 1")
    LiveData<ProfileEntity> getProfile();
    
    @Query("SELECT * FROM profile_table LIMIT 1")
    ProfileEntity getProfileSync();
}
