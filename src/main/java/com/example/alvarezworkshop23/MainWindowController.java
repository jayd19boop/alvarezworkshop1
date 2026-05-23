package com.example.alvarezworkshop23;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class MainWindowController {

    @FXML
    public void handleOpenScene2(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("second_window.fxml"));
        Stage stage = new Stage();
        stage.setTitle("Scene 2 - Database Data");
        stage.setScene(new Scene(root));
        stage.show();

        Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        currentStage.close();
    }
}