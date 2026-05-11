package com.example.arimodifgarage;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView tvNama = findViewById(R.id.resNama);
        TextView tvEmail = findViewById(R.id.resEmail);
        TextView tvKendaraan = findViewById(R.id.resKendaraan);
        TextView tvJam = findViewById(R.id.resJam);
        TextView tvLayanan = findViewById(R.id.resLayanan);
        TextView tvTampilan = findViewById(R.id.resTampilan);
        TextView tvTambahan = findViewById(R.id.resTambahan);
        Button btnBack = findViewById(R.id.btnBack);

        Intent intent = getIntent();
        tvNama.setText(": " + intent.getStringExtra("NAMA"));
        tvEmail.setText(": " + intent.getStringExtra("EMAIL"));
        tvKendaraan.setText(": " + intent.getStringExtra("KENDARAAN"));
        tvJam.setText(": " + intent.getStringExtra("JAM"));
        tvLayanan.setText(": " + intent.getStringExtra("LAYANAN"));
        tvTampilan.setText(": " + intent.getStringExtra("TAMPILAN"));
        tvTambahan.setText(": " + intent.getStringExtra("TAMBAHAN"));

        btnBack.setOnClickListener(v -> {
            Intent nextIntent = new Intent(ResultActivity.this, StatusActivity.class);
            startActivity(nextIntent);
        });
    }
}
