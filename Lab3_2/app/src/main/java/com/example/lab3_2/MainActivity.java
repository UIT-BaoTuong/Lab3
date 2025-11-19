package com.example.lab3_2;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.util.List;

public class MainActivity extends Activity {

    EditText edtName, edtPhone;
    Button btnAdd;
    ListView listView;

    DatabaseHandler db;
    List<Contact> contactList;
    ContactAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edtName);
        edtPhone = findViewById(R.id.edtPhone);
        btnAdd = findViewById(R.id.btnAdd);
        listView = findViewById(R.id.listView);

        db = new DatabaseHandler(this);
        contactList = db.getAllContacts();
        adapter = new ContactAdapter(this, contactList);
        listView.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String phone = edtPhone.getText().toString().trim();

            if (!name.isEmpty() && !phone.isEmpty()) {
                db.addContact(new Contact(name, phone));
                contactList.clear();
                contactList.addAll(db.getAllContacts());
                adapter.notifyDataSetChanged();
                edtName.setText("");
                edtPhone.setText("");
            } else {
                Toast.makeText(this, "Please enter both name and phone", Toast.LENGTH_SHORT).show();
            }
        });

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            Contact contact = contactList.get(position);
            db.deleteContact(contact);
            contactList.remove(position);
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Deleted: " + contact.getName(), Toast.LENGTH_SHORT).show();
            return true;
        });
    }
}
