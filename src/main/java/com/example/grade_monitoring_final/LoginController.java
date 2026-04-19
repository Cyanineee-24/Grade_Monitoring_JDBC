package com.example.grade_monitoring_final;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.*;

import static com.example.grade_monitoring_final.MainApp.USERS;

public class LoginController {

    @FXML
    private Button buttonLogin;

    @FXML
    private PasswordField passwordfieldPassword;

    @FXML
    private TextField textfieldUsername;
    private StudentViewController studentViewController;
    private TeacherViewPreController teacherViewPreController;

    public void initialize(){
        String URL = "jdbc:mysql://localhost:3306/csit228prefinalf2";
        String USERNAME = "root";
        String PASSWORD = "";

        try(Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            Statement stmt = conn.createStatement()){

            String query = "SELECT * FROM users";

            ResultSet resultSet = stmt.executeQuery(query);

            while(resultSet.next()){
                int id =resultSet.getInt("id");
                int type = resultSet.getInt("type");
                String username = resultSet.getString("username");
                String password = resultSet.getString("password");
                String firstname = resultSet.getString("first_name");
                String lastname = resultSet.getString("last_name");


                User addUser = new User(id,type,username,password,firstname,lastname);
                USERS.add(addUser);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void onLogin(){

        // store input values;
        String username = textfieldUsername.getText();
        String password = passwordfieldPassword.getText();
        boolean match = false;
        User gotUser = null;

        for(User u : USERS) {
            if(username.equals(u.username) && password.equals(u.password)) {
                match = true;
                gotUser = u;
                System.out.println(gotUser);
                break;
            }
        }

        if(match){
            switch (gotUser.type) {
                case 1:
                    MainApp.MAIN_STAGE.setScene(Scenes.TEACHER_PREVIEW);
                    teacherViewPreController = Scenes.teacherprefxml.getController();
                    teacherViewPreController.refresh(gotUser);
                    break;

                case 2:
                    MainApp.MAIN_STAGE.setScene(Scenes.STUDENT_VIEW);
                    studentViewController = Scenes.studentviewfxml.getController();
                    studentViewController.refresh(gotUser);
                    break;

                default:
                    System.out.println("Error in user type!");
            }
        }

    }
    public void clear(){
        textfieldUsername.clear();
        passwordfieldPassword.clear();
        USERS.clear();
    }
}