package com.example.lab3_4;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        dbHelper = new DatabaseHelper(this);

        try {
            dbHelper.createDatabase();
            Toast.makeText(this, "Đã sao chép CSDL thành công", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, "Lỗi khi sao chép CSDL", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }

        List<Student> students = dbHelper.getAllStudents();
        StudentAdapter adapter = new StudentAdapter(this, students);
        listView.setAdapter(adapter);
    }
}
