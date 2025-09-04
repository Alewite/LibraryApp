package com.example.libraryapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import java.util.List;

public class MyBooksActivity extends AppCompatActivity {

    private RecyclerView booksRecyclerView;
    private TextView emptyStateTextView;
    private BookAdapter bookAdapter;
    private BookManager bookManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_books);

        // Инициализируем менеджер книг
        bookManager = new BookManager(this);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Мои забронированные книги");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        initializeViews();
        setupRecyclerView();
        loadReservedBooks();

        // Добавим кнопку для очистки для тестирования
        Toast.makeText(this, "Загружаем книги...", Toast.LENGTH_SHORT).show();
    }

    private void initializeViews() {
        booksRecyclerView = findViewById(R.id.books_recycler_view);
        emptyStateTextView = findViewById(R.id.empty_state_text);
    }

    private void setupRecyclerView() {
        booksRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        bookAdapter = new BookAdapter();
        booksRecyclerView.setAdapter(bookAdapter);
    }

    private void loadReservedBooks() {
        List<Book> reservedBooks = bookManager.getReservedBooks();

        Toast.makeText(this, "Найдено книг: " + reservedBooks.size(), Toast.LENGTH_SHORT).show();

        if (reservedBooks.isEmpty()) {
            emptyStateTextView.setVisibility(View.VISIBLE);
            booksRecyclerView.setVisibility(View.GONE);
            emptyStateTextView.setText("У вас нет забронированных книг");
        } else {
            emptyStateTextView.setVisibility(View.GONE);
            booksRecyclerView.setVisibility(View.VISIBLE);
            bookAdapter.setBooks(reservedBooks);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}