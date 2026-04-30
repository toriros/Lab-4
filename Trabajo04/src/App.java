import Dominio.Ordenes;
import Dominio.Producto;

public class App {
    public static void main(String[] args) throws Exception {
        Producto producto1 = new Producto("Zapatilla", 150);
        Producto producto2 = new Producto("Campera", 120);
        Producto producto3 = new Producto("Gorra", 100);
        Producto producto4 = new Producto("Pantalon", 80);
        Producto producto5 = new Producto("Guantes", 15);
        Producto producto6 = new Producto("Medias", 12);
        Producto producto7 = new Producto("Musculosa", 100);
        Producto producto8 = new Producto("Short", 80);
        Producto producto9 = new Producto("Camisa", 100);
        Producto producto10 = new Producto("Piluso", 20);
        Producto producto11 = new Producto("Pantalon de vestir", 80);

        Ordenes orden = new Ordenes();
        orden.agregarProductos(producto1);
        orden.agregarProductos(producto2);
        orden.agregarProductos(producto3);
        orden.agregarProductos(producto4);
        orden.agregarProductos(producto5);
        orden.agregarProductos(producto6);
        orden.agregarProductos(producto7);
        orden.agregarProductos(producto8);
        orden.agregarProductos(producto9);
        orden.agregarProductos(producto10);
        orden.agregarProductos(producto11);

        orden.mostrarOrden();

        System.out.println("Total: $" + orden.total());
    }
}