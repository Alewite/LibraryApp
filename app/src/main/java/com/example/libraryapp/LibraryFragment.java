package com.example.libraryapp;

import androidx.fragment.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

public class LibraryFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_library, container, false);

        Button btnScanQR = view.findViewById(R.id.btn_scan_qr);
        btnScanQR.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), ScanActivity.class));
        });

        return view;
    }
}