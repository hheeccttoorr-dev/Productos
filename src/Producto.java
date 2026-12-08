// EJERCICIO 14: clase padre Producto
public class Producto {

    private String nombre;
    private double precio;
    private int cantidad;

    // Constructor: no permite precio ni cantidad negativos
    public Producto(String nombre, double precio, int cantidad) {
        if (precio < 0 || cantidad < 0) {
            throw new IllegalArgumentException("El precio y la cantidad no pueden ser negativos");
        }
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Precio por cantidad
    public double calcularValorTotal() {
        return precio * cantidad;
    }

    public void mostrarInformacion() {
        System.out.println("Producto: " + nombre + ", precio: " + precio + ", cantidad: " + cantidad
                + ", valor total: " + calcularValorTotal());
    }
}
