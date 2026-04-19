package com.example.grade_monitoring_final;

public class Subject {
    public int id, handler_id;
    public String name, code;

    public Subject(int id, int handler_id, String name, String code) {
        this.id = id;
        this.handler_id = handler_id;
        this.name = name;
        this.code = code;
    }

    @Override
    public String toString() {
        return code + "\t" + name;
    }
}
