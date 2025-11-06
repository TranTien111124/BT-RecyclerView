package com.example.recyclerviewdemo;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    MyAdapter adapter;
    List<String> nameList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);

        // Dữ liệu mẫu
        nameList = new ArrayList<>();
        nameList.add("Trần Tiến");
        nameList.add("Trần Thị B");
        nameList.add("Lê Văn C");
        nameList.add("Phạm Thị D");
        nameList.add("Huỳnh Văn E");

        // Gán Adapter + Layout
        adapter = new MyAdapter(this, nameList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
}
