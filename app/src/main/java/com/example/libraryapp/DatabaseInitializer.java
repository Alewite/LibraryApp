package com.example.libraryapp;

import android.content.Context;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class DatabaseInitializer {
    public static void initializeTestData(Context context) {
        AppDatabase database = DatabaseClient.getInstance(context).getAppDatabase();

        // Проверяем, есть ли уже пользователи
        if (database.userDao().getUserByUsername("test") == null) {
            // Создаем тестового пользователя
            String passwordHash = BCrypt.withDefaults().hashToString(12, "test123".toCharArray());
            User testUser = new User("test", "test@example.com", passwordHash, "Test User", "+1234567890");
            database.userDao().insert(testUser);
        }
    }
}