package com.example.final_project.Instructor;

import com.example.final_project.sceneSwitcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;

public class sharelearningmaterialsController {
    @FXML
    private TextArea materialDescriptionTF;
    @FXML
    private TableColumn<LearningMaterial, String> dateTV;
    @FXML
    private TableColumn<LearningMaterial, String> fileTV;
    @FXML
    private ComboBox<String> selectCourseCB;
    @FXML
    private TableView<LearningMaterial> tableView;
    @FXML
    private TextField pathTF;
    @FXML
    private TableColumn<LearningMaterial, String> titleTV;
    @FXML
    private TextField materialTitleTF;

    @FXML
    public void initialize() {
        selectCourseCB.getItems().addAll("Classical Dance", "Vocal Music", "Fine Arts", "Drama & Theatre");

        titleTV.setCellValueFactory(new PropertyValueFactory<>("title"));
        fileTV.setCellValueFactory(new PropertyValueFactory<>("file"));
        dateTV.setCellValueFactory(new PropertyValueFactory<>("date"));

        tableView.getItems().add(new LearningMaterial("Dance Basics Guide", "dance_basics.pdf", "2026-11-20"));
    }

    @FXML
    public void browseFileOA(ActionEvent actionEvent) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Learning Material");
        File file = fileChooser.showOpenDialog(null);
        if (file != null) {
            pathTF.setText(file.getName());
        }
    }

    @FXML
    public void uploadMaterialOA(ActionEvent actionEvent) {
        if (selectCourseCB.getValue() == null
                || materialTitleTF.getText().trim().isEmpty()
                || pathTF.getText().trim().isEmpty()) {
            showAlert("Please select a course, enter a title, and choose a file.");
            return;
        }

        String title = materialTitleTF.getText().trim();
        String file = pathTF.getText().trim();
        String date = LocalDate.now().toString();

        tableView.getItems().add(new LearningMaterial(title, file, date));
        materialTitleTF.clear();
        pathTF.clear();
        materialDescriptionTF.clear();
        showAlert("Material uploaded successfully.");
    }

    @FXML
    public void backOA(ActionEvent actionEvent) throws IOException {
        sceneSwitcher.switchTo("dashBoard");
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Learning Materials");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static class LearningMaterial {
        private String title;
        private String file;
        private String date;

        public LearningMaterial(String title, String file, String date) {
            this.title = title;
            this.file = file;
            this.date = date;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getFile() {
            return file;
        }

        public void setFile(String file) {
            this.file = file;
        }

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }
    }
}