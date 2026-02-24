package com.example.hw3;

public class UndergradStudent extends Student {
    private int year;

    public UndergradStudent(String name, int id, int year) {
        super(name, id);
        this.year = year;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "UndergradStudent{name='" + getName() + "', id=" + getId() + ", year=" + year + "}";
    }
}
