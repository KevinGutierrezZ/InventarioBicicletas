package cl.duoc.bicicletas.controller;

import cl.duoc.bicicletas.model.Bicicleta;
import cl.duoc.bicicletas.model.Convencional;
import cl.duoc.bicicletas.model.Electrica;
import cl.duoc.bicicletas.repository.BicicletaRepository;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.util.Optional;

public class PrincipalController {

    private static final String CONVENCIONAL = "Convencional";
    private static final String ELECTRICA = "Electrica";

    @FXML private TextField txtBuscar;
    @FXML private TableView<Bicicleta> tablaBicicletas;
    @FXML private TableColumn<Bicicleta, String> colCodigo;
    @FXML private TableColumn<Bicicleta, String> colModelo;
    @FXML private TableColumn<Bicicleta, String> colTipo;
    @FXML private TableColumn<Bicicleta, String> colResultado;

    @FXML private TextField txtCodigo;
    @FXML private TextField txtModelo;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private VBox boxConvencional;
    @FXML private VBox boxElectrica;
    @FXML private TextField txtMarchas;
    @FXML private TextField txtAutonomia;
    @FXML private Label lblMensaje;

    // El controlador solo conoce el Repository (que depende del DAO).
    private final BicicletaRepository repository = new BicicletaRepository();
    private final ObservableList<Bicicleta> datos = FXCollections.observableArrayList();
    private FilteredList<Bicicleta> filtrados;

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colModelo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getModelo()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getClass().getSimpleName()));
        // Polimorfismo: cada subtipo entrega su propio resultado (interfaz de comportamiento)
        colResultado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getResultado()));

        cmbTipo.setItems(FXCollections.observableArrayList(CONVENCIONAL, ELECTRICA));
        cmbTipo.valueProperty().addListener((obs, anterior, nuevo) -> mostrarCamposDeTipo(nuevo));

        filtrados = new FilteredList<>(datos, b -> true);
        tablaBicicletas.setItems(filtrados);
        txtBuscar.textProperty().addListener((obs, anterior, texto) -> filtrar(texto));

        tablaBicicletas.getSelectionModel().selectedItemProperty()
                .addListener((obs, anterior, seleccionada) -> {
                    if (seleccionada != null) {
                        cargarFormulario(seleccionada);
                    }
                });

        recargarTabla();
        mostrarCamposDeTipo(null);
    }

    // ---------- Acciones ----------

    @FXML
    private void onNuevo() {
        limpiarFormulario();
    }

    @FXML
    private void onCancelar() {
        limpiarFormulario();
        mensaje("Operación cancelada.", false);
    }

    @FXML
    private void onGuardar() {
        try {
            Bicicleta seleccionada = tablaBicicletas.getSelectionModel().getSelectedItem();

            Bicicleta bici = construirDesdeFormulario(
                    seleccionada == null ? 0L : seleccionada.getId()
            );

            if (seleccionada == null) {
                repository.registrar(bici);
            } else {
                repository.actualizar(bici);
            }

            recargarTabla();
            limpiarFormulario();
            mensaje("Bicicleta guardada correctamente.", false);

        } catch (IllegalArgumentException e) {
            mensaje(e.getMessage(), true);
        } catch (Exception e) {
            mensaje("Error al guardar: " + e.getMessage(), true);
        }
    }

    @FXML
    private void onEliminar() {
        Bicicleta seleccionada = tablaBicicletas.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            mensaje("Seleccione una bicicleta para eliminar.", true);
            return;
        }

        Alert confirmacion = new Alert(
                Alert.AlertType.CONFIRMATION,
                "¿Eliminar la bicicleta " + seleccionada.getCodigo() + "?",
                ButtonType.YES,
                ButtonType.NO
        );

        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText(null);

        Optional<ButtonType> respuesta = confirmacion.showAndWait();

        if (respuesta.isPresent() && respuesta.get() == ButtonType.YES) {
            try {
                repository.eliminar(seleccionada.getId());

                recargarTabla();
                limpiarFormulario();
                mensaje("Bicicleta eliminada.", false);

            } catch (Exception e) {
                mensaje("Error al eliminar: " + e.getMessage(), true);
            }
        }
    }

    // ---------- Apoyo ----------

    private Bicicleta construirDesdeFormulario(long id) {
        String codigo = txtCodigo.getText() == null ? "" : txtCodigo.getText().trim();
        String modelo = txtModelo.getText() == null ? "" : txtModelo.getText().trim();
        String tipo = cmbTipo.getValue();

        if (codigo.isEmpty()) {
            throw new IllegalArgumentException("El código es obligatorio.");
        }

        if (modelo.isEmpty()) {
            throw new IllegalArgumentException("El modelo es obligatorio.");
        }

        if (tipo == null) {
            throw new IllegalArgumentException("Seleccione el tipo de bicicleta.");
        }

        if (CONVENCIONAL.equals(tipo)) {
            int marchas = enteroPositivo(txtMarchas, "Marchas");

            if (id == 0L) {
                return new Convencional(codigo, modelo, marchas);
            }

            return new Convencional(id, codigo, modelo, marchas);
        }

        int autonomia = enteroPositivo(txtAutonomia, "Autonomía");

        if (id == 0L) {
            return new Electrica(codigo, modelo, autonomia);
        }

        return new Electrica(id, codigo, modelo, autonomia);
    }

    private int enteroPositivo(TextField campo, String nombre) {
        try {
            int valor = Integer.parseInt(campo.getText().trim());
            if (valor <= 0) throw new IllegalArgumentException(nombre + " debe ser un número positivo.");
            return valor;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(nombre + " debe ser un número entero.");
        }
    }

    private void cargarFormulario(Bicicleta b) {
        txtCodigo.setText(b.getCodigo());
        txtModelo.setText(b.getModelo());
        if (b instanceof Convencional c) {
            cmbTipo.setValue(CONVENCIONAL);
            txtMarchas.setText(String.valueOf(c.getMarchas()));
        } else if (b instanceof Electrica e) {
            cmbTipo.setValue(ELECTRICA);
            txtAutonomia.setText(String.valueOf(e.getAutonomiaKm()));
        }
    }

    private void mostrarCamposDeTipo(String tipo) {
        boolean conv = CONVENCIONAL.equals(tipo);
        boolean elec = ELECTRICA.equals(tipo);
        boxConvencional.setVisible(conv);
        boxConvencional.setManaged(conv);
        boxElectrica.setVisible(elec);
        boxElectrica.setManaged(elec);
    }

    private void filtrar(String texto) {
        String t = texto == null ? "" : texto.trim().toLowerCase();
        filtrados.setPredicate(b -> t.isEmpty()
                || b.getCodigo().toLowerCase().contains(t)
                || b.getModelo().toLowerCase().contains(t));
    }

    private void recargarTabla() {
        datos.setAll(repository.listar());
    }

    private void limpiarFormulario() {
        tablaBicicletas.getSelectionModel().clearSelection();
        txtCodigo.clear();
        txtModelo.clear();
        txtMarchas.clear();
        txtAutonomia.clear();
        cmbTipo.setValue(null);
        mostrarCamposDeTipo(null);
    }

    private void mensaje(String texto, boolean error) {
        lblMensaje.setStyle(error ? "-fx-text-fill: #c62828;" : "-fx-text-fill: #2e7d32;");
        lblMensaje.setText(texto);
    }
}