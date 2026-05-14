package com.kushal.arogyasahaya.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "medicine_table")
public class MedicineEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;
    
    public String medicineName;
    public String dosage;
    public boolean morning;
    public boolean afternoon;
    public boolean night;
    public String notes;
}
