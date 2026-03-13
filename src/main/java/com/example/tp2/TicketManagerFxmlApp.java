package com.example.tp2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TicketManagerFxmlApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/example/tp2/TicketManagerView.fxml"));
        Scene scene = new Scene(loader.load(), 1200, 650);
        scene.getStylesheets().add(
                getClass().getResource("/com/example/tp2/ticket-manager.css").toExternalForm());
        stage.setTitle("TP 02 - Version FXML");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}
