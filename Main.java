import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Proyecto de práctica de DAM: Streams, records y lambdas en Java 21.
 * Analiza un pequeño inventario de productos con operaciones funcionales.
 */
public class Main {

    record Producto(String nombre, String categoria, double precio, int stock) {
        double valorEnStock() {
            return precio * stock;
        }
    }

    public static void main(String[] args) {
        List<Producto> inventario = List.of(
                new Producto("Teclado mecánico", "Periféricos", 59.99, 12),
                new Producto("Ratón inalámbrico", "Periféricos", 24.50, 30),
                new Producto("Monitor 24 pulgadas", "Pantallas", 149.00, 5),
                new Producto("Portátil 14 pulgadas", "Ordenadores", 749.00, 3),
                new Producto("Disco SSD 1TB", "Almacenamiento", 89.95, 0),
                new Producto("Memoria RAM 16GB", "Componentes", 64.99, 18),
                new Producto("Auriculares", "Periféricos", 39.99, 0)
        );

        // 1. Productos disponibles ordenados por precio
        System.out.println("== Disponibles por precio ==");
        inventario.stream()
                .filter(p -> p.stock() > 0)
                .sorted(Comparator.comparingDouble(Producto::precio))
                .forEach(p -> System.out.printf("%s - %.2f EUR (stock: %d)%n",
                        p.nombre(), p.precio(), p.stock()));

        // 2. Número de productos por categoría
        Map<String, Long> porCategoria = inventario.stream()
                .collect(Collectors.groupingBy(Producto::categoria, Collectors.counting()));
        System.out.println("\n== Productos por categoría ==");
        porCategoria.forEach((categoria, total) ->
                System.out.println(categoria + ": " + total));

        // 3. Precio medio y producto más caro
        double precioMedio = inventario.stream()
                .mapToDouble(Producto::precio)
                .average()
                .orElse(0);
        inventario.stream()
                .max(Comparator.comparingDouble(Producto::precio))
                .ifPresent(p -> System.out.printf(
                        "\nPrecio medio: %.2f EUR | Más caro: %s (%.2f EUR)%n",
                        precioMedio, p.nombre(), p.precio()));

        // 4. Valor total del inventario y productos sin stock
        double valorTotal = inventario.stream()
                .mapToDouble(Producto::valorEnStock)
                .sum();
        String sinStock = inventario.stream()
                .filter(p -> p.stock() == 0)
                .map(p -> p.nombre().toUpperCase())
                .collect(Collectors.joining(", "));
        System.out.printf("Valor total en stock: %.2f EUR%n", valorTotal);
        System.out.println("Sin stock: " + sinStock);
    }
}
