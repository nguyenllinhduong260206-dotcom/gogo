package com.example.gogo;

import android.database.Cursor;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class LichSuActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<GiaoDich> list;
    DatabaseHelper db;
    GiaoDichAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lichsu);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        db = new DatabaseHelper(this);
        list = new ArrayList<>();

        Cursor cursor = db.getAllGiaoDich();

        while(cursor.moveToNext()){
            list.add(new GiaoDich(
                    cursor.getString(1),
                    cursor.getDouble(2),
                    cursor.getString(3)
            ));
        }

        adapter = new GiaoDichAdapter(list);
        recyclerView.setAdapter(adapter);
    }
}