package com.example.hw3;

public class Course {
    private Roster roster;

    public Course() {
        roster = new Roster(); // composition: Course owns its Roster
    }

    public Roster getRoster() {
        return roster;
    }

    public void addStudent(Student s) {
        roster.addStudent(s);
    }

    @Override
    public String toString() {
        return "Course{\n" + roster.toString() + "}";
    }
}
