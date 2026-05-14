package com.kushal.arogyasahaya.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "asha_visit_table")
public class AshaVisitEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;
    
    public long visitDate;
    public String visitType; // e.g., "Health Camp", "Regular Visit"
    public String notes;
}
