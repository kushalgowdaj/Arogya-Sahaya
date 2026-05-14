package com.kushal.arogyasahaya.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "vital_log_table")
public class VitalLogEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;
    
    public long timestamp;
    public int systolicBp;
    public int diastolicBp;
    public int heartRate;
    public int bloodGlucose;
    public String notes;
}
