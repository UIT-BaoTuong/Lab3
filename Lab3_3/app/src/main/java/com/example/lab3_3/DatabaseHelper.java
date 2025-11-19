package com.example.lab3_3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "students.db";
    private static final int DB_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE students (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "mssv TEXT," +
                "name TEXT," +
                "class TEXT)";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {}

    public void addStudent(Student s) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("mssv", s.getMssv());
        values.put("name", s.getName());
        values.put("class", s.getClassName());
        db.insert("students", null, values);
        db.close();
    }

    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM students", null);
        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String mssv = cursor.getString(1);
            String name = cursor.getString(2);
            String className = cursor.getString(3);
            list.add(new Student(id, mssv, name, className));
        }
        cursor.close();
        db.close();
        return list;
    }

    public Student getStudentById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM students WHERE id = ?", new String[]{String.valueOf(id)});
        if (cursor.moveToFirst()) {
            String mssv = cursor.getString(1);
            String name = cursor.getString(2);
            String className = cursor.getString(3);
            cursor.close();
            db.close();
            return new Student(id, mssv, name, className);
        }
        cursor.close();
        db.close();
        return null;
    }

    public void updateStudent(Student s) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("mssv", s.getMssv());
        values.put("name", s.getName());
        values.put("class", s.getClassName());
        db.update("students", values, "id = ?", new String[]{String.valueOf(s.getId())});
        db.close();
    }

    public void deleteStudent(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("students", "id = ?", new String[]{String.valueOf(id)});
        db.close();
    }
}
