package cl.duoc.makerlab.repository;

import cl.duoc.makerlab.model.TrabajoFabricacion;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class TrabajoFabricacionRepository {
    private Connection coneLocal;

    // Constructor vacio:
    public TrabajoFabricacionRepository() {}

    // CRUD

    // Create:
    public boolean agregarTrabajo(TrabajoFabricacion trabajo) throws SQLException {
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
    // Ver todos los Trabajos:
    public ArrayList<TrabajoFabricacion> verTrabajos() throws SQLException {
        ArrayList<TrabajoFabricacion> trabajos = new ArrayList<>();
        try {
            // Pendiente implementacion DAO / BD
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return trabajos;
    }

    // Ver trabajo:
    public TrabajoFabricacion buscarTrabajo(String idUnico) throws SQLException {
        TrabajoFabricacion trabajo = null;
        try {
            // Pendiente implementacion DAO / BD
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return trabajo;
    }

    // Update:
    public boolean modificarTrabajo(TrabajoFabricacion trabajo) throws SQLException {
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
    public boolean eliminarTrabajo(String idUnico) throws SQLException {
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