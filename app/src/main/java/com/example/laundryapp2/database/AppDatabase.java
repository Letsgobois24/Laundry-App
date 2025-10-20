package com.example.laundryapp2.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.example.laundryapp2.database.dao.LaundryDao;
import com.example.laundryapp2.model.ModelLaundry;

@Database(entities = {ModelLaundry.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract LaundryDao laundryDao();
}
