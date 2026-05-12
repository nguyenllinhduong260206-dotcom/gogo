package com.example.gogo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BienLaiActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bienlai);

        TextView txtSoTien = findViewById(R.id.txtSoTienBill);
        TextView txtNguoiNhan = findViewById(R.id.txtNguoiNhanBill);
        TextView txtNoiDung = findViewById(R.id.txtNoiDungBill);
        Button btnHome = findViewById(R.id.btnVeTrangChu);

        Intent intent = getIntent();
        double soTien = intent.getDoubleExtra("sotien", 0);
        String nguoiNhan = intent.getStringExtra("nguoinhan");
        String noiDung = intent.getStringExtra("noidung");

        txtSoTien.setText(String.format("%,.0f đ", soTien));
        txtNguoiNhan.setText(nguoiNhan);
        txtNoiDung.setText(noiDung);

        btnHome.setOnClickListener(v -> {
            Intent i = new Intent(this, MainActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(i);
            finish();
        });
    }
}