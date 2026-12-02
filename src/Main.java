import java.util.Locale;
import java.util.Scanner;

// Muestra el menú y lee los datos que se ingresan en la consola.
public class Main {
    public static void main(String[] args) {
        // Scanner lee lo que el usuario escribe en la consola.
        Scanner teclado = new Scanner(System.in);
        Inventario inventario = new Inventario();
        int opcion = 0;

        while (opcion != 4) {
            System.out.println("\n--- MENÚ DE INVENTARIO ---");
            System.out.println("\n1. Registrar producto");
            System.out.println("2. Ver inventario");
            System.out.println("3. Cambiar cantidad");
            System.out.println("4. Salir");
            System.out.print("---> ");
            // hasNextLine() comprueba si queda una línea por leer.
            // Si la entrada se termina, break sale del ciclo del menú.
            if (teclado.hasNextLine() == false) {
                break;
            }
            // nextLine() lee la línea completa y leerEntero intenta convertirla a int.
            opcion = leerEntero(teclado.nextLine());
            int totalProductos = inventario.getTotalProductos();

            if ((opcion == 2 || opcion == 3) && totalProductos == 0) {
                System.out.println("ERROR, Primero registra un producto en la opción 1.");
            } else if (opcion == 1) {
                registrar(teclado, inventario);
            } else if (opcion == 2) {
                mostrar(inventario);
            } else if (opcion == 3) {
                cambiarCantidad(teclado, inventario);
            } else if (opcion != 4) {
                System.out.println("ERROR, Debes ingresar una opción del 1 al 4.");
            }

        }
        // close() cierra el Scanner al terminar el programa.
        teclado.close();
    }

    private static void registrar(Scanner teclado, Inventario inventario) {
        String nombre;

        do {
            System.out.print("Nombre: ");
            if (teclado.hasNextLine() == false) {
                return;
            }
            // nextLine() lee el nombre y trim() quita los espacios de los extremos.
            nombre = teclado.nextLine().trim();
            // isEmpty() devuelve true cuando el texto está vacío.
            if (nombre.isEmpty()) {
                System.out.println("ERROR: El nombre es obligatorio.");
            }
        } while (nombre.isEmpty());

        int cantidad;

        do {
            System.out.print("Cantidad: ");
            if (teclado.hasNextLine() == false) {
                return;
            }
            String cantidadTexto = teclado.nextLine().trim();
            cantidad = leerEntero(cantidadTexto);

            if (cantidadTexto.isEmpty()) {
                System.out.println("ERROR La cantidad es obligatoria.");
            } else if (cantidad < 0) {
                System.out.println(" ERROR Ingresa una cantidad entera mayor o igual a cero.");
            }
        } while (cantidad < 0);

        double costo;

        do {
            System.out.print("Precio de compra por unidad: ");
            if (teclado.hasNextLine() == false) {
                return;
            }
            costo = leerCosto(teclado.nextLine().trim());

            if (costo < 0) {
                System.out.println("ERROR Ingresa un precio válido mayor o igual a cero.");
            }
        } while (costo < 0);

        String vencimiento = pedir(teclado, "Vencimiento (Enter si no tiene): ");
        if (vencimiento.isEmpty()) {
            vencimiento = "Sin vencimiento";
        }
        // new Producto crea el objeto con los datos que ya se validaron.
        inventario.registrar(new Producto(nombre, cantidad, costo, vencimiento));
        System.out.println("Producto registrado.");
    }

    private static void mostrar(Inventario inventario) {
        double total = 0;

        // El for recorre los productos desde el índice 0 hasta el último registro.
        for (int i = 0; i < inventario.getTotalProductos(); i++) {
            Producto producto = inventario.getProducto(i);

            System.out.printf("%s | Cantidad: %d | Costo por unidad: $%.2f | Vencimiento: %s%n"+"dias",
                    producto.getNombre(), producto.getCantidad(),
                    producto.getCosto(), producto.getVencimiento());

            total += producto.getCantidad() * producto.getCosto();
        }

        System.out.printf("Valor del inventario: $%.2f%n", total);
    }
    // Muestra los productos numerados y vuelve a pedir el dato si hay un error.
    private static void cambiarCantidad(Scanner teclado, Inventario inventario) {
        int totalProductos = inventario.getTotalProductos();

        for (int i = 0; i < totalProductos; i++) {
            Producto producto = inventario.getProducto(i);
            System.out.println((i + 1) + ". " + producto.getNombre()
                    + " (" + producto.getCantidad() + ")");
        }

        int numero;
        do {
            System.out.print("Número de producto: ");
            if (teclado.hasNextLine() == false) {
                return;
            }

            numero = leerEntero(teclado.nextLine());

            if (numero < 1 || numero > totalProductos) {
                System.out.println("ERROR Ese número de producto no existe.");
            }
        } while (numero < 1 || numero > totalProductos);

        int cantidad;
        do {
            System.out.print("Nueva cantidad total: ");
            if (teclado.hasNextLine() == false) {
                return;
            }

            cantidad = leerEntero(teclado.nextLine());

            if (cantidad < 0) {
                System.out.println("ERROR Ingresa una cantidad entera mayor o igual a cero.");
            }
        } while (cantidad < 0);
        // Restamos 1 al número elegido para obtener la posición del arreglo.
        // setCantidad() guarda la nueva cantidad en el producto elegido.
        inventario.getProducto(numero - 1).setCantidad(cantidad);
        System.out.println("Cantidad actualizada.");
    }

    private static String pedir(Scanner teclado, String mensaje) {
        System.out.print(mensaje);

        if (teclado.hasNextLine()) {
            return teclado.nextLine().trim();
        }
        return "";
    }
    // Usa -1 como señal de error si el texto no contiene un único entero.
    private static int leerEntero(String texto) {
        Scanner dato = new Scanner(texto);
        int valor = -1;
       // hasNextInt() comprueba si el siguiente dato es un entero y nextInt() lo lee.
        if (dato.hasNextInt()) {
            valor = dato.nextInt();
            // hasNext() comprueba si quedaron datos después del número.
            if (dato.hasNext()) {
                valor = -1;
            }
        }

        dato.close();
        return valor;
    }
    // Acepta punto o coma como separador decimal.
    private static double leerCosto(String texto) {
        // replace(',', '.') cambia la coma por punto.
        Scanner dato = new Scanner(texto.replace(',', '.'));
        // Locale.US configura el punto como separador decimal del Scanner.
        dato.useLocale(Locale.US);
        double valor = -1;

        // hasNextDouble() comprueba si hay un número y nextDouble() lo lee.
        if (dato.hasNextDouble()) {
            valor = dato.nextDouble();
            // isFinite() devuelve false para infinito y para NaN.
            if (dato.hasNext() || Double.isFinite(valor) == false) {
                valor = -1;
            }
        }

        dato.close();
        return valor;
    }
}