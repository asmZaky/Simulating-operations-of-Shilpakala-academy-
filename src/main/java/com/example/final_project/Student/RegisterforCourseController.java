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

public class RegisterforCourseController {
    @FXML
    private TextField studentNameTF;
    @FXML
    private TextField availableSeatsTF;
    @FXML
    private TextField courseScheduleTF;
    @FXML
    private TableColumn<CourseInfo, String> seatsTV;
    @FXML
    private TableColumn<CourseInfo, String> feeTV;
    @FXML
    private TableColumn<CourseInfo, String> scheduleTV;
    @FXML
    private TableColumn<CourseInfo, String> courseTV;
    @FXML
    private TextField studentIDTF;
    @FXML
    private ComboBox<String> selectCourseCB;
    @FXML
    private TextField courseFeeTF;
    @FXML
    private TextField instructorNameTF;
    @FXML
    private TableView<CourseInfo> tableView;

    @FXML
    public void initialize() {
        selectCourseCB.getItems().addAll("Classical Dance", "Vocal Music", "Fine Arts", "Drama & Theatre");

        courseTV.setCellValueFactory(new PropertyValueFactory<>("course"));
        scheduleTV.setCellValueFactory(new PropertyValueFactory<>("schedule"));
        seatsTV.setCellValueFactory(new PropertyValueFactory<>("seats"));
        feeTV.setCellValueFactory(new PropertyValueFactory<>("fee"));

        tableView.getItems().add(new CourseInfo("Classical Dance", "Sun & Tue 10:00 AM", "12", "3000 BDT"));
        tableView.getItems().add(new CourseInfo("Vocal Music", "Mon & Wed 02:00 PM", "8", "2500 BDT"));
        tableView.getItems().add(new CourseInfo("Fine Arts", "Tue & Thu 04:00 PM", "15", "2800 BDT"));
        tableView.getItems().add(new CourseInfo("Drama & Theatre", "Fri & Sat 11:00 AM", "10", "3200 BDT"));
    }

    @FXML
    public void registerOA(ActionEvent actionEvent) {
        String course = selectCourseCB.getValue();
        if (course == null) {
            CourseInfo selected = tableView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                course = selected.getCourse();
                selectCourseCB.setValue(course);
            }
        }

        if (course == null) {
            showAlert("Please select a course first.");
            return;
        }

        if (course.equals("Classical Dance")) {
            instructorNameTF.setText("Ms. Farhana");
            courseScheduleTF.setText("Sun & Tue 10:00 AM");
            courseFeeTF.setText("3000 BDT");
            availableSeatsTF.setText("12");
        } else if (course.equals("Vocal Music")) {
            instructorNameTF.setText("Mr. Rafiq");
            courseScheduleTF.setText("Mon & Wed 02:00 PM");
            courseFeeTF.setText("2500 BDT");
            availableSeatsTF.setText("8");
        } else if (course.equals("Fine Arts")) {
            instructorNameTF.setText("Ms. Nusrat");
            courseScheduleTF.setText("Tue & Thu 04:00 PM");
            courseFeeTF.setText("2800 BDT");
            availableSeatsTF.setText("15");
        } else {
            instructorNameTF.setText("Mr. Tariq");
            courseScheduleTF.setText("Fri & Sat 11:00 AM");
            courseFeeTF.setText("3200 BDT");
            availableSeatsTF.setText("10");
        }
    }

    @FXML
    public void confirmRegistrationOA(ActionEvent actionEvent) {
        if (studentIDTF.getText().trim().isEmpty()
                || studentNameTF.getText().trim().isEmpty()
                || selectCourseCB.getValue() == null) {
            showAlert("Please enter Student ID, Student Name, and select a Course.");
            return;
        }

        showAlert("Registration confirmed for " + studentNameTF.getText().trim()
                + " (" + studentIDTF.getText().trim() + ") in " + selectCourseCB.getValue() + ".");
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
        alert.setTitle("Course Registration");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static class CourseInfo {
        private String course;
        private String schedule;
        private String seats;
        private String fee;

        public CourseInfo(String course, String schedule, String seats, String fee) {
            this.course = course;
            this.schedule = schedule;
            this.seats = seats;
            this.fee = fee;
        }

        public String getCourse() {
            return course;
        }

        public String getSchedule() {
            return schedule;
        }

        public String getSeats() {
            return seats;
        }

        public String getFee() {
            return fee;
        }
    }
}