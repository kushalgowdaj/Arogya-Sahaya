package com.kushal.arogyasahaya.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "profile_table")
public class ProfileEntity {
    @PrimaryKey
    public int id = 1;
    
    public String name;
    public int age;
    public String gender;
    public String bloodGroup;
    public String chronicConditions;
    public String emergencyContact;
}
