package cl.duoc.makerlab.repository;

import cl.duoc.makerlab.model.Cliente;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClienteRepository {
    private Connection coneLocal;

    // Constructor vacio:
    public ClienteRepository() {}

    // CRUD

    // Create:
    public boolean crearCliente(Cliente cliente) throws SQLException {
        boolean creado = false;
        try {
            // Pendiente implementacion DAO / BD
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return creado;
    }

    // Read:
    // Ver todos los clientes:
    public ArrayList<Cliente> verClientes() throws SQLException {
        ArrayList<Cliente> clientes = new ArrayList<>();
        try {
            // Pendiente implementacion DAO / BD
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return clientes;
    }

    // Ver cliente:
    public Cliente verCliente(int idCliente) throws SQLException {
        Cliente c = new Cliente();
        try {
            // Pendiente implementacion DAO / BD
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return c;
    }

    // Update:
    public boolean modificarCiente(Cliente cliente) throws SQLException {
        boolean modificado = false;
        try {
            // Pendiente implementacion DAO / BD
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return modificado;
    }

    // Delete:
    public boolean eliminarCliente(int idCliente) throws SQLException {
        boolean eliminado = false;
        try {
            // Pendiente implementacion DAO / BD
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return eliminado;
    }
}