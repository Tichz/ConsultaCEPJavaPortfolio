package com.exemplo.consultacepjava.data.local.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.exemplo.consultacepjava.data.local.dao.CepDao;
import com.exemplo.consultacepjava.data.local.model.CepEntity;
import com.exemplo.consultacepjava.util.DbConstants;

@Database(entities = {CepEntity.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance;

    public abstract CepDao cepDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    DbConstants.DATABASE_NAME
            ).build();
        }
        return instance;
    }
}