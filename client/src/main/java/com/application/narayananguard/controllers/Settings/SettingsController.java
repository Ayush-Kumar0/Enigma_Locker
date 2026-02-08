package com.application.narayananguard.controllers.Settings;

import com.application.config.DatabaseHandler;
import com.application.config.LockscreenHandler;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.text.Text;
import org.mindrot.jbcrypt.BCrypt;

import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class SettingsController implements Initializable
{
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        init();
        reloadMasterKey();
        masterKey.setText(masterKeyValue);
    }
    private void init() {
        if(!LockscreenHandler.isPasswordSet()) {
            oldPasswordText.setVisible(false);
            oldPassword.setVisible(false);
            oldPassLabel.setVisible(false);
        } else {
            oldPasswordText.setVisible(true);
            oldPassword.setVisible(true);
            oldPassLabel.setVisible(true);
        }
    }
    private String masterKeyValue;
    private void reloadMasterKey() {
        String query="SELECT * FROM credentials WHERE c_key='masterKey'";
        ResultSet resultSet=DatabaseHandler.executeQuery(query);
        try {
            if(resultSet==null) {
                masterKeyValue=null;
                return;
            }
            if(resultSet.next()) {
                String val = resultSet.getString("c_value");
                resultSet.close();
                if(val.isBlank()) {
                    masterKeyValue=null;
                }
                else {
                    masterKeyValue=val;
                }
            } else {
                resultSet.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return;
        }
    }

    @FXML
    private TextField masterKey;
    @FXML
    private PasswordField oldPassword, newPassword;
    @FXML
    private Label oldPassLabel, newPassLabel, masterKeyLabel, notification1, notification2;
    @FXML
    private Text oldPasswordText;

    @FXML
    private void setPassword(MouseEvent event) {
        clearLabels(null);
        if(!LockscreenHandler.isPasswordSet()) {
            try
            {
                String newPass = newPassword.getText();
                if (newPass == null || newPass.isBlank())
                {
                    newPassLabel.setText("Wrong Format");
                    return;
                }
                String newPassHash = BCrypt.hashpw(newPass, BCrypt.gensalt());
                DatabaseHandler.execute("MERGE INTO credentials (c_key, c_value) " +
                        "KEY (c_key) " +
                        "VALUES ('password', '" + newPassHash + "');");
                LockscreenHandler.reloadAppPassword();
                init();
                notification1.setText("Password lock added");
            } catch (Exception e) {
                e.printStackTrace();
                notification1.setText("Can't add password lock");
            }
        } else {
            try
            {
                String oldPass = oldPassword.getText();
                if (oldPass == null || oldPass.isBlank())
                {
                    oldPassLabel.setText("Wrong Format");
                    return;
                } else if (!LockscreenHandler.verifyPassword(oldPass))
                {
                    oldPassLabel.setText("Incorrect Password");
                    return;
                }
                String newPass = newPassword.getText();
                if (newPass == null || newPass.isBlank())
                {
                    newPassLabel.setText("Wrong Format");
                    return;
                }
                String newPassHash = BCrypt.hashpw(newPass, BCrypt.gensalt());
                DatabaseHandler.execute("MERGE INTO credentials (c_key, c_value) " +
                        "KEY (c_key) " +
                        "VALUES ('password', '" + newPassHash + "');");
                LockscreenHandler.reloadAppPassword();
                init();
                notification1.setText("Password updated");
            } catch (Exception e) {
                e.printStackTrace();
                notification1.setText("Can't change password");
            }
        }
        oldPassword.setText("");
        newPassword.setText("");
    }
    @FXML
    private void clearPassword(MouseEvent event) {
        clearLabels(null);
        if(LockscreenHandler.isPasswordSet())
        {
            try {
                String oldPass = oldPassword.getText();
                if (oldPass == null || oldPass.isBlank())
                {
                    oldPassLabel.setText("Wrong Format");
                    return;
                } else if (!LockscreenHandler.verifyPassword(oldPass))
                {
                    oldPassLabel.setText("Incorrect Password");
                    return;
                }
                DatabaseHandler.execute("DELETE FROM credentials WHERE c_key='password';");
                LockscreenHandler.reloadAppPassword();
                init();
                notification1.setText("Password removed");
            } catch (Exception e) {
                e.printStackTrace();
                notification1.setText("Can't remove password lock");
            }
        } else {
            notification1.setText("No Password set");
        }
        oldPassword.setText("");
        newPassword.setText("");
    }

    @FXML
    private void setMasterKey(MouseEvent event) {
        clearLabels(null);
        if(!LockscreenHandler.isPasswordSet()) {
            try {
                String mastkey=masterKey.getText();
                if(mastkey==null || mastkey.isBlank()) {
                    masterKeyLabel.setText("Wrong Format");
                    return;
                }
                DatabaseHandler.execute("MERGE INTO credentials (c_key, c_value) " +
                        "KEY (c_key) " +
                        "VALUES ('masterKey', '" + mastkey + "');");
                notification2.setText("Master Key added");
            } catch (Exception e) {
                e.printStackTrace();
                notification2.setText("Can't add Master Key");
            }
        } else {
            try {
                String oldPass = oldPassword.getText();
                if (oldPass == null || oldPass.isBlank())
                {
                    oldPassLabel.setText("Wrong Format");
                    return;
                } else if (!LockscreenHandler.verifyPassword(oldPass))
                {
                    oldPassLabel.setText("Incorrect Password");
                    return;
                }
                String mastkey=masterKey.getText();
                if(mastkey==null || mastkey.isBlank()) {
                    masterKeyLabel.setText("Wrong Format");
                    return;
                }
                DatabaseHandler.execute("MERGE INTO credentials (c_key, c_value) " +
                        "KEY (c_key) " +
                        "VALUES ('masterKey', '" + mastkey + "');");
                notification2.setText("Master Key changed");
            } catch (Exception e) {
                e.printStackTrace();
                notification2.setText("Can't change Master Key");
            }
        }
        oldPassword.setText("");
        reloadMasterKey();
    }
    @FXML
    private void clearMasterKey(MouseEvent event) {
        clearLabels(null);
        if(LockscreenHandler.isPasswordSet()) {
            try {
                String oldPass = oldPassword.getText();
                if (oldPass == null || oldPass.isBlank())
                {
                    oldPassLabel.setText("Wrong Format");
                    return;
                } else if (!LockscreenHandler.verifyPassword(oldPass))
                {
                    oldPassLabel.setText("Incorrect Password");
                    return;
                }
                if(masterKeyValue==null || masterKeyValue.isBlank()) {
                    notification2.setText("No Master Key set");
                    return;
                }
                DatabaseHandler.execute("DELETE FROM credentials WHERE c_key='masterKey';");
                init();
                notification2.setText("Master Key removed");
                masterKey.setText("");
            } catch (Exception e) {
                e.printStackTrace();
                notification2.setText("Can't remove Master Key");
            }
        } else {
            try {
                if(masterKeyValue==null || masterKeyValue.isBlank()) {
                    notification2.setText("No Master Key set");
                    return;
                }
                DatabaseHandler.execute("DELETE FROM credentials WHERE c_key='masterKey';");
                init();
                notification2.setText("Master Key removed");
                masterKey.setText("");
            } catch (Exception e) {
                e.printStackTrace();
                notification2.setText("Can't remove Master Key");
            }
        }
        oldPassword.setText("");
        reloadMasterKey();
    }

    @FXML
    private void clearLabels(KeyEvent event) {
        oldPassLabel.setText("");
        newPassLabel.setText("");
        masterKeyLabel.setText("");
        notification1.setText("");
        notification2.setText("");
    }
}
