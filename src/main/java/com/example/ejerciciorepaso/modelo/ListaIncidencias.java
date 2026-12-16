package com.example.ejerciciorepaso.modelo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ListaIncidencias {

    private ObservableList<Incidencia> listaIncidencias;

    public ListaIncidencias() {
        this.listaIncidencias = FXCollections.observableArrayList();
        this.cargarDatosPorDefecto();
    }

    public ListaIncidencias(ObservableList<Incidencia> incidencias) {
        this.listaIncidencias = incidencias;
    }

    public void addIncidencia(Incidencia incidencia) {
        if (incidencia != null) {
            this.listaIncidencias.add(incidencia);
        }
    }

    public void removeIncidencia(Incidencia incidencia) {
        if (incidencia != null) {
            this.listaIncidencias.remove(incidencia);
        }
    }

    public void cargarDatosPorDefecto() {
        listaIncidencias.add(new Incidencia(generarId(), "Sin conexión a internet", "PC-01", Prioridad.ALTA, false));
        listaIncidencias.add(new Incidencia(generarId(), "Monitor no enciende", "PC-08", Prioridad.MEDIA, false));
        listaIncidencias.add(new Incidencia(generarId(), "Impresora atascada", "Recepción", Prioridad.ALTA, true));
        listaIncidencias.add(new Incidencia(generarId(), "Fallo en servidor de correo", "Servidor-01", Prioridad.CRITICA, false));
        listaIncidencias.add(new Incidencia(generarId(), "Teclado con teclas rotas", "Aula-2-PC05", Prioridad.BAJA, true));


    }

    public int generarId() {
        int max = 0;
        if (this.listaIncidencias != null) {
            System.out.println("Número de incidencias: " + this.listaIncidencias.size());
            for (Incidencia incidencia : this.listaIncidencias) {
                System.out.println("Incidencia: " + incidencia.getTitulo() + " " + incidencia.getId());
                if (incidencia.getId() > max) {
                    max = incidencia.getId();
                }
            }
        }
        System.out.println("id generado...." + (max + 1));
        return max + 1;
    }

}



