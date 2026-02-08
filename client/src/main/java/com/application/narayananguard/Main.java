package com.application.narayananguard;
import com.application.config.DatabaseHandler;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.Event;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application
{
    @Override
    public void start(Stage stage) throws IOException
    {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("/com/application/narayananguard/pages/start.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 720, 480);
        stage.setTitle("Narayanan Guard");
        stage.setScene(scene);
        stage.show();
        stage.setOnCloseRequest(event -> {onAppClose(event,stage);});
    }

    // Cleanup tasks
    public void onAppClose(Event event,Stage stage) {
        event.consume();
        Platform.runLater(()->{
            DatabaseHandler.closeConnection();
            stage.close();
        });
    }

    public static void main(String[] args)
    {
        launch(args);
    }
}