package com.example.gogo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView txtSoDu;
    View btnChuyen, btnLichSu, btnLienKet, btnThongKe, btnSettings, btnDien, btnNuoc, btnMyQR;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);

        txtSoDu = findViewById(R.id.txtSoDu);
        btnChuyen = findViewById(R.id.btnChuyen);
        btnLichSu = findViewById(R.id.btnLichSu);
        btnLienKet = findViewById(R.id.btnLienKet);
        btnThongKe = findViewById(R.id.btnThongKe);
        btnSettings = findViewById(R.id.btnSettings);
        btnDien = findViewById(R.id.btnDien);
        btnNuoc = findViewById(R.id.btnNuoc);
        btnMyQR = findViewById(R.id.btnMyQR);

        updateSoDu();

        btnChuyen.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ChuyenTienActivity.class);
            startActivity(intent);
        });

        btnLichSu.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LichSuActivity.class);
            startActivity(intent);
        });

        btnLienKet.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LienKetActivity.class);
            startActivity(intent);
        });

        btnThongKe.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ThongKeActivity.class);
            startActivity(intent);
        });

        btnSettings.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
        });

        btnDien.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ThanhToanHoaDonActivity.class);
            intent.putExtra("loai", "Điện");
            startActivity(intent);
        });

        btnNuoc.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ThanhToanHoaDonActivity.class);
            intent.putExtra("loai", "Nước");
            startActivity(intent);
        });

        btnMyQR.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MyQRActivity.class);
            startActivity(intent);
        });
    }

    private void updateSoDu() {
        txtSoDu.setText(String.format("%,.0f", db.getSoDu()));
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateSoDu();
    }
}