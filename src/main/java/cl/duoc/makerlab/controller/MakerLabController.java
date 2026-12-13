package cl.duoc.makerlab.controller;

import cl.duoc.makerlab.HelloApplication;
import cl.duoc.makerlab.model.Cliente;
import cl.duoc.makerlab.model.CorteLaser;
import cl.duoc.makerlab.model.Impresion3D;
import cl.duoc.makerlab.model.Procesable;
import cl.duoc.makerlab.model.TrabajoFabricacion;
import cl.duoc.makerlab.repository.ClienteRepository;
import cl.duoc.makerlab.repository.TrabajoFabricacionRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class MakerLabController {

    private static final int MAX_TRABAJOS_CLIENTE = 5;
    private static final int MAX_ACTIVOS_3D = 8;
    private static final int MAX_ACTIVOS_LASER = 5;

    @FXML private Label lblCapacidad3D;
    @FXML private Label lblCapacidadLaser;

    @FXML private ComboBox<Cliente> cbCliente;
    @FXML private ComboBox<String> cbTipoTrabajo;
    @FXML private TextField txtDescripcion;

    @FXML private VBox panel3D;
    @FXML private ComboBox<String> cbMaterial3D;
    @FXML private Spinner<Integer> spGramos;
    @FXML private Spinner<Integer> spHoras3D;

    @FXML private VBox panelLaser;
    @FXML private ComboBox<String> cbMaterialLaser;
    @FXML private Spinner<Integer> spSuperficie;
    @FXML private Spinner<Integer> spMinutosLaser;

    @FXML private Label lblPrecioEstimado;
    @FXML private TextField txtBuscar;
    @FXML private Label lblMensaje;

    @FXML private TableView<TrabajoFabricacion> tablaTrabajos;
    @FXML private TableColumn<TrabajoFabricacion, String> colCodigo;
    @FXML private TableColumn<TrabajoFabricacion, String> colCliente;
    @FXML private TableColumn<TrabajoFabricacion, String> colTipo;
    @FXML private TableColumn<TrabajoFabricacion, String> colDescripcion;
    @FXML private TableColumn<TrabajoFabricacion, String> colDetalle;
    @FXML private TableColumn<TrabajoFabricacion, String> colPrecio;
    @FXML private TableColumn<TrabajoFabricacion, String> colEstado;

    private final ClienteRepository clienteRepo = new ClienteRepository();
    private final TrabajoFabricacionRepository trabajoRepo = new TrabajoFabricacionRepository();

    private final ObservableList<Cliente> listaClientes = FXCollections.observableArrayList();
    private final ObservableList<TrabajoFabricacion> listaTrabajos = FXCollections.observableArrayList();
    private FilteredList<TrabajoFabricacion> listaFiltrada;

    @FXML
    public void initialize() {
        configurarFormulario();
        configurarTabla();
        configurarFiltro();
        cargarDatosDesdeBD();
        actualizarPrecioEstimado();
        actualizarContadores();
    }

    private void configurarFormulario() {
        cbCliente.setItems(listaClientes);
        cbCliente.setConverter(new StringConverter<>() {
            @Override
            public String toString(Cliente cliente) {
                if (cliente == null) {
                    return "";
                }
                return cliente.getNombreCompleto();
            }

            @Override
            public Cliente fromString(String s) {
                return null;
            }
        });

        cbTipoTrabajo.getItems().addAll("Impresión 3D", "Corte Láser");
        cbTipoTrabajo.getSelectionModel().selectFirst();

        // Valores exactos que validan Impresion3D.java y CorteLaser.java
        cbMaterial3D.getItems().addAll("PLA", "ABS", "PETG");
        cbMaterial3D.getSelectionModel().selectFirst();

        cbMaterialLaser.getItems().addAll("Madera", "Acrílico", "Cartón");
        cbMaterialLaser.getSelectionModel().selectFirst();

        spGramos.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 1000, 50));
        spHoras3D.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 48, 2));
        spSuperficie.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10000, 100));
        spMinutosLaser.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 600, 15));

        cbTipoTrabajo.valueProperty().addListener((obs, anterior, nuevo) -> {
            cambiarPanelTipo(nuevo);
            actualizarPrecioEstimado();
        });

        spGramos.valueProperty().addListener((obs, o, n) -> actualizarPrecioEstimado());
        spHoras3D.valueProperty().addListener((obs, o, n) -> actualizarPrecioEstimado());
        spSuperficie.valueProperty().addListener((obs, o, n) -> actualizarPrecioEstimado());
        spMinutosLaser.valueProperty().addListener((obs, o, n) -> actualizarPrecioEstimado());
    }

    private void configurarTabla() {
        colCodigo.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getId_unico()));

        colCliente.setCellValueFactory(dato -> {
            Cliente c = dato.getValue().getCliente();
            String nombre = (c != null) ? c.getNombreCompleto() : "Sin cliente";
            return new SimpleStringProperty(nombre);
        });

        colTipo.setCellValueFactory(dato -> {
            String tipo = (dato.getValue() instanceof Impresion3D) ? "Impresión 3D" : "Corte Láser";
            return new SimpleStringProperty(tipo);
        });

        colDescripcion.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getDescripcion()));

        colDetalle.setCellValueFactory(dato -> {
            TrabajoFabricacion t = dato.getValue();
            if (t instanceof Impresion3D) {
                Impresion3D imp = (Impresion3D) t;
                return new SimpleStringProperty(imp.getMaterial3D() + " - " + imp.getGramos() + "g / " + imp.getHoras() + "h");
            } else if (t instanceof CorteLaser) {
                CorteLaser laser = (CorteLaser) t;
                return new SimpleStringProperty(laser.getMaterial() + " - " + laser.getSuperficie() + "cm2 / " + laser.getMinutos() + "min");
            }
            return new SimpleStringProperty("");
        });

        // Polimorfismo: llama al calcularCosto() de Impresion3D o CorteLaser según corresponda
        colPrecio.setCellValueFactory(dato -> {
            int costo = (int) dato.getValue().calcularCosto();
            return new SimpleStringProperty("$" + costo);
        });

        colEstado.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getEstado()));

        // Regla visual I2: pinta cada fila según su estado
        tablaTrabajos.setRowFactory(tv -> new TableRow<>() {
            @Override
            protected void updateItem(TrabajoFabricacion trabajo, boolean empty) {
                super.updateItem(trabajo, empty);
                getStyleClass().removeAll(
                        "estado-recibido",
                        "estado-fabricacion",
                        "estado-finalizado",
                        "estado-entregado"
                );

                if (empty || trabajo == null || trabajo.getEstado() == null) {
                    return;
                }

                String estado = trabajo.getEstado();
                if (estado.equals("RECIBIDO")) {
                    getStyleClass().add("estado-recibido");
                } else if (estado.equals("EN_FABRICACION")) {
                    getStyleClass().add("estado-fabricacion");
                } else if (estado.equals("FINALIZADO")) {
                    getStyleClass().add("estado-finalizado");
                } else if (estado.equals("ENTREGADO")) {
                    getStyleClass().add("estado-entregado");
                }
            }
        });
    }

    private void configurarFiltro() {
        listaFiltrada = new FilteredList<>(listaTrabajos, t -> true);
        tablaTrabajos.setItems(listaFiltrada);

        txtBuscar.textProperty().addListener((obs, anterior, texto) -> {
            String filtro = (texto == null) ? "" : texto.trim().toLowerCase();

            listaFiltrada.setPredicate(trabajo -> {
                if (filtro.isEmpty()) {
                    return true;
                }
                if (trabajo.getId_unico() != null && trabajo.getId_unico().toLowerCase().contains(filtro)) {
                    return true;
                }
                if (trabajo.getDescripcion() != null && trabajo.getDescripcion().toLowerCase().contains(filtro)) {
                    return true;
                }
                if (trabajo.getEstado() != null && trabajo.getEstado().toLowerCase().contains(filtro)) {
                    return true;
                }
                if (trabajo.getCliente() != null && trabajo.getCliente().getNombreCompleto().toLowerCase().contains(filtro)) {
                    return true;
                }
                return false;
            });
        });
    }

    private void cargarDatosDesdeBD() {
        try {
            ArrayList<Cliente> clientesBD = clienteRepo.verClientes();
            listaClientes.setAll(clientesBD);

            ArrayList<TrabajoFabricacion> trabajosBD = trabajoRepo.verTrabajos();
            listaTrabajos.setAll(trabajosBD);
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de conexión",
                    "No se pudieron cargar los datos desde la base de datos: " + e.getMessage());
        }
    }

    @FXML
    private void onAbrirNuevoCliente() {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("Cliente_view.fxml"));
            Scene scene = new Scene(loader.load());

            ClienteController controller = loader.getController();
            controller.setClienteRepo(clienteRepo);

            Stage modal = new Stage();
            modal.setTitle("Nuevo Cliente - MakerLab");
            modal.initModality(Modality.APPLICATION_MODAL);
            modal.setScene(scene);
            modal.showAndWait();

            Cliente creado = controller.getClienteCreado();
            if (creado != null) {
                listaClientes.setAll(clienteRepo.verClientes());
                seleccionarClientePorCorreo(creado.getCorreo());
                lblMensaje.setText("Cliente registrado: " + creado.getNombreCompleto());
            }
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de vista",
                    "No se pudo abrir la ventana de clientes: " + e.getMessage());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos",
                    "No se pudo recargar la lista de clientes: " + e.getMessage());
        }
    }

    @FXML
    private void onRegistrarTrabajo() {
        try {
            Cliente cliente = cbCliente.getValue();
            if (cliente == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Falta cliente", "Debes seleccionar un cliente.");
                return;
            }

            if (contarTrabajosDeCliente(cliente) >= MAX_TRABAJOS_CLIENTE) {
                mostrarAlerta(Alert.AlertType.WARNING, "Límite alcanzado",
                        "Este cliente ya tiene el máximo de " + MAX_TRABAJOS_CLIENTE + " trabajos registrados.");
                return;
            }

            String descripcion = txtDescripcion.getText();
            String tipo = cbTipoTrabajo.getValue();
            String codigo = generarCodigoUnico();
            Date fechaHoy = new Date();

            TrabajoFabricacion nuevoTrabajo;

            if ("Impresión 3D".equals(tipo)) {
                String material = cbMaterial3D.getValue();
                int gramos = leerEntero(spGramos, "Gramos");
                int horas = leerEntero(spHoras3D, "Horas");

                Impresion3D imp = new Impresion3D(codigo, fechaHoy, "RECIBIDO", descripcion, material, gramos, horas);
                imp.setDescripcion(descripcion);
                imp.setMaterial3D(material);
                imp.setGramos(gramos);
                imp.setHoras(horas);
                imp.setCliente(cliente);
                nuevoTrabajo = imp;
            } else {
                String material = cbMaterialLaser.getValue();
                int superficie = leerEntero(spSuperficie, "Superficie");
                int minutos = leerEntero(spMinutosLaser, "Minutos");

                CorteLaser laser = new CorteLaser(codigo, fechaHoy, "RECIBIDO", descripcion, material, superficie, minutos);
                laser.setDescripcion(descripcion);
                laser.setMaterial(material);
                laser.setSuperficie(superficie);
                laser.setMinutos(minutos);
                laser.setCliente(cliente);
                nuevoTrabajo = laser;
            }

            boolean guardado = trabajoRepo.agregarTrabajo(nuevoTrabajo);
            if (guardado) {
                listaTrabajos.add(nuevoTrabajo);
                onLimpiarFormulario();
                actualizarContadores();
                lblMensaje.setText("Trabajo registrado: " + codigo);
            } else {
                mostrarAlerta(Alert.AlertType.ERROR, "Error al guardar",
                        "No se pudo guardar el trabajo en la base de datos.");
            }
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Dato inválido", e.getMessage());
        } catch (IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", e.getMessage());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", e.getMessage());
        }
    }

    @FXML
    private void onAvanzarEstado() {
        TrabajoFabricacion seleccionado = tablaTrabajos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            lblMensaje.setText("Selecciona un trabajo en la tabla para avanzar su estado.");
            return;
        }

        // Regla R3: validar capacidad máxima antes de pasar a EN_FABRICACION
        if ("RECIBIDO".equals(seleccionado.getEstado())) {
            if (seleccionado instanceof Impresion3D && contarActivos3D() >= MAX_ACTIVOS_3D) {
                mostrarAlerta(Alert.AlertType.WARNING, "Capacidad llena",
                        "Ya hay " + MAX_ACTIVOS_3D + " impresiones 3D en fabricación.");
                return;
            }
            if (seleccionado instanceof CorteLaser && contarActivosLaser() >= MAX_ACTIVOS_LASER) {
                mostrarAlerta(Alert.AlertType.WARNING, "Capacidad llena",
                        "Ya hay " + MAX_ACTIVOS_LASER + " cortes láser en fabricación.");
                return;
            }
        }

        if (seleccionado instanceof Procesable) {
            String estadoAnterior = seleccionado.getEstado();
            Procesable proc = (Procesable) seleccionado;
            boolean avanzo = proc.avanzarEstado();

            if (!avanzo) {
                lblMensaje.setText("El trabajo " + seleccionado.getId_unico() + " ya fue entregado.");
                return;
            }

            try {
                boolean actualizado = trabajoRepo.modificarTrabajo(seleccionado);
                if (actualizado) {
                    tablaTrabajos.refresh();
                    actualizarContadores();
                    lblMensaje.setText("Trabajo " + seleccionado.getId_unico() + " pasó a " + seleccionado.getEstado());
                } else {
                    seleccionado.setEstado(estadoAnterior);
                    mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo actualizar el estado en la BD.");
                }
            } catch (SQLException e) {
                seleccionado.setEstado(estadoAnterior);
                mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", e.getMessage());
            }
        }
    }

    @FXML
    private void onEliminarTrabajo() {
        TrabajoFabricacion seleccionado = tablaTrabajos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            lblMensaje.setText("Selecciona un trabajo en la tabla para eliminar.");
            return;
        }

        try {
            boolean eliminado = trabajoRepo.eliminarTrabajo(seleccionado.getId_unico());
            if (eliminado) {
                listaTrabajos.remove(seleccionado);
                actualizarContadores();
                lblMensaje.setText("Trabajo eliminado: " + seleccionado.getId_unico());
            } else {
                mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo eliminar el trabajo en la BD.");
            }
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", e.getMessage());
        }
    }

    @FXML
    private void onLimpiarFormulario() {
        txtDescripcion.clear();
        spGramos.getValueFactory().setValue(50);
        spHoras3D.getValueFactory().setValue(2);
        spSuperficie.getValueFactory().setValue(100);
        spMinutosLaser.getValueFactory().setValue(15);
        actualizarPrecioEstimado();
    }

    private void cambiarPanelTipo(String tipo) {
        boolean es3D = "Impresión 3D".equals(tipo);
        panel3D.setVisible(es3D);
        panel3D.setManaged(es3D);
        panelLaser.setVisible(!es3D);
        panelLaser.setManaged(!es3D);
    }

    private void actualizarPrecioEstimado() {
        String tipo = cbTipoTrabajo.getValue();
        int precio;

        if ("Impresión 3D".equals(tipo)) {
            int gramos = spGramos.getValue();
            int horas = spHoras3D.getValue();
            precio = (gramos * 20) + (horas * 1500);
        } else {
            int superficie = spSuperficie.getValue();
            int minutos = spMinutosLaser.getValue();
            precio = (superficie * 3) + (minutos * 120);
        }

        lblPrecioEstimado.setText("$" + precio);
    }

    private void actualizarContadores() {
        lblCapacidad3D.setText("3D activos: " + contarActivos3D() + " / " + MAX_ACTIVOS_3D);
        lblCapacidadLaser.setText("Láser activos: " + contarActivosLaser() + " / " + MAX_ACTIVOS_LASER);
    }

    private int contarActivos3D() {
        int contador = 0;
        for (TrabajoFabricacion t : listaTrabajos) {
            if (t instanceof Impresion3D && "EN_FABRICACION".equals(t.getEstado())) {
                contador++;
            }
        }
        return contador;
    }

    private int contarActivosLaser() {
        int contador = 0;
        for (TrabajoFabricacion t : listaTrabajos) {
            if (t instanceof CorteLaser && "EN_FABRICACION".equals(t.getEstado())) {
                contador++;
            }
        }
        return contador;
    }

    private int contarTrabajosDeCliente(Cliente cliente) {
        int contador = 0;
        for (TrabajoFabricacion t : listaTrabajos) {
            if (t.getCliente() != null && t.getCliente().getId_cliente() == cliente.getId_cliente()) {
                contador++;
            }
        }
        return contador;
    }

    private void seleccionarClientePorCorreo(String correo) {
        for (Cliente c : listaClientes) {
            if (c.getCorreo().equalsIgnoreCase(correo)) {
                cbCliente.setValue(c);
                return;
            }
        }
    }

    // Genera el formato exigido por TrabajoFabricacion: ML-AAAAMMDD-NNN (15 caracteres)
    private String generarCodigoUnico() {
        SimpleDateFormat formato = new SimpleDateFormat("yyyyMMdd");
        String prefijo = "ML-" + formato.format(new Date()) + "-";
        int maxCorrelativo = 0;

        for (TrabajoFabricacion t : listaTrabajos) {
            String id = t.getId_unico();
            if (id != null && id.startsWith(prefijo) && id.length() == 15) {
                try {
                    int num = Integer.parseInt(id.substring(12));
                    if (num > maxCorrelativo) {
                        maxCorrelativo = num;
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        }

        return String.format("%s%03d", prefijo, maxCorrelativo + 1);
    }

    private int leerEntero(Spinner<Integer> spinner, String nombreCampo) {
        String texto = spinner.getEditor().getText();
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new NumberFormatException("El campo " + nombreCampo + " debe ser un número entero.");
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}