package com.example.grade_monitoring_final;

import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class MainApp extends Application {

    static Stage MAIN_STAGE;
    static ArrayList<User> USERS = new ArrayList<>();
    @Override

    public void start(Stage stage) throws IOException {
        stage.setTitle("FUCK THIS IS HARD");
        stage.setScene(Scenes.LOGIN_VIEW);
        stage.show();

        MAIN_STAGE = stage;
    }
}
