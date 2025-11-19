package com.example.lab3_3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab3_3.DatabaseHelper;
import com.example.lab3_3.R;
import com.example.lab3_3.Student;

public class StudentDetailActivity extends AppCompatActivity {
    TextView tvMSSV, tvName, tvClass;
    Button btnEdit, btnDelete;
    DatabaseHelper db;
    int studentId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_detail);

        tvMSSV = findViewById(R.id.tvMSSV);
        tvName = findViewById(R.id.tvName);
        tvClass = findViewById(R.id.tvClass);
        btnEdit = findViewById(R.id.btnEdit);
        btnDelete = findViewById(R.id.btnDelete);
        db = new DatabaseHelper(this);

        studentId = getIntent().getIntExtra("id", -1);
        Student s = db.getStudentById(studentId);
        if (s != null) {
            tvMSSV.setText("MSSV: " + s.getMssv());
            tvName.setText("Họ tên: " + s.getName());
            tvClass.setText("Lớp: " + s.getClassName());
        }

        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDetailActivity.this, EditStudentActivity.class);
            intent.putExtra("id", studentId);
            startActivity(intent);
        });

        btnDelete.setOnClickListener(v -> {
            db.deleteStudent(studentId);
            Toast.makeText(this, "Đã xóa sinh viên", Toast.LENGTH_SHORT).show();
            finish(); // quay lại màn hình trước
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Cập nhật lại thông tin nếu vừa sửa
        Student s = db.getStudentById(studentId);
        if (s != null) {
            tvMSSV.setText("MSSV: " + s.getMssv());
            tvName.setText("Họ tên: " + s.getName());
            tvClass.setText("Lớp: " + s.getClassName());
        }
    }
}
