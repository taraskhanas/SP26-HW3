package com.example.hw3;

import java.util.ArrayList;

public class Roster {
    private ArrayList<Student> students;

    public Roster() {
        students = new ArrayList<>();
    }

    public void addStudent(Student s) {
        if (s != null) {
            students.add(s);
        }
    }

    public boolean removeStudent(int id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                students.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    @Override
    public String toString() {
        if (students.isEmpty()) return "Roster is empty.";
        StringBuilder sb = new StringBuilder("Roster:\n");
        for (Student s : students) {
            sb.append("  ").append(s).append("\n");
        }
        return sb.toString();
    }
}
