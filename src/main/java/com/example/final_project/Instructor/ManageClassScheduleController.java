package com.example.final_project.Instructor;

import com.example.final_project.sceneSwitcher;
import javafx.event.ActionEvent;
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

public class ManageClassScheduleController {
    @FXML
    private DatePicker classDateCB;
    @FXML
    private TextField selectRoomTF;
    @FXML
    private TableColumn<ScheduleItem, String> dateTV;
    @FXML
    private TableColumn<ScheduleItem, String> timeTV;
    @FXML
    private ComboBox<String> selectCourse;
    @FXML
    private TableColumn<ScheduleItem, String> roomTV;
    @FXML
    private TableColumn<ScheduleItem, String> courseTV;
    @FXML
    private TextField endTimeTF;
    @FXML
    private TableView<ScheduleItem> tableView;
    @FXML
    private Label ClassDateDP;
    @FXML
    private TextField startTimeTF;

    @FXML
    public void initialize() {
        selectCourse.getItems().addAll("Classical Dance", "Vocal Music", "Fine Arts", "Drama & Theatre");

        courseTV.setCellValueFactory(new PropertyValueFactory<>("course"));
        dateTV.setCellValueFactory(new PropertyValueFactory<>("date"));
        timeTV.setCellValueFactory(new PropertyValueFactory<>("time"));
        roomTV.setCellValueFactory(new PropertyValueFactory<>("room"));

        tableView.getItems().add(new ScheduleItem("Classical Dance", "2026-12-01", "10:00 AM - 11:30 AM", "Room 101"));
        tableView.getItems().add(new ScheduleItem("Vocal Music", "2026-12-02", "02:00 PM - 03:30 PM", "Room 105"));
    }

    @FXML
    public void saveScheduleOA(ActionEvent actionEvent) {
        if (selectCourse.getValue() == null || classDateCB.getValue() == null
                || startTimeTF.getText().trim().isEmpty()
                || endTimeTF.getText().trim().isEmpty()
                || selectRoomTF.getText().trim().isEmpty()) {
            showAlert("Please fill in course, date, start time, end time, and room.");
            return;
        }

        String course = selectCourse.getValue();
        String date = classDateCB.getValue().toString();
        String time = startTimeTF.getText().trim() + " - " + endTimeTF.getText().trim();
        String room = selectRoomTF.getText().trim();

        tableView.getItems().add(new ScheduleItem(course, date, time, room));
        startTimeTF.clear();
        endTimeTF.clear();
        selectRoomTF.clear();
        showAlert("Class schedule saved.");
    }

    @FXML
    public void updateScheduleOA(ActionEvent actionEvent) {
        ScheduleItem selected = tableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Please select a row in the table to update.");
            return;
        }

        if (selectCourse.getValue() != null) {
            selected.setCourse(selectCourse.getValue());
        }
        if (classDateCB.getValue() != null) {
            selected.setDate(classDateCB.getValue().toString());
        }
        if (!startTimeTF.getText().trim().isEmpty() && !endTimeTF.getText().trim().isEmpty()) {
            selected.setTime(startTimeTF.getText().trim() + " - " + endTimeTF.getText().trim());
        }
        if (!selectRoomTF.getText().trim().isEmpty()) {
            selected.setRoom(selectRoomTF.getText().trim());
        }

        tableView.refresh();
        showAlert("Class schedule updated.");
    }

    @FXML
    public void backOA(ActionEvent actionEvent) throws IOException {
        sceneSwitcher.switchTo("dashBoard");
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Class Schedule");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static class ScheduleItem {
        private String course;
        private String date;
        private String time;
        private String room;

        public ScheduleItem(String course, String date, String time, String room) {
            this.course = course;
            this.date = date;
            this.time = time;
            this.room = room;
        }

        public String getCourse() {
            return course;
        }

        public void setCourse(String course) {
            this.course = course;
        }

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public String getTime() {
            return time;
        }

        public void setTime(String time) {
            this.time = time;
        }

        public String getRoom() {
            return room;
        }

        public void setRoom(String room) {
            this.room = room;
        }
    }
}