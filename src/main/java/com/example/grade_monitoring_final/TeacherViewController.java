package com.example.grade_monitoring_final;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.sql.*;
import java.util.ArrayList;

public class TeacherViewController {

    @FXML
    private Button buttonGoBack;

    @FXML
    private Button buttonLogOut;

    @FXML
    private Button buttonSaveAll;

    @FXML
    private Button buttonSaveGrade;

    @FXML
    private Label labelCourseName;

    @FXML
    private Label labelFirstName;

    @FXML
    private Label labelLastName;

    @FXML
    private ListView<DisplayGrade> lvDisplay;

    @FXML
    private TextField textfieldEditGrade;

    public ArrayList<Grade> grades = new ArrayList<>();
    public ArrayList<User> users = new ArrayList<>();
    ObservableList<DisplayGrade> displays;
    public DisplayGrade selectedDisplayGrade;
    public int selectedIndex;
    public Subject sc;
    public TeacherViewPreController teacherViewPreController;
    public LoginController loginController;
    public User currentUser = null;

    public void refresh(User u, Subject selectedSub){
        displays.clear();
        currentUser = u;
        sc = selectedSub; // ← make sure this is here

        if(currentUser != null){
            labelLastName.setText(currentUser.lastname + " ");
            labelFirstName.setText(currentUser.firstname);
        }

        if(selectedSub != null){
            labelCourseName.setText(selectedSub.name);

            for(Grade g: grades) {
                if(g.subject_id == selectedSub.id) { // ← compare to subject id, not user id
                    for(User student : users){
                        if(student.id == g.student_id){ // ← find the matching student
                            displays.add(new DisplayGrade(student, g));
                        }
                    }
                }
            }
        }
    }

    public void onLogOut(){
        MainApp.MAIN_STAGE.setScene(Scenes.LOGIN_VIEW);
        loginController = Scenes.loginfxml.getController();
        loginController.initialize();
    }

    public void onGoBack(){
        MainApp.MAIN_STAGE.setScene(Scenes.TEACHER_PREVIEW);
        teacherViewPreController = Scenes.teacherprefxml.getController();
        teacherViewPreController.refresh(currentUser);
    }

    public void onSelect(){
        selectedDisplayGrade = lvDisplay.getSelectionModel().getSelectedItem();
        selectedIndex = lvDisplay.getSelectionModel().getSelectedIndex();
        textfieldEditGrade.setText(String.format("%.2f", selectedDisplayGrade.grade.grade));
    }

    public void onSave(){
        selectedDisplayGrade.grade.grade = Double.parseDouble(textfieldEditGrade.getText());
        displays.set(selectedIndex, selectedDisplayGrade);
    }

    public void onSaveAll(){
        String URL = "jdbc:mysql://localhost:3306/csit228prefinalf2";
        String USER = "root";
        String PASS = "";

        String prQuery = "UPDATE grade SET " + "grade = ? " + "WHERE student_id = ? AND subject_id = ?";
        try(Connection conn = DriverManager.getConnection(URL,USER,PASS);
            PreparedStatement statement = conn.prepareStatement(prQuery)) {

            for(DisplayGrade d : displays){
                statement.setDouble(1, d.grade.grade);
                statement.setInt(2, d.student.id);
                statement.setInt(3, sc.id);

                int rowsAffected = 0;

                rowsAffected += statement.executeUpdate();

                if(rowsAffected >= 1) {
                    System.out.println("Successfully modified " + rowsAffected + " rows");
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void initialize(){

        displays = FXCollections.observableArrayList();

        lvDisplay.setItems(displays);

        String URL = "jdbc:mysql://localhost:3306/csit228prefinalf2";
        String USER = "root";
        String PASSWORD = "";
        try(Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement statement = connection.createStatement()){

            String query = "SELECT * FROM users";

            ResultSet resultSet = statement.executeQuery(query);

            while(resultSet.next()){
                int id = resultSet.getInt("id");
                int type = resultSet.getInt("type");
                String username = resultSet.getString("username");
                String password = resultSet.getString("password");
                String firstname = resultSet.getString("first_name");
                String lastname = resultSet.getString("last_name");

                System.out.println("INTILIAZED FROM LOGIN SCREEN | " +  id + " " + type + " " + username + " " + password + " "
                        + firstname + " " + lastname);
                users.add(new User(id, type, username, password, firstname, lastname));
            }

            query = "SELECT * FROM grade";

            resultSet = statement.executeQuery(query);

            while(resultSet.next()){
                int id = resultSet.getInt("id");
                int subjectId = resultSet.getInt("subject_id");
                int studentId = resultSet.getInt("student_id");
                double grade = resultSet.getDouble("grade");

                System.out.println("INTILIAZED FROM STUDENT SCREEN | " +  id + " " + subjectId + " " + studentId + " " + grade);
                grades.add(new Grade(id, subjectId, studentId, grade));
            }

        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
}