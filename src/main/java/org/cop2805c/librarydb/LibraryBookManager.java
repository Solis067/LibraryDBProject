package org.cop2805c.librarydb;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class LibraryBookManager extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {

        BorderPane root = new BorderPane();

        Scene scene = new Scene(root, 720, 500);
        stage.setTitle("Library Book Manager");
        stage.setScene(scene);
        stage.show();
    }
}

class DatabaseManager {

}

class Book {

}

class Author {

}
