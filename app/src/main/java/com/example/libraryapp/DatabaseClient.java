package com.example.libraryapp;

import android.content.Context;
import androidx.room.Room;

public class DatabaseClient {
    private static DatabaseClient instance;
    private AppDatabase appDatabase;

    private DatabaseClient(Context context) {
        // Создаем базу данных с разрешением выполнения в главном потоке (только для отладки)
        appDatabase = Room.databaseBuilder(context.getApplicationContext(),
                        AppDatabase.class, "library_db")
                .fallbackToDestructiveMigration()
                .allowMainThreadQueries() // Временная мера для отладки
                .build();
    }

    public static synchronized DatabaseClient getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseClient(context);
        }
        return instance;
    }

    public AppDatabase getAppDatabase() {
        return appDatabase;
    }
}