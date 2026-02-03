package com.example.agrilink;
import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class HelloApplication extends Application {

    // Stage
    @FXML
    private static Stage stage;


    // Primary Scene
    @Override
    public void start(Stage stage) throws IOException
    {
        HelloApplication.stage = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("landing.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 900, 600);
        stage.setTitle("AgriLink");
        stage.setScene(scene);
        stage.show();
    }



    // Load Scene
    public static void sceneChanger(String fxml)
    {
        try
        {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(fxml));
            Scene scene = new Scene(fxmlLoader.load(), 900, 600);
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.fillInStackTrace();
        }
    }

}
