package com.application.narayananguard.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class LayoutController
{
    @FXML
    protected Button cipher,decipher,recent,settings;
    @FXML
    protected BorderPane main;
    @FXML
    protected void handleNavigation(ActionEvent event) throws IOException
    {
        double sectionH=455.0,sectionW=620.0;

        if(event.getSource()==cipher) {
            System.out.println("Cipher");
            FXMLLoader loader=new FXMLLoader(getClass().getResource("/com/application/narayananguard/pages/cipher/ciphers.fxml"));
            BorderPane newSection= loader.load();
            newSection.setMaxSize(Double.MAX_VALUE,Double.MAX_VALUE);
            newSection.setMinSize(sectionW,sectionH);
            main.setCenter(newSection);

        } else if(event.getSource()==decipher) {
            System.out.println("Decipher");
            FXMLLoader loader=new FXMLLoader(getClass().getResource("/com/application/narayananguard/pages/decipher/deciphers.fxml"));
            BorderPane newSection= loader.load();
            newSection.setMaxSize(Double.MAX_VALUE,Double.MAX_VALUE);
            newSection.setMinSize(sectionW,sectionH);
            main.setCenter(newSection);

        } else if(event.getSource()==recent) {
            System.out.println("Recent");
            FXMLLoader loader=new FXMLLoader(getClass().getResource("/com/application/narayananguard/pages/recent/recent.fxml"));
            BorderPane newSection= loader.load();
            newSection.setMaxSize(Double.MAX_VALUE,Double.MAX_VALUE);
            newSection.setMinSize(sectionW,sectionH);
            main.setCenter(newSection);

        } else if(event.getSource()==settings) {
            System.out.println("Settings");
            FXMLLoader loader=new FXMLLoader(getClass().getResource("/com/application/narayananguard/pages/settings/settings.fxml"));
            BorderPane newSection= loader.load();
            newSection.setMaxSize(Double.MAX_VALUE,Double.MAX_VALUE);
            newSection.setMinSize(sectionW,sectionH);
            main.setCenter(newSection);

        } else {
            System.out.println("Unknown page");
        }
    }
}