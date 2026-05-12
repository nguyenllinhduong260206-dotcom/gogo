package com.example.gogo;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ThongKeActivity extends AppCompatActivity {
    DatabaseHelper db;
    View barDien, barNuoc, barChuyen;
    TextView txtTongChi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thongke);

        db = new DatabaseHelper(this);
        barDien = findViewById(R.id.bar1);
        barNuoc = findViewById(R.id.bar2);
        barChuyen = findViewById(R.id.bar3);
        txtTongChi = findViewById(R.id.txtTongChi);

        updateChart();
    }

    private void updateChart() {
        double tienDien = db.getTongTienTheoLoai("Điện");
        double tienNuoc = db.getTongTienTheoLoai("Nước");
        double tienChuyen = db.getTongTienTheoLoai("Chuyển tiền");

        double tong = tienDien + tienNuoc + tienChuyen;
        txtTongChi.setText("Tổng chi tiêu: " + String.format("%,.0f", tong) + " đ");

        double max = Math.max(tienDien, Math.max(tienNuoc, tienChuyen));
        if (max == 0) max = 1;

        // Giả sử chiều cao tối đa của biểu đồ là 200dp (quy đổi ra px cho đơn giản hoặc dùng weight)
        // Ở đây ta dùng weight trong XML là tốt nhất, nhưng nếu dùng height trực tiếp:
        setBarHeight(barDien, tienDien, max);
        setBarHeight(barNuoc, tienNuoc, max);
        setBarHeight(barChuyen, tienChuyen, max);
        
        // Cột thứ 4 có thể để trống hoặc dùng cho mục khác
        findViewById(R.id.bar4).setVisibility(View.GONE);
    }

    private void setBarHeight(View bar, double value, double max) {
        ViewGroup.LayoutParams params = bar.getLayoutParams();
        // Chiều cao cơ bản 250dp trong XML, ta tính toán tỷ lệ
        // Để đơn giản, ta gán trực tiếp vào pixel hoặc dùng tỉ lệ phần trăm của container
        params.height = (int) ((value / max) * 500); // 500px tương đương khoảng 200dp
        if (params.height < 50 && value > 0) params.height = 50; // Chiều cao tối thiểu nếu có tiền
        bar.setLayoutParams(params);
    }
}