package com.example.gamevault.controller;

import com.example.gamevault.dao.PersistenciaExeption;
import com.example.gamevault.repository.ProveedorRepository;
import com.example.gamevault.repository.VideojuegoRepository;
import com.example.gamevault.model.JuegoNuevo;
import com.example.gamevault.model.JuegoUsado;
import com.example.gamevault.model.Proveedor;
import com.example.gamevault.model.Videojuego;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

public class MainController {

    private final ProveedorRepository proveedorRepository = new ProveedorRepository();
    private final VideojuegoRepository videojuegoRepository = new VideojuegoRepository();
    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL");
    private final NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(LOCALE_CL);

    private final ObservableList<Videojuego> listaJuegos = FXCollections.observableArrayList();
    private final ObservableList<Proveedor> listaProveedores = FXCollections.observableArrayList();
    private String plataformaFiltroActual = "Todos";

    @FXML private Label lblMensaje;

    // Catálogo
    @FXML private TextField txtBuscar;
    @FXML private Button btnTodos;
    @FXML private Button btnPS5;
    @FXML private Button btnPS4;
    @FXML private Button btnXbox;
    @FXML private Button btnNintendo;
    @FXML private VBox vboxCatalogo;

    // Inventario - Formulario
    @FXML private TextField txtCodigo;
    @FXML private TextField txtTitulo;
    @FXML private ComboBox<String> cbPlataforma;
    @FXML private ComboBox<Proveedor> cbProveedor;
    @FXML private ComboBox<String> cbEdicion;
    @FXML private ComboBox<String> cbGenero;
    @FXML private TextField txtPrecioBase;
    @FXML private ComboBox<String> cbEstado;
    @FXML private TextField txtGarantia;
    @FXML private ComboBox<String> cbCondicion;
    @FXML private CheckBox chkCajaOriginal;

    // Inventario - Tabla
    @FXML private TableView<Videojuego> tablaInventario;
    @FXML private TableColumn<Videojuego, String> colCodigo;
    @FXML private TableColumn<Videojuego, String> colTitulo;
    @FXML private TableColumn<Videojuego, String> colPlataforma;
    @FXML private TableColumn<Videojuego, String> colEstado;
    @FXML private TableColumn<Videojuego, String> colProveedor;
    @FXML private TableColumn<Videojuego, String> colPrecioBase;
    @FXML private TableColumn<Videojuego, String> colPrecioFinal;

    // Proveedores
    @FXML private TextField txtProvCodigo;
    @FXML private TextField txtProvNombre;
    @FXML private TextField txtProvTelefono;
    @FXML private TableView<Proveedor> tablaProveedores;
    @FXML private TableColumn<Proveedor, String> colProvCodigo;
    @FXML private TableColumn<Proveedor, String> colProvNombre;
    @FXML private TableColumn<Proveedor, String> colProvTelefono;

    @FXML
    public void initialize() {
        cbPlataforma.getItems().addAll("PS4", "PS5", "Xbox One", "Xbox Series X", "Nintendo Switch");
        cbGenero.getItems().addAll("Acción", "Aventura", "Deportes", "Carreras", "Estrategia", "Simulación");
        cbEstado.getItems().addAll("Disponible", "Reservado", "Vendido");
        cbEdicion.getItems().addAll("Estándar", "Deluxe", "Coleccionista");
        cbCondicion.getItems().addAll("Excelente", "Buena", "Regular");
        cbEstado.setValue("Disponible");

        configurarTablas();
        configurarEventosFormulario();
        configurarCatalogo();
        cargarDatos();

        aplicarEstiloOscuroCombo(cbPlataforma);
        aplicarEstiloOscuroCombo(cbProveedor);
        aplicarEstiloOscuroCombo(cbEdicion);
        aplicarEstiloOscuroCombo(cbGenero);
        aplicarEstiloOscuroCombo(cbCondicion);
        aplicarEstiloOscuroCombo(cbEstado);
    }

    private void configurarTablas() {
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTitulo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitulo()));
        colPlataforma.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPlataforma()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colProveedor.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getProveedor().getNombreComercial()));
        colPrecioBase.setCellValueFactory(c -> new SimpleStringProperty(formatoMoneda.format(c.getValue().getPrecioBase())));
        colPrecioFinal.setCellValueFactory(c -> new SimpleStringProperty(formatoMoneda.format(c.getValue().calcularPrecioFinal())));
        tablaInventario.setItems(listaJuegos);

        tablaInventario.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, sel) -> {
            if (sel != null) {
                cargarEnFormulario(sel);
            }
        });

        colProvCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigoProveedor()));
        colProvNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombreComercial()));
        colProvTelefono.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTelefono()));
        tablaProveedores.setItems(listaProveedores);
        cbProveedor.setItems(listaProveedores);
    }

    private void configurarEventosFormulario() {
        txtCodigo.textProperty().addListener((obs, oldVal, newVal) -> {
            String cod = newVal == null ? "" : newVal.trim().toUpperCase();
            actualizarCamposSegunTipo(cod);
        });
    }

    private void actualizarCamposSegunTipo(String codigo) {
        if (codigo.startsWith("NEW")) {
            cbEdicion.setDisable(false);
            txtGarantia.setDisable(false);
            cbCondicion.setDisable(true);
            cbCondicion.setValue(null);
            chkCajaOriginal.setDisable(true);
            chkCajaOriginal.setSelected(false);
        } else if (codigo.startsWith("USD")) {
            cbEdicion.setDisable(true);
            cbEdicion.setValue(null);
            txtGarantia.setDisable(true);
            txtGarantia.clear();
            cbCondicion.setDisable(false);
            chkCajaOriginal.setDisable(false);
        } else {
            cbEdicion.setDisable(false);
            txtGarantia.setDisable(false);
            cbCondicion.setDisable(false);
            chkCajaOriginal.setDisable(false);
        }
    }

    private void configurarCatalogo() {
        txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> actualizarCatalogo());

        btnTodos.setOnAction(e -> { plataformaFiltroActual = "Todos"; marcarBotonActivo(btnTodos); actualizarCatalogo(); });
        btnPS5.setOnAction(e -> { plataformaFiltroActual = "PS5"; marcarBotonActivo(btnPS5); actualizarCatalogo(); });
        btnPS4.setOnAction(e -> { plataformaFiltroActual = "PS4"; marcarBotonActivo(btnPS4); actualizarCatalogo(); });
        btnXbox.setOnAction(e -> { plataformaFiltroActual = "XBOX"; marcarBotonActivo(btnXbox); actualizarCatalogo(); });
        btnNintendo.setOnAction(e -> { plataformaFiltroActual = "Nintendo Switch"; marcarBotonActivo(btnNintendo); actualizarCatalogo(); });

        marcarBotonActivo(btnTodos);
    }

    private void marcarBotonActivo(Button activo) {
        String estiloInactivo = "-fx-background-color: #2A2F45; -fx-text-fill: white; -fx-background-radius: 6; -fx-cursor: hand;";
        String estiloActivo = "-fx-background-color: #3C5CE8; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-cursor: hand;";

        Button[] botones = {btnTodos, btnPS5, btnPS4, btnXbox, btnNintendo};
        for (Button b : botones) {
            if (b != null) {
                b.setStyle(b == activo ? estiloActivo : estiloInactivo);
            }
        }
    }

    private void cargarDatos() {
        try {
            listaProveedores.setAll(proveedorRepository.listarTodos());
            listaJuegos.setAll(videojuegoRepository.listarTodos());
            actualizarCatalogo();
            lblMensaje.setText("Sistema listo: " + listaJuegos.size() + " videojuegos y " + listaProveedores.size() + " proveedores activos.");
        } catch (PersistenciaExeption e) {
            mostrarError("Error de base de datos", e.getMessage());
        }
    }

    private void actualizarCatalogo() {
        vboxCatalogo.getChildren().clear();
        String filtroTexto = txtBuscar.getText() == null ? "" : txtBuscar.getText().trim().toLowerCase();

        List<Videojuego> filtrados = listaJuegos.stream()
                .filter(v -> {
                    if (plataformaFiltroActual.equals("Todos")) return true;
                    if (plataformaFiltroActual.equals("XBOX")) {
                        return v.getPlataforma().toUpperCase().startsWith("XBOX");
                    }
                    return v.getPlataforma().equalsIgnoreCase(plataformaFiltroActual);
                })
                .filter(v -> filtroTexto.isEmpty()
                        || v.getTitulo().toLowerCase().contains(filtroTexto)
                        || v.getCodigo().toLowerCase().contains(filtroTexto)
                        || v.getProveedor().getNombreComercial().toLowerCase().contains(filtroTexto))
                .collect(Collectors.toList());

        if (filtrados.isEmpty()) {
            Label lblVacio = new Label("No hay videojuegos que coincidan con los filtros seleccionados.");
            lblVacio.setStyle("-fx-text-fill: #9CA3AF; -fx-font-style: italic;");
            lblVacio.setPadding(new Insets(12));
            vboxCatalogo.getChildren().add(lblVacio);
            return;
        }

        for (Videojuego v : filtrados) {
            HBox tarjeta = new HBox(12);
            tarjeta.setPadding(new Insets(10));
            tarjeta.setStyle("-fx-border-color: #2D324A; -fx-border-radius: 5; -fx-background-color: #1E2130; -fx-background-radius: 5;");

            Label lblBadge = new Label(v.getCodigo());
            lblBadge.setStyle("-fx-font-weight: bold; -fx-text-fill: #C7ED0E;");

            Label lblFicha = new Label(v.obtenerFichaComercial() + " | Proveedor: " + v.getProveedor().getNombreComercial());
            lblFicha.setStyle("-fx-text-fill: #E0E4F5;");
            lblFicha.setWrapText(true);

            tarjeta.getChildren().addAll(lblBadge, lblFicha);
            vboxCatalogo.getChildren().add(tarjeta);
        }
    }

    @FXML
    protected void onRegistrarProveedor() {
        try {
            String cod = txtProvCodigo.getText() == null ? "" : txtProvCodigo.getText().trim().toUpperCase();
            String nombre = txtProvNombre.getText() == null ? "" : txtProvNombre.getText().trim();
            String tel = txtProvTelefono.getText() == null ? "" : txtProvTelefono.getText().trim();

            if (cod.isEmpty() || nombre.isEmpty() || tel.isEmpty()) {
                throw new IllegalArgumentException("Todos los campos del proveedor son obligatorios.");
            }
            if (!tel.matches("^[0-9]{9}$")) {
                throw new IllegalArgumentException("El teléfono del proveedor debe contener exactamente 9 dígitos.");
            }

            proveedorRepository.registrar(new Proveedor(cod, nombre, tel));
            txtProvCodigo.clear();
            txtProvNombre.clear();
            txtProvTelefono.clear();
            cargarDatos();
            lblMensaje.setText("Proveedor " + nombre + " registrado correctamente.");
        } catch (IllegalArgumentException | PersistenciaExeption e) {
            mostrarError("No se pudo registrar proveedor", e.getMessage());
        }
    }

    @FXML
    protected void onRegistrar() {
        try {
            Videojuego v = construirYValidarVideojuego(true);
            boolean existe = listaJuegos.stream()
                    .anyMatch(item -> item.getCodigo().equalsIgnoreCase(v.getCodigo()));
            if (existe) {
                throw new IllegalArgumentException("Ya existe un videojuego registrado con el código " + v.getCodigo() + ".");
            }
            videojuegoRepository.registrar(v);
            cargarDatos();
            onLimpiar();
            lblMensaje.setText("Videojuego " + v.getCodigo() + " registrado correctamente.");
        } catch (IllegalArgumentException | PersistenciaExeption e) {
            mostrarError("No se pudo registrar", e.getMessage());
        }
    }

    @FXML
    protected void onEditar() {
        Videojuego seleccionado = tablaInventario.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selección requerida", "Selecciona un videojuego de la tabla para editar.");
            return;
        }
        try {
            Videojuego v = construirYValidarVideojuego(false);
            videojuegoRepository.actualizar(v);
            cargarDatos();
            onLimpiar();
            lblMensaje.setText("Videojuego " + v.getCodigo() + " actualizado.");
        } catch (IllegalArgumentException | PersistenciaExeption e) {
            mostrarError("No se pudo editar", e.getMessage());
        }
    }

    @FXML
    protected void onEliminar() {
        Videojuego seleccionado = tablaInventario.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selección requerida", "Selecciona un videojuego de la tabla para eliminar.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmar eliminación");
        confirm.setHeaderText("¿Eliminar el videojuego " + seleccionado.getCodigo() + "?");
        confirm.setContentText("Título: " + seleccionado.getTitulo());

        Optional<ButtonType> res = confirm.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            try {
                videojuegoRepository.eliminar(seleccionado.getCodigo());
                cargarDatos();
                onLimpiar();
                lblMensaje.setText("Videojuego eliminado.");
            } catch (PersistenciaExeption e) {
                mostrarError("Error al eliminar", e.getMessage());
            }
        }
    }

    @FXML
    protected void onLimpiar() {
        txtCodigo.clear();
        txtCodigo.setDisable(false);
        txtTitulo.clear();
        cbPlataforma.setValue(null);
        cbGenero.setValue(null);
        txtPrecioBase.clear();
        cbEstado.setValue("Disponible");
        cbProveedor.setValue(null);
        cbEdicion.setValue(null);
        txtGarantia.clear();
        cbCondicion.setValue(null);
        chkCajaOriginal.setSelected(false);
        tablaInventario.getSelectionModel().clearSelection();
        actualizarCamposSegunTipo("");
    }

    private void cargarEnFormulario(Videojuego v) {
        txtCodigo.setText(v.getCodigo());
        txtCodigo.setDisable(true);
        txtTitulo.setText(v.getTitulo());
        cbPlataforma.setValue(v.getPlataforma());
        cbGenero.setValue(v.getGenero());
        txtPrecioBase.setText(String.valueOf((int) v.getPrecioBase()));
        cbEstado.setValue(v.getEstado());

        for (Proveedor p : listaProveedores) {
            if (p.getCodigoProveedor().equals(v.getProveedor().getCodigoProveedor())) {
                cbProveedor.setValue(p);
                break;
            }
        }

        actualizarCamposSegunTipo(v.getCodigo());

        if (v instanceof JuegoNuevo) {
            JuegoNuevo jn = (JuegoNuevo) v;
            cbEdicion.setValue(jn.getEdicion());
            txtGarantia.setText(String.valueOf(jn.getGarantia()));
        } else if (v instanceof JuegoUsado) {
            JuegoUsado ju = (JuegoUsado) v;
            cbCondicion.setValue(ju.getCondicion());
            chkCajaOriginal.setSelected(ju.isCajaOriginal());
        }
    }

    private Videojuego construirYValidarVideojuego(boolean esNuevoRegistro) {
        String codigo = txtCodigo.getText() == null ? "" : txtCodigo.getText().trim().toUpperCase();
        String titulo = txtTitulo.getText() == null ? "" : txtTitulo.getText().trim();
        String plataforma = cbPlataforma.getValue();
        String genero = cbGenero.getValue();
        String precioTxt = txtPrecioBase.getText() == null ? "" : txtPrecioBase.getText().trim();
        String estado = cbEstado.getValue();
        Proveedor proveedor = cbProveedor.getValue();

        if (!codigo.matches("^(NEW|USD)-[0-9]{3}$")) {
            throw new IllegalArgumentException("El código debe tener formato NEW-001 o USD-001.");
        }
        if (titulo.isEmpty() || plataforma == null || genero == null || precioTxt.isEmpty() || proveedor == null) {
            throw new IllegalArgumentException("Todos los campos obligatorios deben estar completos.");
        }

        if (esNuevoRegistro) {
            estado = "Disponible";
        } else if (estado == null) {
            throw new IllegalArgumentException("Debe seleccionar un estado válido.");
        }

        double precioBase;
        try {
            precioBase = Double.parseDouble(precioTxt);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El precio base debe ser un número válido.");
        }
        if (!Double.isFinite(precioBase) || precioBase < 1000 || precioBase > 200000) {
            throw new IllegalArgumentException("El precio base debe estar entre $1.000 y $200.000.");
        }

        if (codigo.startsWith("NEW-")) {
            String edicion = cbEdicion.getValue();
            String garantiaTxt = txtGarantia.getText() == null ? "" : txtGarantia.getText().trim();
            if (edicion == null || garantiaTxt.isEmpty()) {
                throw new IllegalArgumentException("Para videojuegos nuevos debes indicar edición y garantía.");
            }
            int garantia;
            try {
                garantia = Integer.parseInt(garantiaTxt);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("La garantía debe ser un número entero de meses.");
            }
            if (garantia < 1 || garantia > 12) {
                throw new IllegalArgumentException("La garantía debe encontrarse entre 1 y 12 meses.");
            }
            return new JuegoNuevo(codigo, titulo, plataforma, genero, precioBase, "default.png", estado, proveedor, edicion, garantia);
        } else {
            String condicion = cbCondicion.getValue();
            if (condicion == null) {
                throw new IllegalArgumentException("Para videojuegos usados debes seleccionar la condición física.");
            }
            boolean cajaOriginal = chkCajaOriginal.isSelected();
            return new JuegoUsado(codigo, titulo, plataforma, genero, precioBase, "default.png", estado, proveedor, condicion, cajaOriginal);
        }
    }

    private void mostrarError(String titulo, String mensaje) {
        lblMensaje.setText("Error: " + mensaje);
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error de validación");
        alert.setHeaderText(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private <T> void aplicarEstiloOscuroCombo(ComboBox<T> combo) {
        combo.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(T item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(combo.getPromptText());
                    setStyle("-fx-text-fill: #8E95B2; -fx-background-color: transparent;");
                } else {
                    setText(item.toString());
                    setStyle("-fx-text-fill: white; -fx-background-color: transparent;");
                }
            }
        });

        combo.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(T item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("-fx-background-color: #282C40;");
                } else {
                    setText(item.toString());
                    setStyle("-fx-text-fill: white; -fx-background-color: #282C40;");
                }
            }
        });
    }

}