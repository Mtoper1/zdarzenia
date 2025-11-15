module com.example.zdarzenia {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.zdarzenia to javafx.fxml;
    exports com.example.zdarzenia;
}