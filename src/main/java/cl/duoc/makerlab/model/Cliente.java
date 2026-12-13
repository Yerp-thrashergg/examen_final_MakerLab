package cl.duoc.makerlab.model;

public class Cliente {
    private String id_cliente;
    private String nombreCompleto;
    private String correo;
    private String telefono;

    // Constructor vacio:
    public Cliente() {}

    // Constructor con datos:
    public Cliente(
            String id_cliente,
            String nombreCompleto,
            String correo,
            String telefono)
    {
        this.id_cliente = id_cliente;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.telefono = telefono;
    }

    // Getter:
    public String getId_cliente() {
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
    public void setId_cliente(String id_cliente) {
        if (id_cliente == null || id_cliente.trim().equals("")) {
            throw new IllegalArgumentException("El RUT no puede estar vacío");
        }
        String rut = id_cliente.trim().replace(".", "").toUpperCase();
        if (rut.length() < 9 || rut.length() > 10 || rut.charAt(rut.length() - 2) != '-') {
            throw new IllegalArgumentException("El RUT debe tener el formato 12345678-9");
        }
        String cuerpo = rut.substring(0, rut.length() - 2);
        for (int i = 0; i < cuerpo.length(); i++) {
            if (!Character.isDigit(cuerpo.charAt(i))) {
                throw new IllegalArgumentException("El RUT solo debe tener números antes del guion");
            }
        }
        char dv = rut.charAt(rut.length() - 1);
        if (!Character.isDigit(dv) && dv != 'K') {
            throw new IllegalArgumentException("El dígito verificador debe ser un número o K");
        }

        this.id_cliente = rut;
    } // RDN formato 12345678-9, sin puntos; el dígito verificador es número o K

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