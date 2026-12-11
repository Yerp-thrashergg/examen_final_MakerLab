package cl.duoc.makerlab.model;

public class Cliente {
    private int id_cliente;
    private String nombreCompleto;
    private String correo;
    private String telefono;

    // Constructor vacio:
    public Cliente() {}

    // Constructor con datos:
    public Cliente(int id_cliente, String nombreCompleto, String correo, String telefono) {
        this.id_cliente = id_cliente;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.telefono = telefono;
    }

    // Getter:
    public int getId_cliente() {
        return id_cliente;
    }
    public String getNombreCompleto() {
        return nombreCompleto;
    }
    public String getCorreo() {
        return correo;
    }
    public String getTelefono() {
        return telefono;
    }

    // Setter:
    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    // toString:
    @Override
    public String toString() {
        return "Cliente{" +
                "id_cliente=" + id_cliente +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", correo='" + correo + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}
