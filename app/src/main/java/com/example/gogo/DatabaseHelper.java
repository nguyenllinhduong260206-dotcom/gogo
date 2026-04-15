package com.example.gogo;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public DatabaseHelper(Context context) {
        super(context, "gogo.db", null, 3);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE user(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "ten TEXT," +
                "sdt TEXT," +
                "sodu REAL)");

        db.execSQL("CREATE TABLE giaodich(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nguoinhan TEXT," +
                "sotien REAL," +
                "noidung TEXT)");

        db.execSQL("CREATE TABLE nganhang(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "tennganhang TEXT," +
                "sotaikhoan TEXT)");

        db.execSQL("INSERT INTO user(ten,sdt,sodu) VALUES('Nguyen Van A','0988888888',5000000)");
        db.execSQL("INSERT INTO user(ten,sdt,sodu) VALUES('Tran Van B','0977777777',3000000)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 3) {
            db.execSQL("CREATE TABLE IF NOT EXISTS nganhang(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "tennganhang TEXT," +
                    "sotaikhoan TEXT)");
        }
    }

    public boolean chuyenTien(String sdtNhan, double soTien, String noiDung) {
        SQLiteDatabase db = this.getWritableDatabase();
        
        // 1. Kiểm tra số dư hiện tại của người gửi (mặc định là 0988888888)
        double soDuHienTai = getSoDu();
        if (soDuHienTai < soTien) {
            return false; // Không đủ tiền
        }

        db.beginTransaction();
        try {
            // 2. Trừ tiền người gửi
            db.execSQL("UPDATE user SET sodu = sodu - " + soTien + " WHERE sdt = '0988888888'");

            // 3. Cộng tiền cho người nhận (nếu có trong hệ thống)
            db.execSQL("UPDATE user SET sodu = sodu + " + soTien + " WHERE sdt = '" + sdtNhan + "'");

            // 4. Lưu lịch sử giao dịch
            ContentValues values = new ContentValues();
            values.put("nguoinhan", sdtNhan);
            values.put("sotien", soTien);
            values.put("noidung", noiDung);
            db.insert("giaodich", null, values);

            db.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            return false;
        } finally {
            db.endTransaction();
        }
    }

    public boolean lienKetNganHang(String tenNH, String soTK) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("tennganhang", tenNH);
        values.put("sotaikhoan", soTK);
        long result = db.insert("nganhang", null, values);
        return result != -1;
    }

    public Cursor getNganHangLienKet() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM nganhang", null);
    }

    public double getSoDu() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT sodu FROM user WHERE sdt='0988888888'", null);
        if (c.moveToFirst()) {
            double soDu = c.getDouble(0);
            c.close();
            return soDu;
        }
        c.close();
        return 0;
    }

    public Cursor getAllGiaoDich() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM giaodich", null);
    }
}