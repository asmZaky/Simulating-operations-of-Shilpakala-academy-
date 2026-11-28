package com.example.final_project.Student;

import com.example.final_project.sceneSwitcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.util.ArrayList;

public class accessLearningMaterialsContoller {
    @FXML
    private TableColumn<MaterialItem, String> dateTV;
    @FXML
    private TableColumn<MaterialItem, String> typeTV;
    @FXML
    private TextField searchMaterialTF;
    @FXML
    private ComboBox<String> selectCourseCB;
    @FXML
    private TableView<MaterialItem> tableview;
    @FXML
    private DatePicker dateTp;
    @FXML
    private TableColumn<MaterialItem, String> titleTv;

    private ArrayList<MaterialItem> allMaterials = new ArrayList<>();

    @FXML
    public void initialize() {
        selectCourseCB.getItems().addAll("All Courses", "Classical Dance", "Vocal Music", "Fine Arts", "Drama & Theatre");

        titleTv.setCellValueFactory(new PropertyValueFactory<>("title"));
        typeTV.setCellValueFactory(new PropertyValueFactory<>("type"));
        dateTV.setCellValueFactory(new PropertyValueFactory<>("date"));

        allMaterials.add(new MaterialItem("Dance Rhythm Basics", "PDF", "2026-11-10", "Classical Dance"));
        allMaterials.add(new MaterialItem("Vocal Warmup Notes", "PDF", "2026-11-15", "Vocal Music"));
        allMaterials.add(new MaterialItem("Sketching Techniques", "Video", "2026-11-18", "Fine Arts"));
        allMaterials.add(new MaterialItem("Stage Acting Guide", "Slides", "2026-11-22", "Drama & Theatre"));

        tableview.getItems().addAll(allMaterials);
    }

    @FXML
    public void searchOA(ActionEvent actionEvent) {
        String selectedCourse = selectCourseCB.getValue();
        String keyword = searchMaterialTF.getText().trim().toLowerCase();

        tableview.getItems().clear();
        for (int i = 0; i < allMaterials.size(); i++) {
            MaterialItem item = allMaterials.get(i);
            boolean courseMatches = selectedCourse == null || selectedCourse.equals("All Courses")
                    || item.getCourse().equals(selectedCourse);
            boolean keywordMatches = keyword.isEmpty()
                    || item.getTitle().toLowerCase().contains(keyword)
                    || item.getType().toLowerCase().contains(keyword);
            boolean dateMatches = dateTp.getValue() == null
                    || item.getDate().equals(dateTp.getValue().toString());

            if (courseMatches && keywordMatches && dateMatches) {
                tableview.getItems().add(item);
            }
        }
    }

    @FXML
    public void viewMaterialOA(ActionEvent actionEvent) {
        MaterialItem selected = tableview.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Please select a material from the table first.");
            return;
        }
        showAlert("Title: " + selected.getTitle()
                + "\nCourse: " + selected.getCourse()
                + "\nType: " + selected.getType()
                + "\nDate: " + selected.getDate());
    }

    @FXML
    public void downloadMaterialOA(ActionEvent actionEvent) {
        MaterialItem selected = tableview.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Please select a material from the table to download.");
            return;
        }
        showAlert("Downloaded: " + selected.getTitle() + " (" + selected.getType() + ")");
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

    public static class MaterialItem {
        private String title;
        private String type;
        private String date;
        private String course;

        public MaterialItem(String title, String type, String date, String course) {
            this.title = title;
            this.type = type;
            this.date = date;
            this.course = course;
        }

        public String getTitle() {
            return title;
        }

        public String getType() {
            return type;
        }

        public String getDate() {
            return date;
        }

        public String getCourse() {
            return course;
        }
    }
}