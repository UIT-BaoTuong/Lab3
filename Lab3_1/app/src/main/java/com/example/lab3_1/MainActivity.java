package com.example.lab3_1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText edtName;
    Button btnAdd;
    ListView listView;

    DatabaseHelper dbHelper;
    ArrayList<User> userList;
    UserAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edtName);
        btnAdd = findViewById(R.id.btnAdd);
        listView = findViewById(R.id.listView);

        dbHelper = new DatabaseHelper(this);
        userList = dbHelper.getAllUsers();
        adapter = new UserAdapter(this, userList);
        listView.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            if (!name.isEmpty()) {
                dbHelper.insertUser(name);
                userList.clear();
                userList.addAll(dbHelper.getAllUsers());
                adapter.notifyDataSetChanged();
                edtName.setText("");
            } else {
                Toast.makeText(this, "Please enter a name", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
