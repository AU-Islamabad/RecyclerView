package com.example.recyclerviewexample;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

       recyclerView = findViewById(R.id.recyclerView);
// Sample data
        List<ExamItem> examList = new ArrayList<>();

        examList.add(new ExamItem("Math Exam", "May 23, 2015",
                "Best of Luck", R.drawable.schedule,
                R.drawable.school));

        examList.add(new ExamItem("Science Exam", "June 10, 2015",
                "Do Well", R.drawable.schedule,
                R.drawable.school));

        examList.add(new ExamItem("History Exam", "July 15, 2015",
                "All the Best", R.drawable.schedule,
                R.drawable.school));

        examList.add(new ExamItem("English Exam", "August 1, 2015",
                "Stay Confident", R.drawable.schedule,
                R.drawable.school));


        // Set LayoutManager
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Set Adapter
        MyAdapter adapter = new MyAdapter(examList);
        recyclerView.setAdapter(adapter);
    }
}