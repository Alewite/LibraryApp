package com.example.libraryapp;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MyBooksFragment extends Fragment {

    private RecyclerView booksRecyclerView;
    private TextView emptyStateTextView;
    private ReservationManager reservationManager;
    private ReservationAdapter reservationAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_my_books, container, false);

        reservationManager = new ReservationManager(requireContext());

        booksRecyclerView = view.findViewById(R.id.books_recycler_view);
        emptyStateTextView = view.findViewById(R.id.empty_state_text);

        setupRecyclerView();
        loadReservedBooks();

        return view;
    }

    private void setupRecyclerView() {
        booksRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        reservationAdapter = new ReservationAdapter(new ArrayList<>(), this::onReservationClicked);
        booksRecyclerView.setAdapter(reservationAdapter);
    }

    private void loadReservedBooks() {
        List<BookReservation> reservations = reservationManager.getUserReservations();

        if (reservations.isEmpty()) {
            emptyStateTextView.setVisibility(View.VISIBLE);
            booksRecyclerView.setVisibility(View.GONE);
            emptyStateTextView.setText("У вас нет забронированных книг");
        } else {
            emptyStateTextView.setVisibility(View.GONE);
            booksRecyclerView.setVisibility(View.VISIBLE);
            reservationAdapter.updateReservations(reservations);
        }
    }

    private void onReservationClicked(BookReservation reservation) {
        showReservationDetails(reservation);
    }

    private void showReservationDetails(BookReservation reservation) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle(reservation.bookTitle)
                .setMessage("Автор: " + reservation.bookAuthor +
                        "\nISBN: " + reservation.bookIsbn +
                        "\nДо: " + formatDate(reservation.expiryDate))
                .setPositiveButton("OK", null)
                .setNegativeButton("Отменить бронь", (dialog, which) -> {
                    cancelReservation(reservation.id);
                })
                .show();
    }

    private void cancelReservation(int reservationId) {
        if (reservationManager.cancelReservation(reservationId)) {
            Toast.makeText(requireContext(), "Бронь отменена", Toast.LENGTH_SHORT).show();
            loadReservedBooks();
        }
    }

    private String formatDate(Long timestamp) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault());
        return sdf.format(new Date(timestamp));
    }
}