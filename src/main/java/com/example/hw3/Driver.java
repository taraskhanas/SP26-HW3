package com.example.hw3;

public class Driver {
    public static void main(String[] args) {

        Course course = new Course();

        // create students
        Student s1 = new Student("Alex Brown", 101);
        UndergradStudent s2 = new UndergradStudent("Petro Petrenko", 102, 2);
        GradStudent s3 = new GradStudent("Artem Shevchenko", 201, "AI in Education");

        // add to course roster
        course.addStudent(s1);
        course.addStudent(s2);
        course.addStudent(s3);

        System.out.println("=== After adding students ===");
        System.out.println(course.getRoster());

        // remove one
        boolean removed = course.getRoster().removeStudent(102);
        System.out.println("Removed id 102? " + removed);

        System.out.println("\n=== After removing student 102 ===");
        System.out.println(course.getRoster());

        // show inheritance works
        System.out.println("\n=== Polymorphism demo ===");
        for (Student s : course.getRoster().getStudents()) {
            System.out.println(s.toString());
        }
    }
}
