module com.example.final_project {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.final_project to javafx.fxml, javafx.base;
    opens com.example.final_project.Instructor to javafx.fxml, javafx.base;
    opens com.example.final_project.Student to javafx.fxml, javafx.base;

    exports com.example.final_project;
    exports com.example.final_project.Instructor;
    exports com.example.final_project.Student;
}