package com.example.final_project;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;

import java.io.IOException;

public class dashBoardController {

    @FXML
    private Pane instructorPane;

    @FXML
    private Pane studentPane;

    @FXML
    public void initialize() {
    }

    @FXML
    public void showHomeOA(ActionEvent actionEvent) {
        instructorPane.setVisible(true);
        studentPane.setVisible(true);
    }

    @FXML
    public void showInstructorOA(ActionEvent actionEvent) {
        instructorPane.setVisible(true);
        studentPane.setVisible(false);
    }

    @FXML
    public void showStudentOA(ActionEvent actionEvent) {
        instructorPane.setVisible(false);
        studentPane.setVisible(true);
    }

    @FXML
    public void logoutOA(ActionEvent actionEvent) {
        Platform.exit();
    }

    @FXML
    public void manageClassScheduleOA(ActionEvent actionEvent) throws IOException {
        sceneSwitcher.switchTo("Instructor/Manage Class Schedule_view");
    }

    @FXML
    public void conductTrainingSessionsOA(ActionEvent actionEvent) throws IOException {
        sceneSwitcher.switchTo("Instructor/Conduct Training Sessions_view");
    }

    @FXML
    public void recordStudentAttendanceOA(ActionEvent actionEvent) throws IOException {
        sceneSwitcher.switchTo("Instructor/Record and manage student attendance class_View");
    }

    @FXML
    public void uploadLearningMaterialsOA(ActionEvent actionEvent) throws IOException {
        sceneSwitcher.switchTo("Instructor/share learning materials_View");
    }

    @FXML
    public void accessLearningMaterialsOA(ActionEvent actionEvent) throws IOException {
        sceneSwitcher.switchTo("Student/Access Learning Materials");
    }

    @FXML
    public void registerForCourseOA(ActionEvent actionEvent) throws IOException {
        sceneSwitcher.switchTo("Student/Register for Course_view");
    }

    @FXML
    public void submitAssignmentOA(ActionEvent actionEvent) throws IOException {
        sceneSwitcher.switchTo("Student/Submit Assignment_View");
    }

    @FXML
    public void viewResultsOA(ActionEvent actionEvent) throws IOException {
        sceneSwitcher.switchTo("Student/View Results_View");
    }
}