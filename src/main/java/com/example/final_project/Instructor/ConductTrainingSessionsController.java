package com.example.final_project.Instructor;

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

public class ConductTrainingSessionsController {
    @FXML
    private TextField sessionStatusTF;
    @FXML
    private TextField textFieldCN;
    @FXML
    private TableColumn<SessionStudent, String> nameTV;
    @FXML
    private ComboBox<String> assignedClassCB;
    @FXML
    private TextField classTimeTF;
    @FXML
    private TableColumn<SessionStudent, String> studentIDTV;
    @FXML
    private TextField roomNumberTF;
    @FXML
    private TableColumn<SessionStudent, String> statusTV;
    @FXML
    private TableView<SessionStudent> tableView;

    @FXML
    public void initialize() {
        assignedClassCB.getItems().addAll("Batch A - Classical Dance", "Batch B - Vocal Music", "Batch C - Fine Arts");
        studentIDTV.setCellValueFactory(new PropertyValueFactory<>("studentID"));
        nameTV.setCellValueFactory(new PropertyValueFactory<>("name"));
        statusTV.setCellValueFactory(new PropertyValueFactory<>("status"));

        tableView.getItems().add(new SessionStudent("S101", "Amina Rahman", "Waiting"));
        tableView.getItems().add(new SessionStudent("S102", "Karim Hasan", "Waiting"));
        tableView.getItems().add(new SessionStudent("S103", "Nadia Islam", "Waiting"));

        sessionStatusTF.setText("Not Started");
    }

    @FXML
    public void startSessionOA(ActionEvent actionEvent) {
        if (assignedClassCB.getValue() == null) {
            showAlert("Please select an assigned class first.");
            return;
        }
        textFieldCN.setText(assignedClassCB.getValue());
        if (classTimeTF.getText().isEmpty()) {
            classTimeTF.setText("10:00 AM - 11:30 AM");
        }
        if (roomNumberTF.getText().isEmpty()) {
            roomNumberTF.setText("Room 201");
        }
        sessionStatusTF.setText("In Progress");

        for (int i = 0; i < tableView.getItems().size(); i++) {
            tableView.getItems().get(i).setStatus("In Session");
        }
        tableView.refresh();
    }

    @FXML
    public void CompleteSessionOA(ActionEvent actionEvent) {
        sessionStatusTF.setText("Completed");
        for (int i = 0; i < tableView.getItems().size(); i++) {
            tableView.getItems().get(i).setStatus("Completed");
        }
        tableView.refresh();
        showAlert("Training session marked as completed.");
    }

    @FXML
    public void backOA(Event event) throws IOException {
        sceneSwitcher.switchTo("dashBoard");
    }

    @FXML
    public void tableView(Event event) {
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Training Session");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static class SessionStudent {
        private String studentID;
        private String name;
        private String status;

        public SessionStudent(String studentID, String name, String status) {
            this.studentID = studentID;
            this.name = name;
            this.status = status;
        }

        public String getStudentID() {
            return studentID;
        }

        public void setStudentID(String studentID) {
            this.studentID = studentID;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }
}