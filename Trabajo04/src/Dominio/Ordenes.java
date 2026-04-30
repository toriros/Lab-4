package Dominio;

public class Ordenes {
    private static Integer idOrden = 0;
    private double total = 0;
    private Producto productos[] = new Producto[10];

    public Ordenes() {
        idOrden++;
    }

    public void agregarProductos(Producto producto) {
        for (Integer i = 0; i < productos.length; i++) {
            if (productos[i] == null) {
                productos[i] = producto;
                total += producto.getPrecio();
                break;
            }
        }
    }

    public void mostrarOrden() {
        for (Integer i = 0; i < productos.length; i++) {
            if (productos[i] != null) {
                System.out.println(productos[i].getNombre() + " $" + productos[i].getPrecio());
            }
        }
    }

    public double total() {
        return total;
    }
}
