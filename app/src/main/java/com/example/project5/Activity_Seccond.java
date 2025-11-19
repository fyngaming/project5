package com.example.project5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Activity_Seccond extends AppCompatActivity {
    private TextView textHitung, textHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_seccond);

        textHitung = findViewById(R.id.textHitung);
        textHasil = findViewById(R.id.textHasil);

        Intent intent = getIntent();
        if (intent != null) {
            String hitung = intent.getStringExtra(MainActivity.EXTRA_HITUNG);
            String hasil = intent.getStringExtra(MainActivity.EXTRA_HASIL);

            if (hitung != null) {
                textHitung.setText(hitung + " =");
            }

            if (hasil != null) {
                textHasil.setText(hasil);
                // Atur ukuran font berdasarkan panjang hasil
                setDynamicTextSize(hasil);
            }
        }
    }

    // Method untuk mengatur ukuran font secara dinamis
    private void setDynamicTextSize(String hasil) {
        int length = hasil.length();

        if (length <= 5) {
            // Untuk hasil pendek (contoh: 2, 12, 3,5)
            textHasil.setTextSize(120);
        } else if (length <= 8) {
            // Untuk hasil sedang (contoh: 2,666667)
            textHasil.setTextSize(80);
        } else if (length <= 12) {
            // Untuk hasil panjang (contoh: 12345,6789)
            textHasil.setTextSize(60);
        } else {
            // Untuk hasil sangat panjang
            textHasil.setTextSize(40);
        }
    }
}