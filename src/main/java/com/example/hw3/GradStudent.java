package com.example.hw3;

public class GradStudent extends Student {
    private String thesisTitle;

    public GradStudent(String name, int id, String thesisTitle) {
        super(name, id);
        this.thesisTitle = thesisTitle;
    }

    public String getThesisTitle() {
        return thesisTitle;
    }

    public void setThesisTitle(String thesisTitle) {
        this.thesisTitle = thesisTitle;
    }

    @Override
    public String toString() {
        return "GradStudent{name='" + getName() + "', id=" + getId() + ", thesisTitle='" + thesisTitle + "'}";
    }
}
