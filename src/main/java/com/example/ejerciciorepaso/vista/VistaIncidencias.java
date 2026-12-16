package com.example.ejerciciorepaso.vista;

import com.example.ejerciciorepaso.modelo.Incidencia;
import com.example.ejerciciorepaso.modelo.Prioridad;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;


public class VistaIncidencias extends BorderPane {
    //controles del formulario
    private TextField txtId;
    private TextField txtTitulo;
    private TextField txtEquipo;
    private ComboBox<Prioridad> cmbPrioridad;
    private CheckBox chkResuelta;
    private Button btnAnadir;

    //Tabla
    private TableView<Incidencia> tablaIncidencias;
    private Button btnMarcarResuelta, btnEliminar, btnCargarDatosXDefecto, btnListarNoResueltas, btnEditarIncidencia;

    public VistaIncidencias() {
        VBox panelFormulario = crearFormulario();
        this.setLeft(panelFormulario);
        VBox panelTabla = crearPanelTabla();
        this.setCenter(panelTabla);
    }

    private VBox crearFormulario() {
        VBox panelFormulario = new VBox(20);
        panelFormulario.setPadding(new Insets(10, 10, 10, 10));
        Label lblCabecera = new Label("Nueva incidencia");
        Label lblTitulo = new Label("Titulo:");
        Label lblEquipo = new Label("Equipo:");
        Label lblPrioridad = new Label("Prioridad:");
        Label lblResuelta = new Label("Esta resuelta?");
        txtTitulo = new TextField();
        txtEquipo = new TextField();
        cmbPrioridad = new ComboBox<>();
        chkResuelta = new CheckBox();
        btnAnadir = new Button("Añadir Incidencia");
        panelFormulario.getChildren().addAll(lblCabecera, lblTitulo, txtTitulo,
                lblEquipo, txtEquipo,
                lblPrioridad, cmbPrioridad,
                lblResuelta, chkResuelta,
                btnAnadir);

        return panelFormulario;
    }

    private VBox crearPanelTabla() {
        VBox panelTabla = new VBox(10);
        panelTabla.setPadding(new Insets(10, 10, 10, 10));
        tablaIncidencias = new TableView<>();
        TableColumn<Incidencia, Integer> colId = new TableColumn<>("id");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Incidencia, String> colTitulo = new TableColumn<>("titulo");
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));

        TableColumn<Incidencia, String> colEquipo = new TableColumn<>("equipo");
        colEquipo.setCellValueFactory(new PropertyValueFactory<>("equipo"));

        TableColumn<Incidencia, Prioridad> colPrioridad = new TableColumn<>("prioridad");
        colPrioridad.setCellValueFactory(new PropertyValueFactory<>("prioridad"));

        TableColumn<Incidencia, Boolean> colResuelta = new TableColumn<>("resuelta");
        colResuelta.setCellValueFactory(new PropertyValueFactory<>("resuelta"));

        HBox panelBotones = crearBotonera();
        tablaIncidencias.getColumns().addAll(colId, colTitulo, colEquipo, colPrioridad, colResuelta);
        panelTabla.getChildren().addAll(tablaIncidencias, panelBotones);
        return panelTabla;
    }

    private HBox crearBotonera() {
        HBox panelBotones = new HBox(15);
        btnMarcarResuelta = new Button("Marcar como resuelta");
        btnEliminar = new Button("Eliminar Seleccionada");
        btnCargarDatosXDefecto = new Button("Cargar datos por defecto");
        btnListarNoResueltas = new Button("Listar incidencias no resueltas");
        btnEditarIncidencia = new Button("Editar incidencia");
        panelBotones.getChildren().addAll(btnMarcarResuelta, btnEliminar, btnCargarDatosXDefecto, btnListarNoResueltas, btnEditarIncidencia);
        return panelBotones;
    }

    public TextField getTxtId() {
        return txtId;
    }

    public TextField getTxtTitulo() {
        return txtTitulo;
    }

    public TextField getTxtEquipo() {
        return txtEquipo;
    }

    public ComboBox<Prioridad> getCmbPrioridad() {
        return cmbPrioridad;
    }

    public CheckBox getChkResuelta() {
        return chkResuelta;
    }

    public Button getBtnAnadir() {
        return btnAnadir;
    }

    public TableView<Incidencia> getTablaIncidencias() {
        return tablaIncidencias;
    }

    public Button getBtnMarcarResuelta() {
        return btnMarcarResuelta;
    }

    public Button getBtnEliminar() {
        return btnEliminar;
    }

    public Button getBtnCargarDatosXDefecto() {
        return btnCargarDatosXDefecto;
    }

    public Button getBtnListarNoResueltas() {
        return btnListarNoResueltas;
    }

    public Button getBtnEditarIncidencia() {
        return btnEditarIncidencia;
    }
}