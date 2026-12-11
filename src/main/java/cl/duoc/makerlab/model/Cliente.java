package cl.duoc.makerlab.model;

public class Cliente {
    private int id_cliente;
    private String nombreCompleto;
    private String correo;
    private String telefono;

    // Constructor vacio:
    public Cliente() {}

    // Constructor con datos:
    public Cliente(
            int id_cliente,
            String nombreCompleto,
            String correo,
            String telefono)
    {
        setId_cliente(id_cliente);
        setNombreCompleto(nombreCompleto);
        setCorreo(correo);
        setTelefono(telefono);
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
        if (id_cliente < 0) {
            throw new IllegalArgumentException("El id del cliente no puede ser negativo");
        }
        this.id_cliente = id_cliente;
    } // RDN no puede ser negativo (0 = cliente aún no guardado en la BD)

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().equals("")) {
            throw new IllegalArgumentException("El nombre completo no puede estar vacío");
        }
        this.nombreCompleto = nombreCompleto.trim();
    } // RDN no puede estar vacío

    public void setCorreo(String correo) {
        if (correo == null || correo.trim().equals("")) {
            throw new IllegalArgumentException("El correo no puede estar vacío");
        }
        String correoLimpio = correo.trim();
        int arroba = correoLimpio.indexOf("@");
        int punto = correoLimpio.lastIndexOf(".");
        if (correoLimpio.contains(" ") || arroba < 1 || punto < arroba + 2 || punto == correoLimpio.length() - 1) {
            throw new IllegalArgumentException("El correo debe tener un formato válido, ej: nombre@correo.cl");
        }
        this.correo = correoLimpio;
    } // RDN no vacío y con formato nombre@dominio.xx (formato por confirmar)

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().equals("")) {
            throw new IllegalArgumentException("El teléfono no puede estar vacío");
        }
        String telefonoLimpio = telefono.trim();
        if (telefonoLimpio.length() != 9) {
            throw new IllegalArgumentException("El teléfono debe tener 9 dígitos");
        }
        for (int i = 0; i < telefonoLimpio.length(); i++) {
            if (!Character.isDigit(telefonoLimpio.charAt(i))) {
                throw new IllegalArgumentException("El teléfono solo debe contener números");
            }
        }
        this.telefono = telefonoLimpio;
    } // RDN no vacío, solo dígitos y 9 de largo (largo por confirmar)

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