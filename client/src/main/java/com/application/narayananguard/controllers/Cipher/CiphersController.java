package com.application.narayananguard.controllers.Cipher;

import com.application.cryptography.files.AESFile;
import com.application.models.CiphersDB;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.h2.security.AES;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Date;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.UUID;

public class CiphersController implements Initializable
{
    @FXML
    private ImageView encryptFileButton, encryptFolderButton, addEntryButton, searchDocumentButton, importDataButton;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Tooltip.install(encryptFileButton, new Tooltip("Encrypt File"));
        Tooltip.install(encryptFolderButton, new Tooltip("Encrypt Folder"));
        Tooltip.install(addEntryButton, new Tooltip("Add Encrypted item to list"));
        Tooltip.install(searchDocumentButton, new Tooltip("Search from list"));
        Tooltip.install(importDataButton, new Tooltip("Import published Data"));
    }

    @FXML
    protected Stage stage;
    @FXML
    protected void openFileSelector(MouseEvent event) {
        try {
            FileChooser fileChooser=new FileChooser();
            fileChooser.setTitle("Encrypt File");
            FileChooser.ExtensionFilter extFilter=new FileChooser.ExtensionFilter("Text Files","*.txt");
            fileChooser.getExtensionFilters().add(extFilter);
            File selectedFile = fileChooser.showOpenDialog(stage);
            if(validFileFolder(selectedFile)) {
                System.out.println("Selected file: " + selectedFile.getName());
                showEncryptionDialogBox(selectedFile);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    protected void openFolderSelector(MouseEvent event) {
        try {
            DirectoryChooser directoryChooser=new DirectoryChooser();
            directoryChooser.setTitle("Encrypt Folder");
            File selectedDirectory = directoryChooser.showDialog(stage);
            if(validFileFolder(selectedDirectory)) {
                System.out.println("Selected dir: " + selectedDirectory.getName());
                showEncryptionDialogBox(selectedDirectory);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    private boolean validFileFolder(File selected) throws IOException {
        if(selected!=null && selected.exists()) {
            if(selected.isFile()) {
                System.out.println(selected.getName()+" "+selected.canRead());
                return selected.canRead();
            } else if(selected.isDirectory() && selected.canRead()) {
                boolean allReadable=true;
                File[] files = selected.listFiles();
                if (files != null) {
                    // Check for all files
                    for (File file : files) {
                        if (file.isFile()) {
                            if (file.canRead()) {

                            } else {
                                System.out.println(file.getName() + " is not readable at " + file.getAbsolutePath());
                                allReadable=false;
                            }
                        } else if(file.isDirectory() && file.canRead()) {
                            allReadable=validFileFolder(file);
                        }
                        if(!allReadable)
                            break;
                    }
                }
                return allReadable;
            }
        }
        return false;
    }

    private void showEncryptionDialogBox(File selected) throws IOException {
        FXMLLoader loader=new FXMLLoader(getClass().getResource("/com/application/narayananguard/pages/cipher/encryptionDialog.fxml"));
        DialogPane dialogPane=loader.load();
        EncryptionDialogController encryptionDialogController=loader.getController();
        encryptionDialogController.setFileFolder(selected);
        Dialog<ButtonType> dialog=new Dialog<>();
        dialog.setDialogPane(dialogPane);
        dialog.setTitle((selected.isFile() ? "File" : "Folder") + " Encryption");
        EncryptionDialogController encryptionDialogController1=loader.getController();

        // Show the dialog box and wait
        Optional<ButtonType> clickedButton=dialog.showAndWait();

        // Once OK button is pressed then handle requests
        if(clickedButton.isPresent() && clickedButton.get()==ButtonType.OK) {
            System.out.println("OK pressed");
            String encType=encryptionDialogController1.getEncryptionChoice();
            if(selected.isFile()) {
                String type="FILE";

                // Encryption using AES
                if (encType.equals("AES"))
                {
                    // Generate random(globally unique) UUID
                    String fileId= UUID.randomUUID().toString();
                    // Encrypt file
                    AESFile aes=new AESFile(selected.getAbsolutePath());
                    if(useAESonFile(aes, fileId)) {
                        CiphersDB obj = new CiphersDB(fileId, type, aes.getOutputFileName(), aes.getOutputFilePath(), aes.getExtension(), "AES");
                        // Save file in db
                        obj.save();
                    } else {
                        // TODO: Error dialog - encryption failed
                    }
                } else if (encType.equals("DES"))
                {
                    System.out.println("Not implemented yet");
                }
            } else if(selected.isDirectory()) {
                System.out.println("Directory chosen");
            } else {
                System.out.println("Not valid format");
            }
        }
    }


    private boolean useAESonFile(AESFile aes,String fileId) {
        try {
            SecretKey secretKey=aes.encrypt(false,fileId);
            // TODO: save encryption key on cloud
            return secretKey!=null;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
















    @FXML
    protected TextField searchBar;
    @FXML
    protected void searchDocument(Event event) {
        if((event.getEventType()==KeyEvent.KEY_PRESSED && ((KeyEvent)event).getCode()== KeyCode.ENTER) || event.getEventType()==MouseEvent.MOUSE_CLICKED) {
            String searchText=searchBar.getText();
            System.out.println("Search, "+searchText);
        }
    }
    @FXML
    protected TextField importUrlBar, importEncryptionKeyBar;
    @FXML
    protected void importData(Event event) {
        if((event.getEventType()==KeyEvent.KEY_PRESSED && ((KeyEvent)event).getCode()== KeyCode.ENTER) || event.getEventType()==MouseEvent.MOUSE_CLICKED) {
            String importUrl=importUrlBar.getText();
            System.out.println("Import, "+importUrl);
        }
    }
}
