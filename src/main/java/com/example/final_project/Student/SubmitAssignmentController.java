package com.example.final_project.Student;

import com.example.final_project.sceneSwitcher;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;

public class SubmitAssignmentController {
    @FXML
    private TextField submissionDeadlineTF;
    @FXML
    private TextField assignmentInstructionsTF;
    @FXML
    private TableColumn<AssignmentRow, String> dateTV;
    @FXML
    private ComboBox<String> selectAssignmentCB;
    @FXML
    private ComboBox<String> selectCourseCB;
    @FXML
    private TableColumn<AssignmentRow, String> assignmentTV;
    @FXML
    private TextField submissionRemarksTF;
    @FXML
    private TableColumn<AssignmentRow, String> statusTV;
    @FXML
    private TableView<AssignmentRow> tableView;

    @FXML
    public void initialize() {
        selectCourseCB.getItems().addAll("Classical Dance", "Vocal Music", "Fine Arts", "Drama & Theatre");
        selectAssignmentCB.getItems().addAll("Assignment 1", "Assignment 2", "Final Project");

        submissionDeadlineTF.setText("2026-12-10");
        assignmentInstructionsTF.setText("Upload your PDF or video practice file.");

        assignmentTV.setCellValueFactory(new PropertyValueFactory<>("assignment"));
        dateTV.setCellValueFactory(new PropertyValueFactory<>("date"));
        statusTV.setCellValueFactory(new PropertyValueFactory<>("status"));

        tableView.getItems().add(new AssignmentRow("Assignment 1", "2026-11-20", "Submitted"));
    }

    @FXML
    public void browseFileOA(ActionEvent actionEvent) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Assignment File");
        File file = fileChooser.showOpenDialog(null);
        if (file != null) {
            submissionRemarksTF.setText("File: " + file.getName());
        }
    }

    @FXML
    public void submitAssignmentOA(ActionEvent actionEvent) {
        if (selectCourseCB.getValue() == null || selectAssignmentCB.getValue() == null) {
            showAlert("Please select a course and an assignment.");
            return;
        }

        String assignmentName = selectCourseCB.getValue() + " - " + selectAssignmentCB.getValue();
        String today = LocalDate.now().toString();

        tableView.getItems().add(new AssignmentRow(assignmentName, today, "Submitted"));
        showAlert("Assignment submitted successfully.");
    }

    @FXML
    public void backOA(ActionEvent actionEvent) throws IOException {
        sceneSwitcher.switchTo("dashBoard");
    }

    @FXML
    public void tableView(Event event) {
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Submit Assignment");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static class AssignmentRow {
        private String assignment;
        private String date;
        private String status;

        public AssignmentRow(String assignment, String date, String status) {
            this.assignment = assignment;
            this.date = date;
            this.status = status;
        }

        public String getAssignment() {
            return assignment;
        }

        public String getDate() {
            return date;
        }

        public String getStatus() {
            return status;
        }
    }
}