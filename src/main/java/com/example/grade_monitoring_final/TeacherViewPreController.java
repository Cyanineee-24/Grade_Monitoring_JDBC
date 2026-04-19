package com.example.grade_monitoring_final;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.sql.*;
import java.util.ArrayList;

public class TeacherViewPreController {

    @FXML
    private Button buttonGrade;

    @FXML
    private Button buttonLogOut;

    @FXML
    private ListView<Subject> lvDisplay;

    @FXML
    private Label teacherNameLabel2;

    @FXML
    private Label teacherNameLabel21;

    @FXML
    private Label labelFirstName;

    @FXML
    private Label labelLastName;

    private User currentUser = null;
    private ObservableList<Subject> display;
    private ArrayList<Subject> subjects = new ArrayList<>();
    private Subject selectedSub;
    private TeacherViewController teacherViewController;
    private LoginController loginController;

    public void refresh(User u) {
        display.clear();
        currentUser = u;
        if (currentUser != null) {
            labelLastName.setText(currentUser.lastname + ",");
            labelFirstName.setText(currentUser.firstname);

            for (Subject s : subjects) {
                if (s.handler_id == currentUser.id) {
                    display.add(s);
                }
            }
        }
    }

    public void onLogOut() {
        MainApp.MAIN_STAGE.setScene(Scenes.LOGIN_VIEW);
        loginController = Scenes.loginfxml.getController();
        loginController.initialize(); //realods users FROM DB;
    }

    public void onGrade(){
        MainApp.MAIN_STAGE.setScene(Scenes.TEACHER_VIEW);
        teacherViewController = Scenes.teacherfxml.getController();
        teacherViewController.refresh(currentUser, selectedSub);
    }
    public void initialize() {
        display = FXCollections.observableArrayList();

        lvDisplay.setItems(display);

        String URL = "jdbc:mysql://localhost:3306/csit228prefinalf2";
        String USERNAME = "root";
        String PASS = "";

        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASS);
             Statement stmt = conn.createStatement()) {

            String query = "SELECT * FROM subject";

            ResultSet resultSet = stmt.executeQuery(query);

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                int handler_id = resultSet.getInt("handled_by");
                String name = resultSet.getString("name");
                String code = resultSet.getString("code");

                System.out.println("INTILIAZED FROM TEACHER PRE SCREEN | " + id + " " + code + " " + name + " " + handler_id);
                Subject s = new Subject(id, handler_id, name, code);
                subjects.add(s);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void onSelect(){
        selectedSub = lvDisplay.getSelectionModel().getSelectedItem();
    }
}
