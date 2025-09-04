package com.example.libraryapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import at.favre.lib.crypto.bcrypt.BCrypt;

public class AuthManager {
    private static final String PREF_NAME = "AuthPrefs";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_IS_LOGGED_IN = "is_logged_in";

    private SharedPreferences sharedPreferences;
    private AppDatabase database;

    public AuthManager(Context context) {
        try {
            sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            database = DatabaseClient.getInstance(context.getApplicationContext()).getAppDatabase();
        } catch (Exception e) {
            Log.e("AuthManager", "Error initializing database", e);
        }
    }

    public boolean registerUser(String username, String email, String password,
                                String fullName, String phoneNumber) {
        try {
            // Проверяем существует ли пользователь
            User existingUser = database.userDao().getUserByUsername(username);
            if (existingUser != null) {
                return false;
            }

            // Хэшируем пароль
            String passwordHash = BCrypt.withDefaults().hashToString(12, password.toCharArray());

            // Создаем нового пользователя
            User newUser = new User(username, email, passwordHash, fullName, phoneNumber);
            database.userDao().insert(newUser);

            return true;
        } catch (Exception e) {
            Log.e("AuthManager", "Error registering user", e);
            return false;
        }
    }

    public boolean loginUser(String username, String password) {
        try {
            User user = database.userDao().getUserByUsername(username);
            if (user == null) {
                return false;
            }

            // Проверяем пароль
            BCrypt.Result result = BCrypt.verifyer().verify(password.toCharArray(), user.passwordHash);
            if (result.verified) {
                saveUserSession(user.id);
                return true;
            }

            return false;
        } catch (Exception e) {
            Log.e("AuthManager", "Error logging in", e);
            return false;
        }
    }
    public void logout() {
        clearUserSession();
    }

    public boolean isLoggedIn() {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public int getCurrentUserId() {
        return sharedPreferences.getInt(KEY_USER_ID, -1);
    }

    public User getCurrentUser() {
        int userId = getCurrentUserId();
        if (userId != -1) {
            return database.userDao().getUserById(userId);
        }
        return null;
    }

    private void saveUserSession(int userId) {
        sharedPreferences.edit()
                .putInt(KEY_USER_ID, userId)
                .putBoolean(KEY_IS_LOGGED_IN, true)
                .apply();
    }

    private void clearUserSession() {
        sharedPreferences.edit()
                .remove(KEY_USER_ID)
                .putBoolean(KEY_IS_LOGGED_IN, false)
                .apply();
    }
}