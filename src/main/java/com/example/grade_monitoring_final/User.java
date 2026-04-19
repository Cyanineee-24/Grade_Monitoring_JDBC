package com.example.grade_monitoring_final;

public class User {
    public int id, type;
    public String username, password, firstname, lastname;

    public User(int id, int type, String username, String password, String firstname, String lastname) {
        this.id = id;
        this.type = type;
        this.username = username;
        this.password = password;
        this.firstname = firstname;
        this.lastname = lastname;
    }

    @Override
    public String toString() {
        return firstname + " " + lastname;
    }
}
