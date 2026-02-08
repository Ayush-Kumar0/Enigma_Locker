module com.application.narayananguard {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires com.h2database;
    requires jbcrypt;


    exports com.application.narayananguard;
    opens com.application.narayananguard to javafx.fxml;

    exports com.application.models;
    opens com.application.models to javafx.base;

    exports com.application.narayananguard.controllers;
    opens com.application.narayananguard.controllers to javafx.fxml;

    exports com.application.narayananguard.controllers.Cipher;
    opens com.application.narayananguard.controllers.Cipher to javafx.fxml;

    exports com.application.narayananguard.controllers.Decipher;
    opens com.application.narayananguard.controllers.Decipher to javafx.fxml;

    exports com.application.narayananguard.controllers.Recent;
    opens com.application.narayananguard.controllers.Recent to javafx.fxml;

    exports com.application.narayananguard.controllers.Settings;
    opens com.application.narayananguard.controllers.Settings to javafx.fxml;

    exports com.application.cryptography.files;
    opens com.application.cryptography.files to javafx.fxml;
}