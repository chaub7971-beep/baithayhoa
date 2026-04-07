package com.example.myapplication;

import androidx.annotation.NonNull;

public class Student {
    private String name;
    private String id;
    private String birth;
    private String city;
    private String course;

    public Student(String name, String id, String birth, String city, String course) {
        this.name = name;
        this.id = id;
        this.birth = birth;
        this.city = city;
        this.course = course;
    }

    public String getName() { return name; }
    public String getId() { return id; }
    public String getBirth() { return birth; }
    public String getCity() { return city; }
    public String getCourse() { return course; }

    @NonNull
    @Override
    public String toString() {
        return name;
    }
}
