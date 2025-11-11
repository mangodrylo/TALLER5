package co.edu.uniquindio.preparcial3.Model;

public class Producto {
    private String descripcion;
    private String id;
    private double precio;

    public Producto(String descripcion, String id, double precio) {
        this.descripcion = descripcion;
        this.id = id;
        this.precio = precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return descripcion;
    }

}
