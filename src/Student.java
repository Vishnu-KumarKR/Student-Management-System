// package src; // Removed to fix IDE path mismatch

import org.bson.types.ObjectId;

public class Student {
    private ObjectId id;
    private String name;
    private String email;
    private String course;
    private double gpa;

    public Student(String name, String email, String course, double gpa) {
        this.name = name;
        this.email = email;
        this.course = course;
        this.gpa = gpa;
    }

    public Student(ObjectId id, String name, String email, String course, double gpa) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.gpa = gpa;
    }

    // Getters and Setters
    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %-15s | Email: %-20s | Course: %-10s | GPA: %.2f",
                (id != null ? id.toString() : "N/A"), name, email, course, gpa);
    }
}
