package com.example.libraryapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ReservationAdapter extends RecyclerView.Adapter<ReservationAdapter.ReservationViewHolder> {

    private List<BookReservation> reservations;
    private final OnReservationClickListener listener;

    public interface OnReservationClickListener {
        void onReservationClick(BookReservation reservation);
    }

    public ReservationAdapter(List<BookReservation> reservations, OnReservationClickListener listener) {
        this.reservations = reservations;
        this.listener = listener;
    }

    public void updateReservations(List<BookReservation> newReservations) {
        this.reservations = newReservations;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ReservationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_reservation, parent, false);
        return new ReservationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReservationViewHolder holder, int position) {
        BookReservation reservation = reservations.get(position);
        holder.bind(reservation, listener);
    }

    @Override
    public int getItemCount() {
        return reservations != null ? reservations.size() : 0;
    }

    static class ReservationViewHolder extends RecyclerView.ViewHolder {
        TextView titleTextView;
        TextView authorTextView;
        TextView expiryTextView;
        TextView statusTextView;

        public ReservationViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTextView = itemView.findViewById(R.id.reservation_title);
            authorTextView = itemView.findViewById(R.id.reservation_author);
            expiryTextView = itemView.findViewById(R.id.reservation_expiry);
            statusTextView = itemView.findViewById(R.id.reservation_status);
        }

        public void bind(BookReservation reservation, OnReservationClickListener listener) {
            titleTextView.setText(reservation.bookTitle);
            authorTextView.setText(reservation.bookAuthor);

            // Форматируем дату
            SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault());
            String expiryDate = sdf.format(new Date(reservation.expiryDate));
            expiryTextView.setText("До: " + expiryDate);

            // Определяем статус
            Date currentDate = new Date();
            if (reservation.expiryDate < currentDate.getTime()) {
                statusTextView.setText("Истекла");
                statusTextView.setTextColor(itemView.getContext().getResources().getColor(R.color.primary_red));
            } else {
                statusTextView.setText("Активна");
                statusTextView.setTextColor(itemView.getContext().getResources().getColor(R.color.primary_green));
            }

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onReservationClick(reservation);
                }
            });
        }
    }
}