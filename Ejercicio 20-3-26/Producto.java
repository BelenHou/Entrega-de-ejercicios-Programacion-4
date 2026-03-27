import java.util.*;

public class Producto {
    private String nombre;
    private double precio;
    private String categoria;

    public Producto(String nombre, double precio, String categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public String getCategoria() { return categoria; }

    @Override
    public String toString() {
        return String.format("%s - $%.2f (%s)", nombre, precio, categoria);
    }

    public static void main(String[] args) {
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto("Laptop", 999.99, "Electrónica"));
        productos.add(new Producto("Mouse", 25.50, "Accesorios"));
        productos.add(new Producto("Teclado", 75.00, "Accesorios"));
        productos.add(new Producto("Monitor", 299.99, "Electrónica"));

        Collections.sort(productos, Comparator.comparing(Producto::getPrecio));
        System.out.println("Ordenado por precio: " + productos);

        Collections.sort(productos, Comparator.comparing(Producto::getNombre).reversed());
        System.out.println("Ordenado por nombre: " + productos);

        Collections.sort(productos, Comparator.comparing(Producto::getCategoria)
                .thenComparing(Producto::getPrecio));
        System.out.println("Ordenado por categoría y precio: " + productos);
    }
}