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
    public boolean agregarTrabajo() throws SQLException {
        boolean creado = false;
        try{}catch(Exception ex){
            System.err.println(ex.getMessage());
        }finally{
            coneLocal.close();
        }
        return creado;
    }

    // Read:
        // Ver todos los Trabajos:
        public ArrayList<TrabajoFabricacion> verTrabajos() throws SQLException {
            ArrayList<TrabajoFabricacion> trabajos = new ArrayList<>();
            try {} catch (Exception ex) {
                System.err.println(ex.getMessage());
            }finally{coneLocal.close();}
            return trabajos;
        }

        // Ver trabajo:
        public TrabajoFabricacion buscarTrabajo(int id) throws SQLException {
            TrabajoFabricacion trabajo = null;
            try{}catch(Exception ex){
                System.err.println(ex.getMessage());
            }finally{coneLocal.close();}
            return trabajo;
        }

    // Update:
    public boolean modificarTrabajo() throws SQLException {
        boolean modificado = false;
        try{}catch(Exception ex){
            System.err.println(ex.getMessage());
        }finally{coneLocal.close();}
        return modificado;
    }

    // Delete:
    public boolean eliminarTrabajo() throws SQLException {
        boolean eliminado = false;
        try{}catch(Exception ex){
            System.err.println(ex.getMessage());
        }finally{coneLocal.close();}
        return eliminado;
    }

}
