package com.application.narayananguard.controllers.Cipher;

import com.application.models.CiphersTable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.Date;
import java.util.ResourceBundle;

public class CipherTableController implements Initializable
{
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle)
    {
        connectModel();
        ObservableList<CiphersTable> list=FXCollections.observableArrayList();
        list.add(new CiphersTable());
        list.add(new CiphersTable());
        cipherTable.setItems(list);
    }

    private void connectModel()
    {
        type.setCellValueFactory(new PropertyValueFactory<>("type"));
        name.setCellValueFactory(new PropertyValueFactory<>("name"));
        location.setCellValueFactory(new PropertyValueFactory<>("location"));
        encryptionType.setCellValueFactory(new PropertyValueFactory<>("encryptionType"));
        password.setCellValueFactory(new PropertyValueFactory<>("password"));
        fingerprint.setCellValueFactory(new PropertyValueFactory<>("fingerprint"));
        date.setCellValueFactory(new PropertyValueFactory<>("date"));
    }

    @FXML
    private TableView<CiphersTable> cipherTable;
    @FXML
    private TableColumn<CiphersTable,Integer> type;
    @FXML
    private TableColumn<CiphersTable,String> name;
    @FXML
    private TableColumn<CiphersTable,String> location;
    @FXML
    private TableColumn<CiphersTable,String> encryptionType;
    @FXML
    private TableColumn<CiphersTable,Boolean> password;
    @FXML
    private TableColumn<CiphersTable,Boolean> fingerprint;
    @FXML
    private TableColumn<CiphersTable,Date> date;
}
