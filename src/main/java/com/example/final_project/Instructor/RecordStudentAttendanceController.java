package com.example.final_project.Instructor;

import com.example.final_project.sceneSwitcher;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;

public class RecordStudentAttendanceController {
    @FXML
    private TableColumn<AttendanceRecord, String> attendanceTV;
    @FXML
    private TableColumn<AttendanceRecord, String> nameTV;
    @FXML
    private DatePicker ttendanceDateDP;
    @FXML
    private TextField studentIDTF;
    @FXML
    private TableColumn<AttendanceRecord, String> studentIdTv;
    @FXML
    private ComboBox<String> selectCourseCB;
    @FXML
    private Label attendanceDateDP;
    @FXML
    private ComboBox<String> presentAbsentTF;
    @FXML
    private TableView<AttendanceRecord> tableView;

    @FXML
    public void initialize() {
        selectCourseCB.getItems().addAll("Classical Dance", "Vocal Music", "Fine Arts", "Drama & Theatre");
        presentAbsentTF.getItems().addAll("Present", "Absent");

        studentIdTv.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        nameTV.setCellValueFactory(new PropertyValueFactory<>("name"));
        attendanceTV.setCellValueFactory(new PropertyValueFactory<>("attendance"));

        tableView.getItems().add(new AttendanceRecord("S101", "Amina Rahman", "Pending"));
        tableView.getItems().add(new AttendanceRecord("S102", "Karim Hasan", "Pending"));
        tableView.getItems().add(new AttendanceRecord("S103", "Nadia Islam", "Pending"));
    }

    @FXML
    public void markAttendanceOA(ActionEvent actionEvent) {
        String id = studentIDTF.getText().trim();
        String status = presentAbsentTF.getValue();

        if (id.isEmpty() || status == null) {
            showAlert("Please enter Student ID and select Present or Absent.");
            return;
        }

        boolean found = false;
        for (int i = 0; i < tableView.getItems().size(); i++) {
            AttendanceRecord record = tableView.getItems().get(i);
            if (record.getStudentId().equalsIgnoreCase(id)) {
                record.setAttendance(status);
                found = true;
                break;
            }
        }

        if (!found) {
            tableView.getItems().add(new AttendanceRecord(id, "Student " + id, status));
        }

        tableView.refresh();
        studentIDTF.clear();
    }

    @FXML
    public void confirmAttendanceOA(ActionEvent actionEvent) {
        if (selectCourseCB.getValue() == null || ttendanceDateDP.getValue() == null) {
            showAlert("Please select a course and attendance date.");
            return;
        }
        showAlert("Attendance confirmed for " + selectCourseCB.getValue() + " on " + ttendanceDateDP.getValue() + ".");
    }

    @FXML
    public void backOA(ActionEvent actionEvent) throws IOException {
        sceneSwitcher.switchTo("dashBoard");
    }

    @FXML
    public void tableVied(Event event) {
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Student Attendance");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static class AttendanceRecord {
        private String studentId;
        private String name;
        private String attendance;

        public AttendanceRecord(String studentId, String name, String attendance) {
            this.studentId = studentId;
            this.name = name;
            this.attendance = attendance;
        }

        public String getStudentId() {
            return studentId;
        }

        public void setStudentId(String studentId) {
            this.studentId = studentId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getAttendance() {
            return attendance;
        }

        public void setAttendance(String attendance) {
            this.attendance = attendance;
        }
    }
}