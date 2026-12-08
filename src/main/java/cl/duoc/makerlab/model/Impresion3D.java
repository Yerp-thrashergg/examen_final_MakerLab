package cl.duoc.makerlab.model;

import java.util.Date;

public class Impresion3D extends TrabajoFabricacion {
    private String material;
    private int gramos;
    private int horas;


    // Constructor vacio:
    public Impresion3D() {}

    // Constructor con datos:
    public Impresion3D(String id_unico, Date fecha_solicitud, String estado, String descripcion, String material, int gramos, int horas) {
        super(id_unico, fecha_solicitud, estado, descripcion);
        this.material = material;
        this.gramos = gramos;
        this.horas = horas;
    }

    // Getter:
    public String getMaterial() {
        return material;
    }
    public int getGramos() {
        return gramos;
    }
    public int getHoras() {
        return horas;
    }

    // Setter:
    public void setMaterial(String material) {
        this.material = material;
    }
    public void setGramos(int gramos) {
        this.gramos = gramos;
    }
    public void setHoras(int horas) {
        this.horas = horas;
    }

    // toString:
    @Override
    public String toString() {
        return super.toString()+ "Impresion3D{" +
                "material='" + material + '\'' +
                ", gramos=" + gramos +
                ", horas=" + horas +
                '}';
    }
}
