import java.util.InputMismatchException;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Driver program: entrada por consola, menu y manejo de excepciones. */
public class Principal {
    private final Scanner scanner;
    private Nave nave;

    private Principal() {
        scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);
    }

    public static void main(String[] args) {
        new Principal().ejecutar();
    }

    private void ejecutar() {
        try {
            System.out.println("MISION DE EXPLORACION ESPACIAL");
            System.out.println("Registre la nave inicial. Use punto para los decimales.");
            nave = leerNave();
            int opcion = 0;
            while (opcion != 13) {
                mostrarMenu();
                try {
                    opcion = leerEntero("Opcion: ");
                    procesarOpcion(opcion);
                } catch (InputMismatchException excepcion) {
                    System.out.println("Error: debe ingresar un numero del tipo solicitado.");
                    if (scanner.hasNextLine()) {
                        scanner.nextLine();
                    }
                } catch (IllegalArgumentException | IllegalStateException
                         | IndexOutOfBoundsException excepcion) {
                    System.out.println("Error: " + excepcion.getMessage());
                }
            }
        } catch (NoSuchElementException excepcion) {
            System.out.println("Fin de la entrada. Se cierra el programa.");
        } finally {
            // La entrada se cierra tanto al salir normalmente como ante una excepcion.
            scanner.close();
        }
    }

    private void mostrarMenu() {
        System.out.println("\n1. Nueva nave");
        System.out.println("2. Instalar modulo");
        System.out.println("3. Consultar modulos");
        System.out.println("4. Consultar un modulo");
        System.out.println("5. Modificar modulo");
        System.out.println("6. Retirar modulo");
        System.out.println("7. Registrar planeta");
        System.out.println("8. Consultar planetas");
        System.out.println("9. Buscar planeta");
        System.out.println("10. Modificar planeta");
        System.out.println("11. Eliminar planeta");
        System.out.println("12. Mostrar reporte de mision");
        System.out.println("13. Salir");
        System.out.println("Las posiciones de los modulos van de 0 a 4.");
    }

    private void procesarOpcion(int opcion) {
        int posicion;
        String codigo;
        switch (opcion) {
            case 1:
                nave = leerNave();
                System.out.println("Nueva nave creada sin modulos ni planetas.");
                break;
            case 2:
                posicion = leerEntero("Posicion (0 a 4): ");
                Modulo modulo = leerModulo();
                nave.instalarModulo(posicion, modulo);
                System.out.println("Modulo instalado.");
                break;
            case 3:
                System.out.println(nave.consultarModulos());
                break;
            case 4:
                posicion = leerEntero("Posicion (0 a 4): ");
                System.out.println(nave.consultarModulo(posicion));
                break;
            case 5:
                posicion = leerEntero("Posicion (0 a 4): ");
                System.out.println("Actual: " + nave.consultarModulo(posicion));
                double consumo = leerDecimal("Nuevo consumo de energia: ");
                String estado = leerTexto("Nuevo estado: ");
                nave.modificarModulo(posicion, consumo, estado);
                System.out.println("Modulo modificado.");
                break;
            case 6:
                posicion = leerEntero("Posicion (0 a 4): ");
                nave.retirarModulo(posicion);
                System.out.println("Modulo retirado.");
                break;
            case 7:
                Planeta planeta = leerPlaneta();
                nave.registrarPlaneta(planeta);
                System.out.println("Planeta registrado.");
                break;
            case 8:
                System.out.println(nave.consultarPlanetas());
                break;
            case 9:
                codigo = leerTexto("Codigo del planeta: ");
                Planeta encontrado = nave.buscarPlaneta(codigo);
                System.out.println(encontrado == null ? "Planeta no encontrado." : encontrado);
                break;
            case 10:
                codigo = leerTexto("Codigo actual del planeta: ");
                Planeta actual = nave.buscarPlaneta(codigo);
                if (actual == null) {
                    System.out.println("Planeta no encontrado.");
                    break;
                }
                System.out.println("Actual: " + actual);
                System.out.println("Ingrese todos los nuevos datos, incluido el codigo.");
                Planeta nuevo = leerPlaneta();
                nave.modificarPlaneta(codigo, nuevo);
                System.out.println("Planeta modificado.");
                break;
            case 11:
                codigo = leerTexto("Codigo del planeta: ");
                nave.eliminarPlaneta(codigo);
                System.out.println("Planeta eliminado.");
                break;
            case 12:
                System.out.println(nave.generarReporte());
                break;
            case 13:
                System.out.println("Programa finalizado.");
                break;
            default:
                System.out.println("Opcion invalida. Seleccione un numero entre 1 y 13.");
        }
    }

    private Nave leerNave() {
        String nombre = leerTexto("Nombre de la nave: ");
        String codigo = leerTexto("Codigo de identificacion: ");
        String comandante = leerTexto("Nombre del comandante: ");
        return new Nave(nombre, codigo, comandante);
    }

    private Modulo leerModulo() {
        String codigo = leerTexto("Codigo del modulo: ");
        String nombre = leerTexto("Nombre del modulo: ");
        String tipo = leerTexto("Tipo: ");
        double consumo = leerDecimal("Consumo de energia: ");
        String estado = leerTexto("Estado: ");
        return new Modulo(codigo, nombre, tipo, consumo, estado);
    }

    private Planeta leerPlaneta() {
        String codigo = leerTexto("Codigo del planeta: ");
        String nombre = leerTexto("Nombre del planeta: ");
        double distancia = leerDecimal("Distancia desde la nave: ");
        double temperatura = leerDecimal("Temperatura: ");
        double habitabilidad = leerDecimal("Habitabilidad (0 a 100): ");
        return new Planeta(codigo, nombre, distancia, temperatura, habitabilidad);
    }

    private String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("El dato es obligatorio.");
        }
    }

    private int leerEntero(String mensaje) {
        System.out.print(mensaje);
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    private double leerDecimal(String mensaje) {
        System.out.print(mensaje);
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }
}
