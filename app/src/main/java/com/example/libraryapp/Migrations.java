package com.example.libraryapp;

import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

public class Migrations {
    public static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            // Миграция с версии 1 на 2
            database.execSQL("ALTER TABLE users ADD COLUMN registration_date INTEGER");
        }
    };
}