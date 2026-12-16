package com.example.ejerciciorepaso.controlador;

import com.example.ejerciciorepaso.modelo.ListaIncidencias;
import com.example.ejerciciorepaso.vista.VistaIncidencias;

public class VistaIncidenciasController {
    private VistaIncidencias vista;
    private ListaIncidencias modelo;

    public VistaIncidenciasController(ListaIncidencias modelo, VistaIncidencias vista) {
        this.modelo = modelo;
        this.vista = vista;
        inicializarDatos();

    }

    private void inicializarDatos() {
    }


}
