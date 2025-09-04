package com.example.libraryapp;

import android.app.Application;

public class LibraryApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        // Инициализируем базу данных при запуске приложения
        DatabaseClient.getInstance(this);
        // Добавляем тестовые данные

        // Проверяем и обновляем истекшие бронирования
        new Thread(() -> {
            ReservationManager reservationManager = new ReservationManager(this);
            reservationManager.updateExpiredReservations();
        }).start();
    }
}