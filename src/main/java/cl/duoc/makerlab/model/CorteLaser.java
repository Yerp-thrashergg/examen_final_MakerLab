package cl.duoc.makerlab.model;

import java.util.Date;

public class CorteLaser extends TrabajoFabricacion {

    private String material;
    private int superficie;
    private int minutos;

    // Constructor vacio:
    public CorteLaser() {}

    // Constructor con datos:
    public CorteLaser(String id_unico, Date fecha_solicitud, String estado, String descripcion, String material, int superficie, int minutos) {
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
        this.material = material;
    }
    public void setSuperficie(int superficie) {
        this.superficie = superficie;
    }
    public void setMinutos(int minutos) {
        this.minutos = minutos;
    }

    // toString:

    @Override
    public String toString() {
        return super.toString() +"CorteLaser{" +
                "material='" + material + '\'' +
                ", superficie=" + superficie +
                ", minutos=" + minutos +
                '}';
    }
}
