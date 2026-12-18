module cl.duoc.bicicletas {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires com.oracle.database.jdbc;

    exports cl.duoc.bicicletas.app;

    opens cl.duoc.bicicletas.controller to javafx.fxml;
}
