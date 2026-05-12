package com.example.gogo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ThanhToanHoaDonActivity extends AppCompatActivity {

    TextView txtTitle;
    EditText edtMaKH, edtSoTien;
    Button btnThanhToan;
    DatabaseHelper db;
    String loaiHoaDon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thanhtoan_hoadon);

        db = new DatabaseHelper(this);
        txtTitle = findViewById(R.id.txtTitleHoaDon);
        edtMaKH = findViewById(R.id.edtMaKhachHang);
        edtSoTien = findViewById(R.id.edtSoTienHoaDon);
        btnThanhToan = findViewById(R.id.btnThanhToanHoaDon);

        loaiHoaDon = getIntent().getStringExtra("loai");
        if (loaiHoaDon != null) {
            txtTitle.setText("THANH TOÁN TIỀN " + loaiHoaDon.toUpperCase());
        }

        btnThanhToan.setOnClickListener(v -> {
            String maKH = edtMaKH.getText().toString();
            String tienText = edtSoTien.getText().toString();

            if (maKH.isEmpty() || tienText.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            double soTien = Double.parseDouble(tienText);
            String noiDung = "Thanh toán tiền " + loaiHoaDon + " - MKH: " + maKH;


            boolean kq = db.chuyenTien("Hệ thống", soTien, noiDung, loaiHoaDon);

            if (kq) {
                Intent intent = new Intent(this, BienLaiActivity.class);
                intent.putExtra("sotien", soTien);
                intent.putExtra("nguoinhan", "Hệ thống " + loaiHoaDon);
                intent.putExtra("noidung", noiDung);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Số dư không đủ!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}