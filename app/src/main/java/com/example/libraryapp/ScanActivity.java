package com.example.libraryapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Toast;
import com.journeyapps.barcodescanner.BarcodeCallback;
import com.journeyapps.barcodescanner.BarcodeResult;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;

public class ScanActivity extends AppCompatActivity {

    private static final int CAMERA_PERMISSION_REQUEST = 1001;
    private DecoratedBarcodeView barcodeView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scan);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Сканирование QR кода");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        barcodeView = findViewById(R.id.barcode_scanner);
        checkCameraPermission();
    }

    private void checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA},
                    CAMERA_PERMISSION_REQUEST);
        } else {
            startScanning();
        }
    }
    private void startScanning() {
        // Временное: через 3 секунды автоматический тест
        new Handler().postDelayed(() -> {
            Toast.makeText(this, "BOOK_001", Toast.LENGTH_LONG).show();
            processScannedCode("BOOK_001");
        }, 3000);
//    private void startScanning() {
//        barcodeView.decodeSingle(new BarcodeCallback() {
        //
//            @Override
//            public void barcodeResult(BarcodeResult result) {
//                String scannedText = result.getText();
//                processScannedCode(scannedText);
//            }
//        });
    }

    private void processScannedCode(String scannedText) {
        // Здесь определяем книгу по отсканированному коду
        Book book = findBookByCode(scannedText);

        if (book != null) {
            Intent intent = new Intent(ScanActivity.this, BookDetailsActivity.class);
            intent.putExtra("BOOK_TITLE", book.getTitle());
            intent.putExtra("BOOK_AUTHOR", book.getAuthor());
            intent.putExtra("BOOK_DESCRIPTION", book.getDescription());
            intent.putExtra("BOOK_IMAGE_URL", book.getImageUrl());
            intent.putExtra("BOOK_ISBN", book.getIsbn());
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Книга не найдена по этому коду", Toast.LENGTH_SHORT).show();
            //finish();
        }
    }

    private Book findBookByCode(String code) {
        // Убираем лишние пробелы и приводим к верхнему регистру
        String cleanCode = code.trim().toUpperCase();

        // База книг с QR кодами
        switch (cleanCode) {
            case "BOOK_001":
            case "BOOK001":
            case "001":
                return new Book("Мастер и Маргарита", "Михаил Булгаков",
                        "Великий роман о добре и зле, любви и предательстве",
                        "", "9785171505953");

            case "BOOK_002":
            case "BOOK002":
            case "002":
                return new Book("Преступление и наказание", "Федор Достоевский",
                        "Роман о моральных терзаниях студента Раскольникова",
                        "", "9785171505960");

            case "BOOK_003":
            case "BOOK003":
            case "003":
                return new Book("Война и мир", "Лев Толстой",
                        "Эпопея о жизни русского общества во время войны с Наполеоном",
                        "", "9785171505977");

            case "BOOK_004":
            case "BOOK004":
            case "004":
                return new Book("1984", "Джордж Оруэлл",
                        "Антиутопия о тоталитарном обществе",
                        "", "9785171505984");

            default:
                // Проверим, может быть это прямо ISBN отсканировался
                if (cleanCode.startsWith("978") && cleanCode.length() >= 10) {
                    return findBookByISBN(cleanCode);
                }
                return null;
        }
    }

    private Book findBookByISBN(String isbn) {
        // Простая проверка по ISBN
        switch (isbn) {
            case "9785171505953":
                return new Book("Мастер и Маргарита", "Михаил Булгаков",
                        "Великий роман о добре и зле, любви и предательстве",
                        "", "9785171505953");

            case "9785171505960":
                return new Book("Преступление и наказание", "Федор Достоевский",
                        "Роман о моральных терзаниях студента Раскольникова",
                        "", "9785171505960");

            // ... другие ISBN

            default:
                return null;
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == CAMERA_PERMISSION_REQUEST) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startScanning();
            } else {
                Toast.makeText(this, "Для сканирования нужен доступ к камере", Toast.LENGTH_SHORT).show();
                finish();
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        barcodeView.resume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        barcodeView.pause();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

}