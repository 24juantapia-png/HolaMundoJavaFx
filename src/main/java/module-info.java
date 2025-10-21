module com.ejemplojavafx.holamundojavfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.ejemplojavafx.holamundojavfx to javafx.fxml;
    exports com.ejemplojavafx.holamundojavfx;
}