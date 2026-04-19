package com.example.grade_monitoring_final;

import java.io.Serializable;

public class User implements Serializable {

    private static final long serialVersionUID = 1l;
    public int id, type;
    public String username,firstname, lastname;
    public transient String password;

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
