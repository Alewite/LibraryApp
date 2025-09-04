package com.example.libraryapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BookManager {
    private static final String PREF_NAME = "LibraryPrefs";
    private static final String KEY_BOOKS = "reserved_books";

    private SharedPreferences sharedPreferences;

    public BookManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void saveBook(Book book) {
        // Получаем текущий список книг
        Set<String> booksSet = sharedPreferences.getStringSet(KEY_BOOKS, new HashSet<String>());

        // Создаем новое множество чтобы избежать проблем с SharedPreferences
        Set<String> newBooksSet = new HashSet<>(booksSet);

        // Добавляем новую книгу в формате: title|author|isbn
        String bookData = book.getTitle() + "|" + book.getAuthor() + "|" + book.getIsbn();
        newBooksSet.add(bookData);

        // Сохраняем обратно
        sharedPreferences.edit().putStringSet(KEY_BOOKS, newBooksSet).apply();

        Log.d("BOOK_MANAGER", "Книга сохранена: " + book.getTitle());
    }

    public List<Book> getReservedBooks() {
        List<Book> books = new ArrayList<>();
        Set<String> booksSet = sharedPreferences.getStringSet(KEY_BOOKS, new HashSet<String>());

        for (String bookData : booksSet) {
            String[] parts = bookData.split("\\|");
            if (parts.length >= 3) {
                Book book = new Book(parts[0], parts[1], "Описание", "", parts[2]);
                books.add(book);
            }
        }

        Log.d("BOOK_MANAGER", "Загружено книг: " + books.size());
        return books;
    }

    public boolean isBookReserved(String isbn) {
        Set<String> booksSet = sharedPreferences.getStringSet(KEY_BOOKS, new HashSet<String>());
        for (String bookData : booksSet) {
            String[] parts = bookData.split("\\|");
            if (parts.length >= 3 && parts[2].equals(isbn)) {
                return true;
            }
        }
        return false;
    }
}