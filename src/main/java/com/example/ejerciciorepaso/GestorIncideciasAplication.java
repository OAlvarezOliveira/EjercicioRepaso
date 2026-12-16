package com.example.ejerciciorepaso;

import com.example.ejerciciorepaso.controlador.VistaIncidenciasController;
import com.example.ejerciciorepaso.modelo.ListaIncidencias;
import com.example.ejerciciorepaso.vista.VistaIncidencias;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class GestorIncideciasAplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
//        FXMLLoader fxmlLoader = new FXMLLoader(GestorIncideciasAplication.class.getResource("hello-view.fxml"));
//        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
//        stage.setTitle("Hello!");
//        stage.setScene(scene);
//        stage.show();

        ListaIncidencias modelo = new ListaIncidencias();
        VistaIncidencias vista = new VistaIncidencias();

        VistaIncidenciasController ctlvistas = new VistaIncidenciasController(modelo, vista);
        Scene scene = new Scene(vista);
        stage.setTitle("Gestor de incidencias");
        stage.setScene(scene);
        stage.show();




    }
}
