package com.example.gogo;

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

        btnGui.setOnClickListener(v -> {

            String sdtNhan = edtNguoiNhan.getText().toString();
            String tienText = edtTien.getText().toString();
            String noiDung = edtNoiDung.getText().toString();

            if (tienText.isEmpty()) {
                Toast.makeText(this,"Nhập số tiền",Toast.LENGTH_SHORT).show();
                return;
            }

            double soTien = Double.parseDouble(tienText);

            boolean kq = db.chuyenTien(sdtNhan, soTien, noiDung);

            if (kq) {
                Toast.makeText(this,"Chuyển tiền thành công",Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this,"Lỗi giao dịch",Toast.LENGTH_SHORT).show();
            }
        });
    }
}