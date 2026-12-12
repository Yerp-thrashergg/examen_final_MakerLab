package cl.duoc.makerlab.model;

import java.util.Date;

public class CorteLaser extends TrabajoFabricacion implements Procesable {

    private String material;
    private int superficie;
    private int minutos;

    // Constructor vacio:
    public CorteLaser() {}

    // Constructor con datos:
    public CorteLaser(
        String id_unico,
        Date fecha_solicitud,
        String estado,
        String descripcion,
        String material,
        int superficie,
        int minutos)
    {
        super(id_unico, fecha_solicitud, estado, descripcion);
        this.material = material;
        this.superficie = superficie;
        this.minutos = minutos;
    }

    // Getter:
    public String getMaterial() {
        return material;
    }
    public int getSuperficie() {
        return superficie;
    }
    public int getMinutos() {
        return minutos;
    }

    // Setter:
    public void setMaterial(String material) {
        if (material == null || material.trim().equals("")) {
            throw new IllegalArgumentException("El material no puede estar vacío");
        }
        String materialLimpio = material.trim().toUpperCase();
        if (materialLimpio.equalsIgnoreCase("acrílico") || materialLimpio.equalsIgnoreCase("madera") || materialLimpio.equalsIgnoreCase("cartón")) {
            this.material = materialLimpio;
        } else {
            throw new IllegalArgumentException("El material debe ser acrílico, madera o cartón");
        }
    } // RDN No puede estar vacio y debe ser igual a madera, acrílico y cartón

    public void setSuperficie(int superficie) {
        if  (superficie > 0 && superficie <= 10000) {this.superficie = superficie;}
        else {throw new IllegalArgumentException("La superficie debe ser entre 1 y 10000 cm²");}
    } // RDN La superficie debe de estar entre 1 y 10000

    public void setMinutos(int minutos) {
        if (minutos < 1 || minutos > 600) {
            throw new IllegalArgumentException("Debe de estar entre 1 y 600 minutos");
        }
        this.minutos = minutos;
    } // RDN Debe de estar entre 1 y 600 minutos

    // toString:
    @Override
    public String toString() {
        return super.toString() +"CorteLaser{" +
                "material='" + material + '\'' +
                ", superficie=" + superficie +
                ", minutos=" + minutos +
                '}';
    }

    // Calculo acorde al mercado:
    @Override
    public double calcularCosto() {
        return (superficie * 3) + (minutos * 120);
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
