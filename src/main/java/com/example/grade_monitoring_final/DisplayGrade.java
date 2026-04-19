package com.example.grade_monitoring_final;

public class DisplayGrade {
    User student;
    Grade grade;

    public DisplayGrade(User student, Grade grade) {
        this.student = student;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return student.lastname + ", " + student.firstname + "\t" + grade.grade;
    }
}
