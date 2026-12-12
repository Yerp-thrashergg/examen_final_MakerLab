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
    public boolean crearCliente() throws SQLException {
        boolean creado = false;
        try{}catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally{coneLocal.close();}
        return creado;
    }

    // Read:
        // Ver todos los clientes:
        public ArrayList<Cliente> verClientes() throws SQLException {
            ArrayList<Cliente> clientes = new ArrayList<>();
            try{}catch (Exception ex){
                System.err.println(ex.getMessage());
            }finally{
                coneLocal.close();
            }
            return clientes;
        }

        // Ver cliente:
        public Cliente verCliente() throws SQLException {
        Cliente c = new Cliente();
        try{}catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally{coneLocal.close();}
        return c;
        }

    // Update:
    public boolean modificarCiente() throws SQLException {
        boolean modificado = false;
        try{}catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally{coneLocal.close();}
        return modificado;
    }

    // Delete:
    public boolean eliminarCliente() throws SQLException {
        boolean eliminado = false;
        try{}catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally{coneLocal.close();}
        return eliminado;
    }

}
