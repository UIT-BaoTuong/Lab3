package com.example.lab3_3;

public class Student {
    private int id;
    private String mssv;
    private String name;
    private String className;

    public Student(int id, String mssv, String name, String className) {
        this.id = id;
        this.mssv = mssv;
        this.name = name;
        this.className = className;
    }

    public int getId() { return id; }
    public String getMssv() { return mssv; }
    public String getName() { return name; }
    public String getClassName() { return className; }

    public void setMssv(String mssv) { this.mssv = mssv; }
    public void setName(String name) { this.name = name; }
    public void setClassName(String className) { this.className = className; }
}
