package com.example.grade_monitoring_final;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.sql.*;
import java.util.ArrayList;

public class StudentViewController {

    @FXML
    private Button buttonLogOut;

    @FXML
    private Label labelCourseCode;

    @FXML
    private Label labelCourseName;

    @FXML
    private Label labelFirstName;

    @FXML
    private Label labelGrade;

    @FXML
    private Label labelLastName;

    @FXML
    private ListView<String> lvDisplay;

    public User currentUser = null;
    public ArrayList<Grade> grades = new ArrayList<>();
    public ArrayList<Subject> subjects = new ArrayList<>();

    ObservableList<String> displays;
    public LoginController loginController;

    public void refresh(User u){
        displays.clear(); // clears the observable list
        currentUser = u;
        if(currentUser != null){
            labelLastName.setText(currentUser.lastname + ",");
            labelFirstName.setText(currentUser.firstname);
        }

        for(Grade g: grades){
            if(u.id == g.student_id) {
                Subject s = null;
                for(Subject sub : subjects){
                    if(sub.id == g.subject_id){
                        s = sub;
                        break;
                    }
                }
                if(s != null){
                    displays.add(s.code + "\t" + s.name + "\t" + String.format("%.1f", g.grade));
                };
            }
        }
    }

    public void onLogOut(){
        MainApp.MAIN_STAGE.setScene(Scenes.LOGIN_VIEW);
        loginController = Scenes.loginfxml.getController();
        loginController.initialize();
    }

    public void initialize(){
        displays = FXCollections.observableArrayList();

        lvDisplay.setItems(displays);

        String URL = "jdbc:mysql://localhost:3306/csit228prefinalf2";
        String USERNAME = "root";
        String PASSWORD = "";

        try(Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            Statement stmt = conn.createStatement()){

            ResultSet resultSet = stmt.executeQuery("SELECT * FROM grade");
            while(resultSet.next()){
                int id = resultSet.getInt("id");
                int subjectId = resultSet.getInt("subject_id");
                int studentId = resultSet.getInt("student_id");
                double grade = resultSet.getDouble("grade");
                grades.add(new Grade(id, subjectId, studentId, grade));
            }

// THEN read all subjects using a separate statement
            Statement stmt2 = conn.createStatement();
            ResultSet subjectRS = stmt2.executeQuery("SELECT * FROM subject");
            while(subjectRS.next()){
                int sid = subjectRS.getInt("id");
                String code = subjectRS.getString("code");
                String name = subjectRS.getString("name");
                int handled_by = subjectRS.getInt("handled_by");
                subjects.add(new Subject(sid, handled_by, name, code));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
