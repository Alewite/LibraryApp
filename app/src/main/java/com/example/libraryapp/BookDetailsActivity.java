package com.example.libraryapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class BookDetailsActivity extends AppCompatActivity {


    private ReservationManager reservationManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_details);

        reservationManager = new ReservationManager(this);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Информация о книге");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        initializeViews();
        displayBookData();
    }

    private void initializeViews() {
        Button reserveButton = findViewById(R.id.reserve_button);

        // Проверяем, не забронирована ли уже книга
        String isbn = getIntent().getStringExtra("BOOK_ISBN");
        if (isbn != null && reservationManager.isBookAlreadyReserved(isbn)) {
            reserveButton.setText("Уже забронирована");
            reserveButton.setEnabled(false);
        }

        reserveButton.setOnClickListener(v -> {
            String bookTitle = getIntent().getStringExtra("BOOK_TITLE");
            String author = getIntent().getStringExtra("BOOK_AUTHOR");
            String description = getIntent().getStringExtra("BOOK_DESCRIPTION");
            String imageUrl = getIntent().getStringExtra("BOOK_IMAGE_URL");
            String isbnValue = getIntent().getStringExtra("BOOK_ISBN");

            if (reservationManager.reserveBook(bookTitle, author, isbnValue, description, imageUrl)) {
                Toast.makeText(this, "Книга '" + bookTitle + "' забронирована на 2 недели!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Не удалось забронировать книгу", Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void displayBookData() {
        TextView titleTextView = findViewById(R.id.title_text_view);
        TextView authorTextView = findViewById(R.id.author_text_view);
        TextView descriptionTextView = findViewById(R.id.description_text_view);
        TextView isbnTextView = findViewById(R.id.isbn_text_view);
        ImageView bookImageView = findViewById(R.id.book_image_view);

        String title = getIntent().getStringExtra("BOOK_TITLE");
        String author = getIntent().getStringExtra("BOOK_AUTHOR");
        String description = getIntent().getStringExtra("BOOK_DESCRIPTION");
        String isbn = getIntent().getStringExtra("BOOK_ISBN");

        titleTextView.setText(title != null ? title : "Название не указано");
        authorTextView.setText(author != null ? "Автор: " + author : "Автор не указан");
        descriptionTextView.setText(description != null ? description : "Описание отсутствует");
        isbnTextView.setText(isbn != null ? "ISBN: " + isbn : "");
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}