package cl.duoc.makerlab.repository;

import cl.duoc.makerlab.model.Cliente;
import cl.duoc.makerlab.utils.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClienteRepository {
    private Connection coneLocal;

    // Constructor vacio:
    public ClienteRepository() {}

    // CRUD

    // Create:
    public boolean crearCliente(Cliente c) throws SQLException {
        boolean creado = false;
        try{
            coneLocal = new Conexion().getCone();
            String sql = "INSERT INTO cliente (id_cliente,nombreCompleto,correo,telefono) VALUES (?,?,?,?)";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1,c.getId_cliente());
            ps.setString(2, c.getNombreCompleto());
            ps.setString(3, c.getCorreo());
            ps.setString(4, c.getTelefono());
            int res = ps.executeUpdate();
            if (res == 1) {
                creado = true;
            }
        }catch (Exception ex){
            System.err.println("Error al crear cliente: " + ex.getMessage());
        }finally{
            coneLocal.close();
        }
        return creado;
    } // Listo

    // Read:
        // Ver todos los clientes:
        public ArrayList<Cliente> verClientes() throws SQLException {
            ArrayList<Cliente> clientes = new ArrayList<>();
            try{
                coneLocal = new Conexion().getCone();
                String sql = "SELECT id_cliente, nombreCompleto, correo, telefono FROM cliente";
                PreparedStatement ps = coneLocal.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    Cliente c = new Cliente(
                            rs.getString("id_cliente"),
                            rs.getString("nombreCompleto"),
                            rs.getString("correo"),
                            rs.getString("telefono")
                    );
                    clientes.add(c);
                }}catch (Exception ex){
                System.err.println(ex.getMessage());
            }finally{
                coneLocal.close();
            }
            return clientes;
        } // Listo

        // Ver cliente:
        public Cliente verCliente(String id_cliente) throws SQLException {
        Cliente c = new Cliente();
        try{
            coneLocal = new Conexion().getCone();
            String sql = "SELECT id_cliente, nombreCompleto, correo, telefono FROM cliente WHERE id_cliente = ?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, id_cliente);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                c.setId_cliente(rs.getString("id_cliente"));
                c.setNombreCompleto(rs.getString("nombreCompleto"));
                c.setCorreo(rs.getString("correo"));
                c.setTelefono(rs.getString("telefono"));
            }}catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally{coneLocal.close();}
        return c;
        } // Listo

    // Update:
    public boolean modificarCiente(Cliente c) throws SQLException {
        boolean modificado = false;
        try{
            coneLocal = new Conexion().getCone();
            String sql = "UPDATE cliente SET nombreCompleto = ?, correo = ?, telefono = ? WHERE id_cliente = ?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(4,c.getId_cliente());
            ps.setString(1, c.getNombreCompleto());
            ps.setString(2, c.getCorreo());
            ps.setString(3, c.getTelefono());
            int res = ps.executeUpdate();
            if (res == 1) {
                modificado = true;
            }}catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally{coneLocal.close();}
        return modificado;
    } // Listo

    // Delete:
    public boolean eliminarCliente(String id) throws SQLException {
        boolean eliminado = false;
        try{
            coneLocal = new Conexion().getCone();
            String sql = "DELETE FROM cliente WHERE id_cliente = ?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1,id);
            int res = ps.executeUpdate();
            if (res == 1) {
                eliminado = true;
            }
        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally{coneLocal.close();}
        return eliminado;
    }  // Listo

}
