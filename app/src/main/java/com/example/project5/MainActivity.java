package com.example.project5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText editBil1, editBil2;
    public static final String EXTRA_HITUNG = "HITUNG";
    public static final String EXTRA_HASIL = "HASIL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        editBil1 = findViewById(R.id.editBil1);
        editBil2 = findViewById(R.id.editBil2);
    }

    public void tambah(View view) {
        if (validateInput()) {
            double bil1 = Double.parseDouble(editBil1.getText().toString());
            double bil2 = Double.parseDouble(editBil2.getText().toString());
            double hasil = bil1 + bil2;
            openSecond(bil1+" + "+bil2, hasil);
        }
    }

    public void kurang(View view) {
        if (validateInput()) {
            double bil1 = Double.parseDouble(editBil1.getText().toString());
            double bil2 = Double.parseDouble(editBil2.getText().toString());
            double hasil = bil1 - bil2;
            openSecond(bil1+" - "+bil2, hasil);
        }
    }

    public void kali(View view) {
        if (validateInput()) {
            double bil1 = Double.parseDouble(editBil1.getText().toString());
            double bil2 = Double.parseDouble(editBil2.getText().toString());
            double hasil = bil1 * bil2;
            openSecond(bil1+" × "+bil2, hasil);
        }
    }

    public void bagi(View view) {
        if (validateInput()) {
            double bil1 = Double.parseDouble(editBil1.getText().toString());
            double bil2 = Double.parseDouble(editBil2.getText().toString());

            if (bil2 == 0) {
                Toast.makeText(this, "Tidak bisa dibagi dengan nol!", Toast.LENGTH_SHORT).show();
                return;
            }

            double hasil = bil1 / bil2;
            openSecond(bil1+" ÷ "+bil2, hasil);
        }
    }

    private void openSecond(String hitung, double hasil) {
        Intent intent = new Intent(this, Activity_Seccond.class);
        intent.putExtra(EXTRA_HITUNG, hitung);
        intent.putExtra(EXTRA_HASIL, String.valueOf(hasil));
        startActivity(intent);
    }

    private boolean validateInput() {
        if (editBil1.getText().toString().isEmpty() || editBil2.getText().toString().isEmpty()) {
            Toast.makeText(this, "Masukkan kedua bilangan!", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }
}