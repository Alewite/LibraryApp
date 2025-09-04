package com.example.libraryapp;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface ReservationDao {
    @Insert
    void insert(BookReservation reservation);

    @Query("SELECT * FROM reservations WHERE userId = :userId AND isActive = 1")
    List<BookReservation> getActiveReservations(int userId);
    @Query("SELECT * FROM reservations")
    List<BookReservation> getAllReservations();

    @Query("SELECT * FROM reservations WHERE userId = :userId")
    List<BookReservation> getUserReservations(int userId);

    @Query("UPDATE reservations SET isActive = 0 WHERE expiryDate < :currentTime")
    void expireReservations(Long currentTime);

    @Query("UPDATE reservations SET isActive = 0 WHERE id = :reservationId")
    void cancelReservation(int reservationId);

    @Update
    void update(BookReservation reservation);
}