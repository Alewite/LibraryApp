package com.example.libraryapp;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(tableName = "reservations",
        foreignKeys = @ForeignKey(entity = User.class,
                parentColumns = "id",
                childColumns = "userId",
                onDelete = ForeignKey.CASCADE))
public class BookReservation {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public int userId;
    public String bookTitle;
    public String bookAuthor;
    public String bookIsbn;
    public Long reservationDate; // Изменено на Long
    public Long expiryDate;      // Изменено на Long
    public boolean isActive;

    public BookReservation(int userId, String bookTitle, String bookAuthor,
                           String bookIsbn, Long reservationDate, Long expiryDate) {
        this.userId = userId;
        this.bookTitle = bookTitle;
        this.bookAuthor = bookAuthor;
        this.bookIsbn = bookIsbn;
        this.reservationDate = reservationDate;
        this.expiryDate = expiryDate;
        this.isActive = true;
    }
}