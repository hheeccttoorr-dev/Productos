import java.time.LocalDate;

// Clase de prueba del ejercicio 14
public class TestProducto {
    public static void main(String[] args) {

        // Creamos un electrónico y un alimento
        Electronico tele = new Electronico("Televisor", 300, 2, 24);
        Alimento yogur = new Alimento("Yogur", 0.5, 10, LocalDate.of(2026, 12, 31));

        tele.mostrarInformacion();
        yogur.mostrarInformacion();

        // Un precio negativo se tiene que rechazar
        try {
            new Producto("Error", -5, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
