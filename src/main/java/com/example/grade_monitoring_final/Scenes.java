package com.example.grade_monitoring_final;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;

import java.io.IOException;

public class Scenes {
    static FXMLLoader loginfxml = new FXMLLoader(Scenes.class.getResource("login-view.fxml"));
    static Scene LOGIN_VIEW;

    static FXMLLoader studentviewfxml = new FXMLLoader(Scenes.class.getResource("student-view.fxml"));
    static Scene STUDENT_VIEW;

    static FXMLLoader teacherfxml = new FXMLLoader(Scenes.class.getResource("teacher-view.fxml"));
    static Scene TEACHER_VIEW;

    static FXMLLoader teacherprefxml = new FXMLLoader(Scenes.class.getResource("teacher-view-pre.fxml"));
    static Scene TEACHER_PREVIEW;

    static {
        try {
            LOGIN_VIEW = new Scene(loginfxml.load(), 600, 500);
            STUDENT_VIEW = new Scene(studentviewfxml.load(), 600, 500);
            TEACHER_VIEW= new Scene(teacherfxml.load(), 600, 500);
            TEACHER_PREVIEW = new Scene(teacherprefxml.load(), 600, 500);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
