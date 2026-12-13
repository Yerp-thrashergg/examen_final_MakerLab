package cl.duoc.makerlab.model;

import java.util.Date;

public abstract class TrabajoFabricacion {
    protected String id_unico;
    protected Date  fecha_solicitud;
    protected String estado;
    protected String descripcion;
    protected Cliente cliente;


    // Constructor vacio:
    public TrabajoFabricacion() {}

    // Constructor con datos:
    public TrabajoFabricacion(
            String id_unico,
            Date fecha_solicitud,
            String estado,
            String descripcion
    ){
        this.id_unico = id_unico;
        this.fecha_solicitud = fecha_solicitud;
        this.estado = estado;
        this.descripcion = descripcion;
    }

    // Getter:
    public String getId_unico() {
        return id_unico;
    }

    public Cliente getCliente() {
        return cliente;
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
    // Setter privado: el id_unico se asigna solo al crear el trabajo
    private void setId_unico(String id_unico) {
        if (id_unico == null || id_unico.trim().equals("")) {
            throw new IllegalArgumentException("El id_unico no puede estar vacío");
        }
        if (id_unico.length() != 15 || !id_unico.startsWith("ML-") || id_unico.charAt(11) != '-') {
            throw new IllegalArgumentException("El id_unico debe tener el formato ML-AAAAMMDD-NNN");
        }
        this.id_unico = id_unico;
    } // RDN debe ser de 15 de largo, EJ: ML-20261125-001

    public void setFecha_solicitud(Date fecha_solicitud) {
        this.fecha_solicitud = fecha_solicitud;
    } //RDN no definida aún

    public void setEstado(String estado) {
        if (estado == null || estado.trim().equals("")) {
            throw new IllegalArgumentException("El estado no puede estar vacío");
        }
        if (estado.equals("RECIBIDO") || estado.equals("EN_FABRICACION") || estado.equals("FINALIZADO") || estado.equals("ENTREGADO")) {
            this.estado = estado;
        } else {
            throw new IllegalArgumentException("El estado no es válido");
        }
    } // RDN No puede estar vacio y debe ser igual a RECIBIDO, EN_FABRICACION, FINALIZADO y ENTREGADO.

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía.");
        }
        this.descripcion = descripcion;
    }  // RDN no puede estar vacia.

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Debe seleccionar un cliente.");
        }
        this.cliente = cliente;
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

    // Metodo abstracto:
    public abstract double calcularCosto();

}
