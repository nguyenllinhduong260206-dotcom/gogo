package com.example.gogo;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ThongKeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thongke);

        DatabaseHelper db = new DatabaseHelper(this);
        TextView txtTongChi = findViewById(R.id.txtTongChi);

        double tong = 0;
        Cursor cursor = db.getAllGiaoDich();
        while (cursor.moveToNext()) {
            tong += cursor.getDouble(2); // Cột sotien
        }
        cursor.close();

        txtTongChi.setText("Tổng chi tiêu: " + String.format("%,.0f", tong) + " đ");
    }
}