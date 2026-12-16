package com.example.ejerciciorepaso.modelo;

public class Incidencia {

    private int id;
    private String titulo;
    private String equipo;
    private Prioridad prioridad;
    private boolean resuelta;

    public Incidencia(int id, String titulo, String equipo, Prioridad prioridad, boolean resulta) {
        this.id = id;
        this.titulo = titulo;
        this.equipo = equipo;
        this.prioridad = prioridad;
        this.resuelta = resulta;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getEquipo() {
        return equipo;
    }

    public void setEquipo(String equipo) {
        this.equipo = equipo;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(Prioridad prioridad) {
        this.prioridad = prioridad;
    }

    public boolean isResulta() {
        return resuelta;
    }

    public void setResulta(boolean resuelta) {
        this.resuelta = resuelta;
    }

    @Override
    public String toString() {
        return "Incidencia{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", equipo='" + equipo + '\'' +
                ", prioridad=" + prioridad +
                ", resulta=" + resuelta +
                '}';
    }


}
