package com.application.narayananguard.controllers;

import com.application.config.LockscreenHandler;
import com.application.narayananguard.Main;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;


public class LockscreenController
{
    @FXML
    private PasswordField password;
    @FXML
    private Label label;

    @FXML
    protected void onPasswordSubmit(Event event) {
        if(event.getEventType()==KeyEvent.KEY_PRESSED)
            label.setText("");
        if((event.getEventType()== KeyEvent.KEY_PRESSED && ((KeyEvent)event).getCode()== KeyCode.ENTER) || (event.getEventType()== ActionEvent.ACTION)) {
            if(LockscreenHandler.verifyPassword(password.getText())) {
                System.out.println("Correct Password");
                switchToMainLayout(event);
            } else {
                label.setText("Incorrect Password");
                System.out.println("Wrong password");
            }
        }
    }

    private void switchToMainLayout(Event event) {
        try {
            // Switch to main-layout
            Stage stage=(Stage)((Node)event.getSource()).getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("/com/application/narayananguard/pages/main-layout.fxml"));
            Scene scene = new Scene(loader.load(), 720, 480);
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
