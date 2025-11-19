package com.example.lab3_3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class AddStudentActivity extends AppCompatActivity {
    EditText edtMSSV, edtName, edtClass;
    Button btnSave;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_student);

        edtMSSV = findViewById(R.id.edtMSSV);
        edtName = findViewById(R.id.edtName);
        edtClass = findViewById(R.id.edtClass);
        btnSave = findViewById(R.id.btnSave);
        db = new DatabaseHelper(this);

        btnSave.setOnClickListener(v -> {
            Student s = new Student(0, edtMSSV.getText().toString(), edtName.getText().toString(), edtClass.getText().toString());
            db.addStudent(s);
            finish();
        });
    }
}
