package Dominio;

public class Producto {
    private static Integer idProducto = 0;
    private String nombre;
    private double precio;

    public String toString() {
        return "Nombre: " + nombre + "\nPrecio: " + precio;
    }

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
        idProducto++;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
