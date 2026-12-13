package cl.duoc.makerlab.controller;

import cl.duoc.makerlab.model.Cliente;
import cl.duoc.makerlab.repository.ClienteRepository;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.SQLException;

public class ClienteController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtCorreo;
    @FXML private TextField txtTelefono;
    @FXML private Label lblError;

    private ClienteRepository clienteRepo;
    private Cliente clienteCreado;

    public void setClienteRepo(ClienteRepository clienteRepo) {
        this.clienteRepo = clienteRepo;
    }

    public Cliente getClienteCreado() {
        return clienteCreado;
    }

    @FXML
    private void onGuardar() {
        lblError.setText("");

        try {
            // El constructor de Cliente valida nombre, correo y teléfono (9 dígitos)
            Cliente nuevo = new Cliente(
                    0,
                    txtNombre.getText(),
                    txtCorreo.getText(),
                    txtTelefono.getText()
            );

            boolean guardado = clienteRepo.crearCliente(nuevo);
            if (guardado) {
                clienteCreado = nuevo;
                cerrarVentana();
            } else {
                lblError.setText("No se pudo guardar el cliente en la base de datos.");
            }
        } catch (IllegalArgumentException e) {
            lblError.setText(e.getMessage());
        } catch (SQLException e) {
            lblError.setText("Error de base de datos: " + e.getMessage());
        }
    }

    @FXML
    private void onCancelar() {
        clienteCreado = null;
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtNombre.getScene().getWindow();
        stage.close();
    }
}