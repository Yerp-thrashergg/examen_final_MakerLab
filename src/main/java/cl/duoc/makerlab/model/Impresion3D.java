package cl.duoc.makerlab.model;

import java.util.Date;

public class Impresion3D extends TrabajoFabricacion implements Procesable {
    private String material3D;
    private int gramos;
    private int horas;


    // Constructor vacio:
    public Impresion3D() {}

    // Constructor con datos:
    public Impresion3D(String id_unico, Date fecha_solicitud, String estado, String descripcion, String material3D, int gramos, int horas) {
        super(id_unico, fecha_solicitud, estado, descripcion);
        this.material3D = material3D;
        this.gramos = gramos;
        this.horas = horas;
    }

    // Getter:
    public String getMaterial3D() {
        return material3D;
    }
    public int getGramos() {
        return gramos;
    }
    public int getHoras() {
        return horas;
    }

    // Setter:
    public void setMaterial3D(String material3D) {
        if (material3D == null || material3D.trim().equals("")) {
            throw new IllegalArgumentException("El material 3D no puede estar vacío");
        }
        String materialLimpio = material3D.trim().toUpperCase();
        if (materialLimpio.equalsIgnoreCase("PLA") || materialLimpio.equalsIgnoreCase("ABS") || materialLimpio.equalsIgnoreCase("PETG")) {
            this.material3D = materialLimpio;
        } else {
            throw new IllegalArgumentException("El material debe ser PLA, ABS o PETG");
        }
    } // RDN No puede estar vacio y debe ser igual a PLA, ABS y PETG

    public void setGramos(int gramos) {
        if (gramos < 1 || gramos > 1000) {
            throw new IllegalArgumentException("los gramos debe estar entre 1 y 1000");
        }
        this.gramos = gramos;
    } // RDN Debe de estar entre 1 y 1000

    public void setHoras(int horas) {
        if (horas < 1 || horas > 48) {
            throw  new IllegalArgumentException("Las horas deben estar entre 1 y 48");
        }
        this.horas = horas;
    } // RDN Las horas deben estar entre 1 y 48

    // toString:
    @Override
    public String toString() {
        return super.toString()+ "Impresion3D{" +
                "material3D='" + material3D + '\'' +
                ", gramos=" + gramos +
                ", horas=" + horas +
                '}';
    }

    // Calculo acorde al mercado:
    @Override
    public double calcularCosto() {
        return (gramos * 20) + (horas * 1500);
    }

    // Metodo de la interface:
    @Override
    public boolean avanzarEstado() {
        if (getEstado().equals("RECIBIDO")) {
            setEstado("EN_FABRICACION");
            return true;
        }
        if (getEstado().equals("EN_FABRICACION")) {
            setEstado("FINALIZADO");
            return true;
        }
        if (getEstado().equals("FINALIZADO")) {
            setEstado("ENTREGADO");
            return true;
        }
        return false;
    }
}
