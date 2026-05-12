package com.example.gogo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ChuyenTienActivity extends AppCompatActivity {

    EditText edtNguoiNhan, edtTien, edtNoiDung;
    Button btnGui;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chuyentien);

        db = new DatabaseHelper(this);

        edtNguoiNhan = findViewById(R.id.edtNguoiNhan);
        edtTien = findViewById(R.id.edtTien);
        edtNoiDung = findViewById(R.id.edtNoiDung);
        btnGui = findViewById(R.id.btnGui);

        String sdtQR = getIntent().getStringExtra("sdt_qr");
        if (sdtQR != null) {
            edtNguoiNhan.setText(sdtQR);
        }

        btnGui.setOnClickListener(v -> {

            String sdtNhan = edtNguoiNhan.getText().toString();
            String tienText = edtTien.getText().toString();
            String noiDung = edtNoiDung.getText().toString();

            if (tienText.isEmpty()) {
                Toast.makeText(this,"Nhập số tiền",Toast.LENGTH_SHORT).show();
                return;
            }

            double soTien = Double.parseDouble(tienText);

            //  Thêm loại "Chuyển tiền"
            boolean kq = db.chuyenTien(sdtNhan, soTien, noiDung, "Chuyển tiền");

            if (kq) {
                Intent intent = new Intent(this, BienLaiActivity.class);
                intent.putExtra("sotien", soTien);
                intent.putExtra("nguoinhan", sdtNhan);
                intent.putExtra("noidung", noiDung);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this,"Số dư không đủ hoặc lỗi giao dịch",Toast.LENGTH_SHORT).show();
            }
        });
    }
}