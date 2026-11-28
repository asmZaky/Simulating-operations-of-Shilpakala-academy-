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

import java.io.IOException;

public class ViewResultsController {
    @FXML
    private TableColumn<ResultRow, String> assessmentTV;
    @FXML
    private TextField instructorFeedbackTF;
    @FXML
    private ComboBox<String> slectAssessmentCB;
    @FXML
    private ComboBox<String> selectCourseCB;
    @FXML
    private TextField obtainedMarksTF;
    @FXML
    private TableColumn<ResultRow, String> marksTV;
    @FXML
    private TableColumn<ResultRow, String> feedbackTV;
    @FXML
    private TableView<ResultRow> tableView;

    @FXML
    public void initialize() {
        selectCourseCB.getItems().addAll("Classical Dance", "Vocal Music", "Fine Arts", "Drama & Theatre");
        slectAssessmentCB.getItems().addAll("Midterm", "Practical Exam", "Final Project");

        assessmentTV.setCellValueFactory(new PropertyValueFactory<>("assessment"));
        marksTV.setCellValueFactory(new PropertyValueFactory<>("marks"));
        feedbackTV.setCellValueFactory(new PropertyValueFactory<>("feedback"));

        tableView.getItems().add(new ResultRow("Midterm", "85 / 100", "Good rhythm and posture."));
        tableView.getItems().add(new ResultRow("Practical Exam", "90 / 100", "Excellent performance."));
        tableView.getItems().add(new ResultRow("Final Project", "88 / 100", "Very creative presentation."));
    }

    @FXML
    public void viewResultOA(ActionEvent actionEvent) {
        ResultRow selected = tableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            obtainedMarksTF.setText(selected.getMarks());
            instructorFeedbackTF.setText(selected.getFeedback());
            return;
        }

        String assessment = slectAssessmentCB.getValue();
        if (assessment == null) {
            showAlert("Please select an assessment or a row in the table.");
            return;
        }

        for (int i = 0; i < tableView.getItems().size(); i++) {
            ResultRow row = tableView.getItems().get(i);
            if (row.getAssessment().equals(assessment)) {
                obtainedMarksTF.setText(row.getMarks());
                instructorFeedbackTF.setText(row.getFeedback());
                return;
            }
        }
    }

    @FXML
    public void viewFeedbackOA(ActionEvent actionEvent) {
        ResultRow selected = tableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            instructorFeedbackTF.setText(selected.getFeedback());
            showAlert("Feedback: " + selected.getFeedback());
            return;
        }

        if (!instructorFeedbackTF.getText().trim().isEmpty()) {
            showAlert("Feedback: " + instructorFeedbackTF.getText().trim());
        } else {
            showAlert("Please click View Result or select a row first.");
        }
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
        alert.setTitle("Results & Feedback");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static class ResultRow {
        private String assessment;
        private String marks;
        private String feedback;

        public ResultRow(String assessment, String marks, String feedback) {
            this.assessment = assessment;
            this.marks = marks;
            this.feedback = feedback;
        }

        public String getAssessment() {
            return assessment;
        }

        public String getMarks() {
            return marks;
        }

        public String getFeedback() {
            return feedback;
        }
    }
}