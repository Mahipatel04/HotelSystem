module ca.senecacollege.application.hotelsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql; // Add this line

    // This is the new line you need to add for the SQLite library
    requires org.xerial.sqlitejdbc;


    opens ca.senecacollege.application.hotelsystem to javafx.fxml;
    exports ca.senecacollege.application.hotelsystem;
    exports ca.senecacollege.application.controller;
    opens ca.senecacollege.application.controller to javafx.fxml;
    exports ca.senecacollege.application.database; // Add this line to export the database package
    opens ca.senecacollege.application.database to javafx.fxml;
    exports ca.senecacollege.application.model; // Add this line
    exports ca.senecacollege.application.dao; // Add this line
}