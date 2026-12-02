module org.cop2805c.librarydb {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.cop2805c.librarydb to javafx.fxml;
    exports org.cop2805c.librarydb;
}