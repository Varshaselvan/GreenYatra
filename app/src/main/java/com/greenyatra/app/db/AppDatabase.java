package com.greenyatra.app.db;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.greenyatra.app.dao.UserDao;
import com.greenyatra.model.User;

@Database(entities = {User.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract UserDao userDao();
}
