package com.example.gogo;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LienKetActivity extends AppCompatActivity {

    EditText edtTenNganHang, edtSoTaiKhoan;
    Button btnLienKet;
    TextView txtDanhSachNH;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lienket);

        db = new DatabaseHelper(this);

        edtTenNganHang = findViewById(R.id.edtTenNganHang);
        edtSoTaiKhoan = findViewById(R.id.edtSoTaiKhoan);
        btnLienKet = findViewById(R.id.btnLienKet);
        txtDanhSachNH = findViewById(R.id.txtDanhSachNH);

        loadDanhSachNganHang();

        btnLienKet.setOnClickListener(v -> {
            String tenNH = edtTenNganHang.getText().toString();
            String soTK = edtSoTaiKhoan.getText().toString();

            if (tenNH.isEmpty() || soTK.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean kq = db.lienKetNganHang(tenNH, soTK);
            if (kq) {
                Toast.makeText(this, "Liên kết thành công!", Toast.LENGTH_SHORT).show();
                edtTenNganHang.setText("");
                edtSoTaiKhoan.setText("");
                loadDanhSachNganHang();
            } else {
                Toast.makeText(this, "Lỗi liên kết", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadDanhSachNganHang() {
        Cursor cursor = db.getNganHangLienKet();
        StringBuilder sb = new StringBuilder("Ngân hàng đã liên kết:\n");
        while (cursor.moveToNext()) {
            String ten = cursor.getString(1);
            String stk = cursor.getString(2);
            sb.append("- ").append(ten).append(": ").append(stk).append("\n");
        }
        txtDanhSachNH.setText(sb.toString());
        cursor.close();
    }
}
