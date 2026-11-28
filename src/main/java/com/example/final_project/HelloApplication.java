package com.example.final_project;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    private  static Stage stage;

    @Override
    public void start(Stage stage1) throws IOException {
        sceneSwitcher.stage = stage1;
        stage = stage1;

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("dashBoard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Shilpocola Academy");
        stage.setScene(scene);
        stage.show();
    }
    public static Stage getPrimaryStage() {return stage;}
    public static void main(String[] args) {launch(args);}
}
