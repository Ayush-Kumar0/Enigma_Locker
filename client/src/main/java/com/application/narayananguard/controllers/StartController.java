package com.application.narayananguard.controllers;

import com.application.config.LockscreenHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.layout.BorderPane;

import java.net.URL;
import java.util.ResourceBundle;

public class StartController implements Initializable
{
    @FXML
    protected BorderPane screen;

    public static void classLoader() {
        try {
            Class.forName("com.application.config.DatabaseHandler");
            Class.forName("com.application.config.LockscreenHandler");
        } catch(ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            StartController.classLoader();
            FXMLLoader loader;
            if(LockscreenHandler.isPasswordSet()) {
                loader=new FXMLLoader(getClass().getResource("/com/application/narayananguard/pages/lockscreen.fxml"));
            } else {
                loader=new FXMLLoader(getClass().getResource("/com/application/narayananguard/pages/main-layout.fxml"));
            }
            BorderPane newSection= loader.load();
            newSection.setMaxSize(Double.MAX_VALUE,Double.MAX_VALUE);
            newSection.setMinSize(720,480);
            screen.setCenter(newSection);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
