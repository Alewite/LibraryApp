package com.example.libraryapp;

import android.content.Context;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class ReservationManager {
    private AppDatabase database;
    private AuthManager authManager;

    public ReservationManager(Context context) {
        database = DatabaseClient.getInstance(context).getAppDatabase();
        authManager = new AuthManager(context);
    }

    public boolean reserveBook(String bookTitle, String bookAuthor, String bookIsbn,
                               String description, String imageUrl) {
        int userId = authManager.getCurrentUserId();
        if (userId == -1) return false;

        // Проверяем, не забронирована ли уже эта книга кем-то
        if (isBookAlreadyReserved(bookIsbn)) {
            return false;
        }

        // Проверяем, не забронировал ли уже эту книгу текущий пользователь
        if (hasUserAlreadyReservedBook(userId, bookIsbn)) {
            return false;
        }

        // Создаем бронь на 2 недели
        Calendar calendar = Calendar.getInstance();
        Date reservationDate = calendar.getTime();

        calendar.add(Calendar.DAY_OF_YEAR, 14);
        Date expiryDate = calendar.getTime();

        BookReservation reservation = new BookReservation(
                userId, bookTitle, bookAuthor, bookIsbn,
                reservationDate.getTime(), expiryDate.getTime()
        );

        database.reservationDao().insert(reservation);
        return true;
    }

    public boolean isBookAlreadyReserved(String isbn) {
        List<BookReservation> allReservations = database.reservationDao().getAllReservations();
        Date currentDate = new Date();

        for (BookReservation reservation : allReservations) {
            if (reservation.bookIsbn.equals(isbn) &&
                    reservation.expiryDate > currentDate.getTime() &&
                    reservation.isActive) {
                return true;
            }
        }
        return false;
    }

    public boolean hasUserAlreadyReservedBook(int userId, String isbn) {
        List<BookReservation> userReservations = database.reservationDao().getUserReservations(userId);
        Date currentDate = new Date();

        for (BookReservation reservation : userReservations) {
            if (reservation.bookIsbn.equals(isbn) &&
                    reservation.expiryDate > currentDate.getTime() &&
                    reservation.isActive) {
                return true;
            }
        }
        return false;
    }

    public List<BookReservation> getUserReservations() {
        int userId = authManager.getCurrentUserId();
        if (userId == -1) return new ArrayList<>();

        // Обновляем статусы бронирований перед возвратом
        updateExpiredReservations();

        return database.reservationDao().getUserReservations(userId);
    }

    public void updateExpiredReservations() {
        Date currentDate = new Date();
        database.reservationDao().expireReservations(currentDate.getTime());
    }

    public boolean cancelReservation(int reservationId) {
        database.reservationDao().cancelReservation(reservationId);
        return true;
    }
}