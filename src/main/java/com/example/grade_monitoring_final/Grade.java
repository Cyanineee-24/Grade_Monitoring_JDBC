package com.example.grade_monitoring_final;

public class Grade {
    public int id, subject_id, student_id;
    public double grade;

    public Grade(int id, int subject_id, int student_id, double grade) {
        this.id = id;
        this.subject_id = subject_id;
        this.student_id = student_id;
        this.grade = grade;
    }


}
