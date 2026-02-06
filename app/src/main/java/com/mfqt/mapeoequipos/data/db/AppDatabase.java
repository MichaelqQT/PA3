package com.mfqt.mapeoequipos.data.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.mfqt.mapeoequipos.data.db.dao.RegistroDao;
import com.mfqt.mapeoequipos.data.db.entity.RegistroEntity;

@Database(entities = {RegistroEntity.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase INSTANCE;

    public abstract RegistroDao registroDao();

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    "mapeoequipos_db"
                            )
                            // ✅ Para que funcione rápido en tu PA (luego se mejora con background threads)
                            .allowMainThreadQueries()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
