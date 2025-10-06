
package com.gudang;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;
        setRoot("login");
        stage.setTitle("Aplikasi Gudang - Login");
        stage.setResizable(false);
        stage.show();
    }

    public static void setRoot(String fxml) {
        try {
            Parent root = FXMLLoader.load(App.class.getResource("/com/gudang/views/" + fxml + ".fxml"));
            Scene scene = new Scene(root);
            scene.getStylesheets().add(App.class.getResource("/com/gudang/styles/application.css").toExternalForm());
            primaryStage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

    private static void launch(String[] args) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'launch'");
    }

    private static class Parent {

        public Parent() {
        }
    }
}
