
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class Inventory {

    public static void main(String[] args) {
        inventarioApp(new ArrayList<Producto>());
    }

    public static void inventarioApp(List<Producto> inventario) {
        Scanner sc = new Scanner(System.in);
        String menu;

        outer: while (true) {
            System.out.println("Bienvenido a su inventario\n1. Agregar producto\n2. Mostrar inventario\n3. Buscar producto\n4. Salir");
            menu = sc.nextLine();

            switch (menu) {
                case "1":
                    añadirProductos(sc, inventario);
                    break;
                case "2":
                    leerInventario(inventario);
                    break;
                case "3":
                    buscarProducto(sc, inventario);
                    break;
                case "4":
                    break outer;
                default:
                    System.out.println("Opción no válida");
                    break;
            }
        }  
    }

    public static Producto leerProducto(Scanner sc) {

        System.out.println("Añada el nombre del producto: ");
            String nombreProducto = sc.nextLine();

            System.out.println("Añada la cantidad del producto: ");
            Integer cantidadProducto = Integer.parseInt(sc.nextLine());

            System.out.println("Añada el precio del producto.: ");
            Double precioProducto = Double.parseDouble(sc.nextLine());

            return new Producto(nombreProducto, cantidadProducto, precioProducto);
    }

    public static void añadirProductos(Scanner sc, List<Producto> inventario) {
        System.out.println("Cuantos productos desea añadir?"); // Nos pide la cantidad de productos que queremos agregar para el for
        int nProductos = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < nProductos; i++) { // Debido a que i es 0 debera recorrerlo hasta que llegue a la cantidad de nProductos
            Producto p = leerProducto(sc);
            inventario.add(p);
        }
    }

    public static class Producto {
        String nombre;
        Integer cantidad;
        Double precio;

        Producto(String nombre, Integer cantidad, Double precio) {
            this.nombre = nombre;
            this.cantidad = cantidad;
            this.precio = precio;
        }

        public void info() {
            System.out.println("Nombre: %s, Cantidad: %d, Precio: %.2f".formatted(nombre, cantidad, precio));
        }

    }

    public static void leerInventario(List<Producto> inventario) {
        if (inventario.isEmpty()) {
            System.out.println("No hay productos disponibles actualmente");
        } else {
            for (Producto productos : inventario) {
                System.out.println("Nombre: %s, Cantidad: %d, Precio: %.2f".formatted(productos.nombre, productos.cantidad, productos.precio));
            }
        }
    }

    public static void buscarProducto(Scanner sc, List<Producto> inventario) {
        System.out.println("Escriba el nombre del producto que desea buscar");
        var buscadorProducto = sc.nextLine();

        for (Producto buscador : inventario) {
            if (buscadorProducto.equals(buscador.nombre)) {
                System.out.println("Producto encontrado!");
            } else {
                System.out.println("Producto no encontrado");
            }
        } 
    }
}
