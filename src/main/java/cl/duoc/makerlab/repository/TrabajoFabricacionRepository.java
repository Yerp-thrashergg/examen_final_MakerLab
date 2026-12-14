package cl.duoc.makerlab.repository;

import cl.duoc.makerlab.model.Cliente;
import cl.duoc.makerlab.model.CorteLaser;
import cl.duoc.makerlab.model.Impresion3D;
import cl.duoc.makerlab.model.TrabajoFabricacion;
import cl.duoc.makerlab.utils.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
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
            coneLocal = new Conexion().getCone();
            String sql = "INSERT INTO trabajo (id_unico, fecha_solicitud, estado, descripcion, id_cliente, tipo_trabajo, material3D, gramos, horas, material, superficie, minutos) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, trabajo.getId_unico());
            ps.setDate(2, new java.sql.Date(trabajo.getFecha_solicitud().getTime()));
            ps.setString(3, trabajo.getEstado());
            ps.setString(4, trabajo.getDescripcion());
            ps.setInt(5, trabajo.getCliente().getId_cliente());

            if (trabajo instanceof Impresion3D imp) {
                ps.setString(6, "IMPRESION_3D");
                ps.setString(7, imp.getMaterial3D());
                ps.setInt(8, imp.getGramos());
                ps.setInt(9, imp.getHoras());
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.INTEGER);
            } else if (trabajo instanceof CorteLaser corte) {
                ps.setString(6, "CORTE_LASER");
                ps.setNull(7, Types.VARCHAR);
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.INTEGER);
                ps.setString(10, corte.getMaterial());
                ps.setInt(11, corte.getSuperficie());
                ps.setInt(12, corte.getMinutos());
            }

            int res = ps.executeUpdate();
            if (res == 1) {
                creado = true;
            }
        } catch (Exception ex) {
            System.err.println("Error al agregar trabajo: " + ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return creado;
    } // Listo

    // Read:
    // Ver todos los Trabajos:
    public ArrayList<TrabajoFabricacion> verTrabajos() throws SQLException {
        ArrayList<TrabajoFabricacion> trabajos = new ArrayList<>();
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT t.id_unico, t.fecha_solicitud, t.estado, t.descripcion, t.tipo_trabajo, " +
                    "t.material3D, t.gramos, t.horas, t.material, t.superficie, t.minutos, " +
                    "c.id_cliente, c.nombreCompleto, c.correo, c.telefono " +
                    "FROM trabajo t INNER JOIN cliente c ON t.id_cliente = c.id_cliente";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Cliente c = new Cliente(
                        rs.getInt(12),
                        rs.getString(13),
                        rs.getString(15),
                        rs.getString(14)
                );

                String tipo = rs.getString(5);
                TrabajoFabricacion t = null;

                if ("IMPRESION_3D".equals(tipo)) {
                    t = new Impresion3D(
                            rs.getString(1),
                            rs.getDate(2),
                            rs.getString(3),
                            rs.getString(4),
                            rs.getString(6),
                            rs.getInt(7),
                            rs.getInt(8)
                    );
                } else if ("CORTE_LASER".equals(tipo)) {
                    t = new CorteLaser(
                            rs.getString(1),
                            rs.getDate(2),
                            rs.getString(3),
                            rs.getString(4),
                            rs.getString(9),
                            rs.getInt(10),
                            rs.getInt(11)
                    );
                }

                if (t != null) {
                    t.setCliente(c);
                    trabajos.add(t);
                }
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return trabajos;
    } // Listo

    // Ver trabajo:
    public TrabajoFabricacion buscarTrabajo(String idUnico) throws SQLException {
        TrabajoFabricacion trabajo = null;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT t.id_unico, t.fecha_solicitud, t.estado, t.descripcion, t.tipo_trabajo, " +
                    "t.material3D, t.gramos, t.horas, t.material, t.superficie, t.minutos, " +
                    "c.id_cliente, c.nombreCompleto, c.correo, c.telefono " +
                    "FROM trabajo t INNER JOIN cliente c ON t.id_cliente = c.id_cliente " +
                    "WHERE t.id_unico = ?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, idUnico);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Cliente c = new Cliente(
                        rs.getInt(12),
                        rs.getString(13),
                        rs.getString(15),
                        rs.getString(14)
                );

                String tipo = rs.getString(5);

                if ("IMPRESION_3D".equals(tipo)) {
                    trabajo = new Impresion3D(
                            rs.getString(1),
                            rs.getDate(2),
                            rs.getString(3),
                            rs.getString(4),
                            rs.getString(6),
                            rs.getInt(7),
                            rs.getInt(8)
                    );
                } else if ("CORTE_LASER".equals(tipo)) {
                    trabajo = new CorteLaser(
                            rs.getString(1),
                            rs.getDate(2),
                            rs.getString(3),
                            rs.getString(4),
                            rs.getString(9),
                            rs.getInt(10),
                            rs.getInt(11)
                    );
                }

                if (trabajo != null) {
                    trabajo.setCliente(c);
                }
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return trabajo;
    } // Listo

    // Update:
    public boolean modificarTrabajo(TrabajoFabricacion trabajo) throws SQLException {
        boolean modificado = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "UPDATE trabajo SET fecha_solicitud = ?, estado = ?, descripcion = ?, id_cliente = ?, " +
                    "tipo_trabajo = ?, material3D = ?, gramos = ?, horas = ?, material = ?, superficie = ?, minutos = ? " +
                    "WHERE id_unico = ?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setDate(1, new java.sql.Date(trabajo.getFecha_solicitud().getTime()));
            ps.setString(2, trabajo.getEstado());
            ps.setString(3, trabajo.getDescripcion());
            ps.setInt(4, trabajo.getCliente().getId_cliente());

            if (trabajo instanceof Impresion3D) {
                Impresion3D imp = (Impresion3D) trabajo;
                ps.setString(5, "IMPRESION_3D");
                ps.setString(6, imp.getMaterial3D());
                ps.setInt(7, imp.getGramos());
                ps.setInt(8, imp.getHoras());
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.INTEGER);
            } else if (trabajo instanceof CorteLaser) {
                CorteLaser corte = (CorteLaser) trabajo;
                ps.setString(5, "CORTE_LASER");
                ps.setNull(6, Types.VARCHAR);
                ps.setNull(7, Types.INTEGER);
                ps.setNull(8, Types.INTEGER);
                ps.setString(9, corte.getMaterial());
                ps.setInt(10, corte.getSuperficie());
                ps.setInt(11, corte.getMinutos());
            }

            ps.setString(12, trabajo.getId_unico());

            int res = ps.executeUpdate();
            if (res == 1) {
                modificado = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return modificado;
    } // Listo

    // Delete:
    public boolean eliminarTrabajo(String idUnico) throws SQLException {
        boolean eliminado = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "DELETE FROM trabajo WHERE id_unico = ?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, idUnico);
            int res = ps.executeUpdate();
            if (res == 1) {
                eliminado = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return eliminado;
    } // Listo
}