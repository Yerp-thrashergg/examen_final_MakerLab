package cl.duoc.makerlab.model;

import java.util.Date;

public abstract class TrabajoFabricacion {
    protected String id_unico;
    protected Date  fecha_solicitud;
    protected String estado;
    protected String descripcion;


    // Constructor vacio:
    public TrabajoFabricacion() {}

    // Constructor con datos:
    public TrabajoFabricacion(String id_unico, Date fecha_solicitud, String estado, String descripcion) {
        this.id_unico = id_unico;
        this.fecha_solicitud = fecha_solicitud;
        this.estado = estado;
        this.descripcion = descripcion;
    }

    // Getter:
    public String getId_unico() {
        return id_unico;
    }
    public Date getFecha_solicitud() {
        return fecha_solicitud;
    }
    public String getEstado() {
        return estado;
    }
    public String getDescripcion() {
        return descripcion;
    }

    // Setter:
    public void setId_unico(String id_unico) {
        this.id_unico = id_unico;
    }
    public void setFecha_solicitud(Date fecha_solicitud) {
        this.fecha_solicitud = fecha_solicitud;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    // toString:
    @Override
    public String toString() {
        return "TrabajoFabricacion{" +
                "id_unico='" + id_unico + '\'' +
                ", fecha_solicitud=" + fecha_solicitud +
                ", estado='" + estado + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}
