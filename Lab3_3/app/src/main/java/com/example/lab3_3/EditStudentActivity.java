package com.example.lab3_3;


import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditStudentActivity extends AppCompatActivity {
    EditText edtMSSV, edtName, edtClass;
    Button btnUpdate;
    DatabaseHelper db;
    int studentId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_student);

        edtMSSV = findViewById(R.id.edtMSSV);
        edtName = findViewById(R.id.edtName);
        edtClass = findViewById(R.id.edtClass);
        btnUpdate = findViewById(R.id.btnUpdate);
        db = new DatabaseHelper(this);

        studentId = getIntent().getIntExtra("id", -1);
        Student s = db.getStudentById(studentId);
        if (s != null) {
            edtMSSV.setText(s.getMssv());
            edtName.setText(s.getName());
            edtClass.setText(s.getClassName());
        }

        btnUpdate.setOnClickListener(v -> {
            String newMSSV = edtMSSV.getText().toString();
            String newName = edtName.getText().toString();
            String newClass = edtClass.getText().toString();

            Student updated = new Student(studentId, newMSSV, newName, newClass);
            db.updateStudent(updated);
            Toast.makeText(this, "Đã cập nhật sinh viên", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
