package com.application.narayananguard.controllers.Cipher;

import javafx.beans.Observable;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.concurrent.Callable;
import java.util.stream.Stream;

public class EncryptionDialogController implements Initializable
{
    @FXML
    protected Label label1,label2;
    public void setFileFolder(File file) {
        if(file.isFile())
            label1.setText("File path: ");
        else if(file.isDirectory())
            label1.setText("Folder path: ");
        label2.setText(file.getAbsolutePath());
    }

    @FXML
    protected CheckBox passwordCheckbox,fingerprintCheckbox;
    @FXML
    protected ChoiceBox<String> choiceBox;
    @FXML
    protected PasswordField passwordField;
    @FXML
    protected Button fingerprintAdder;

    @Override
    public void initialize(URL location, ResourceBundle resources)
    {
        final String[] encryptionChoices={"AES","DES"};
        choiceBox.getItems().setAll(encryptionChoices);
        choiceBox.setValue(encryptionChoices[0]);
        choiceBox.setOnAction(this::encryptionChoiceHandler);
        passwordCheckbox.setSelected(false);
        fingerprintCheckbox.setSelected(false);
        passwordField.setDisable(true);
        fingerprintAdder.setDisable(true);
    }

    @FXML
    protected void passwordCheckboxHandler(ActionEvent event) {
        passwordField.setDisable(!passwordCheckbox.isSelected());
    }
    @FXML
    protected void fingerprintCheckboxHandler(ActionEvent event) {
        fingerprintAdder.setDisable(!fingerprintCheckbox.isSelected());
    }
    protected void encryptionChoiceHandler(ActionEvent event) {

    }




    public String getEncryptionChoice() {
        return choiceBox.getValue();
    }

}
