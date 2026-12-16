module com.example.ejerciciorepaso {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.ejerciciorepaso to javafx.fxml;
    exports com.example.ejerciciorepaso;
}