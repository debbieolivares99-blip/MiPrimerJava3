import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();

    public static void main(String[] args) {
        // Mostrar información inicial del programa
        showWelcomeMessage();

        boolean continuar = true;

        while (continuar) {
            showMenu();
            int opcion = getValidOption();

            switch (opcion) {
                case 1:
                    buclePersonalizado();
                    break;
                case 2:
                    calculadora();
                    break;
                case 3:
                    juegoDivinarNumero();
                    break;
                case 4:
                    analizadorTexto();
                    break;
                case 5:
                    mostrarFechaHora();
                    break;
                case 6:
                    tablaMultiplicar();
                    break;
                case 7:
                    generadorPatrones();
                    break;
                case 8:
                    continuar = false;
                    System.out.println("¡Gracias por usar el programa! ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }

            if (continuar) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
                clearScreen();
            }
        }

        scanner.close();
    }

    private static void showWelcomeMessage() {
        System.out.println("════════════════════════════════════════");
        System.out.println("    ¡Bienvenido al Programa Mejorado!    ");
        System.out.println("════════════════════════════════════════");
        System.out.println("Versión: 2.0");
        System.out.println("Desarrollado en Java");
        System.out.println("════════════════════════════════════════\n");
    }

    private static void showMenu() {
        System.out.println("╔═══════════════ MENÚ PRINCIPAL ═══════════════╗");
        System.out.println("║  1. Bucle personalizado                      ║");
        System.out.println("║  2. Calculadora básica                       ║");
        System.out.println("║  3. Juego: Adivinar número                   ║");
        System.out.println("║  4. Analizador de texto                      ║");
        System.out.println("║  5. Mostrar fecha y hora actual              ║");
        System.out.println("║  6. Tabla de multiplicar                     ║");
        System.out.println("║  7. Generador de patrones                    ║");
        System.out.println("║  8. Salir                                    ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.print("Seleccione una opción (1-8): ");
    }

    private static int getValidOption() {
        while (true) {
            try {
                int opcion = Integer.parseInt(scanner.nextLine());
                if (opcion >= 1 && opcion <= 8) {
                    return opcion;
                } else {
                    System.out.print("Por favor, ingrese un número entre 1 y 8: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Por favor, ingrese un número válido: ");
            }
        }
    }

    private static void buclePersonalizado() {
        System.out.println("\n=== BUCLE PERSONALIZADO ===");
        System.out.print("Ingrese el número inicial: ");
        int inicio = getValidInteger();
        System.out.print("Ingrese el número final: ");
        int fin = getValidInteger();
        System.out.print("Ingrese el incremento: ");
        int incremento = getValidInteger();

        if (incremento == 0) {
            System.out.println("El incremento no puede ser 0.");
            return;
        }

        System.out.println("\nResultado del bucle:");
        if (incremento > 0) {
            for (int i = inicio; i <= fin; i += incremento) {
                System.out.printf("Valor: %d | Cuadrado: %d | Cubo: %d%n",
                        i, i * i, i * i * i);
            }
        } else {
            for (int i = inicio; i >= fin; i += incremento) {
                System.out.printf("Valor: %d | Cuadrado: %d | Cubo: %d%n",
                        i, i * i, i * i * i);
            }
        }
    }

    private static void calculadora() {
        System.out.println("\n=== CALCULADORA BÁSICA ===");
        System.out.print("Ingrese el primer número: ");
        double num1 = getValidDouble();
        System.out.print("Ingrese el segundo número: ");
        double num2 = getValidDouble();

        System.out.println("Operaciones disponibles: +, -, *, /");
        System.out.print("Seleccione una operación: ");
        String operacion = scanner.nextLine();

        double resultado = 0;
        boolean operacionValida = true;

        switch (operacion) {
            case "+":
                resultado = num1 + num2;
                break;
            case "-":
                resultado = num1 - num2;
                break;
            case "*":
                resultado = num1 * num2;
                break;
            case "/":
                if (num2 != 0) {
                    resultado = num1 / num2;
                } else {
                    System.out.println("Error: División por cero no permitida.");
                    return;
                }
                break;
            default:
                System.out.println("Operación no válida.");
                operacionValida = false;
        }

        if (operacionValida) {
            System.out.printf("Resultado: %.2f %s %.2f = %.2f%n", num1, operacion, num2, resultado);
        }
    }

    private static void juegoDivinarNumero() {
        System.out.println("\n=== JUEGO: ADIVINAR NÚMERO ===");
        System.out.println("He pensado un número entre 1 y 100. ¡Intenta adivinarlo!");

        int numeroSecreto = random.nextInt(100) + 1;
        int intentos = 0;
        int maxIntentos = 7;

        while (intentos < maxIntentos) {
            System.out.printf("Intento %d de %d. Ingresa tu número: ", intentos + 1, maxIntentos);
            int guess = getValidInteger();
            intentos++;

            if (guess == numeroSecreto) {
                System.out.printf("¡Felicitaciones! Adivinaste en %d intentos.%n", intentos);
                return;
            } else if (guess < numeroSecreto) {
                System.out.println("El número es mayor. ¡Sigue intentando!");
            } else {
                System.out.println("El número es menor. ¡Sigue intentando!");
            }
        }

        System.out.printf("¡Se acabaron los intentos! El número era: %d%n", numeroSecreto);
    }

    private static void analizadorTexto() {
        System.out.println("\n=== ANALIZADOR DE TEXTO ===");
        System.out.print("Ingrese un texto para analizar: ");
        String texto = scanner.nextLine();

        if (texto.isEmpty()) {
            System.out.println("No se ingresó texto.");
            return;
        }

        int caracteres = texto.length();
        int palabras = texto.trim().isEmpty() ? 0 : texto.trim().split("\\s+").length;
        int vocales = contarVocales(texto);
        int consonantes = contarConsonantes(texto);

        System.out.println("\n--- Análisis del texto ---");
        System.out.println("Texto: \"" + texto + "\"");
        System.out.println("Número de caracteres: " + caracteres);
        System.out.println("Número de palabras: " + palabras);
        System.out.println("Número de vocales: " + vocales);
        System.out.println("Número de consonantes: " + consonantes);
        System.out.println("Texto en mayúsculas: " + texto.toUpperCase());
        System.out.println("Texto en minúsculas: " + texto.toLowerCase());
        System.out.println("Texto invertido: " + new StringBuilder(texto).reverse().toString());
    }

    private static int contarVocales(String texto) {
        int count = 0;
        String vocales = "aeiouAEIOU";
        for (char c : texto.toCharArray()) {
            if (vocales.indexOf(c) != -1) {
                count++;
            }
        }
        return count;
    }

    private static int contarConsonantes(String texto) {
        int count = 0;
        for (char c : texto.toCharArray()) {
            if (Character.isLetter(c) && "aeiouAEIOU".indexOf(c) == -1) {
                count++;
            }
        }
        return count;
    }

    private static void mostrarFechaHora() {
        System.out.println("\n=== FECHA Y HORA ACTUAL ===");
        LocalDateTime ahora = LocalDateTime.now();

        DateTimeFormatter formatoCompleto = DateTimeFormatter.ofPattern("EEEE, dd 'de' MMMM 'de' yyyy");
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm:ss");

        System.out.println("Fecha: " + ahora.format(formatoCompleto));
        System.out.println("Hora: " + ahora.format(formatoHora));
        System.out.println("Año: " + ahora.getYear());
        System.out.println("Mes: " + ahora.getMonthValue());
        System.out.println("Día: " + ahora.getDayOfMonth());
        System.out.println("Día de la semana: " + ahora.getDayOfWeek());
    }

    private static void tablaMultiplicar() {
        System.out.println("\n=== TABLA DE MULTIPLICAR ===");
        System.out.print("Ingrese un número para ver su tabla de multiplicar: ");
        int numero = getValidInteger();

        System.out.printf("\n--- Tabla del %d ---%n", numero);
        for (int i = 1; i <= 12; i++) {
            System.out.printf("%d x %d = %d%n", numero, i, numero * i);
        }
    }

    private static void generadorPatrones() {
        System.out.println("\n=== GENERADOR DE PATRONES ===");
        System.out.println("1. Triángulo de asteriscos");
        System.out.println("2. Pirámide de números");
        System.out.println("3. Patrón de diamante");
        System.out.print("Seleccione un patrón (1-3): ");

        int opcion = getValidInteger();
        System.out.print("Ingrese el tamaño: ");
        int tamaño = getValidInteger();

        switch (opcion) {
            case 1:
                generarTriangulo(tamaño);
                break;
            case 2:
                generarPiramideNumeros(tamaño);
                break;
            case 3:
                generarDiamante(tamaño);
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }

    private static void generarTriangulo(int tamaño) {
        System.out.println("\nTriángulo de asteriscos:");
        for (int i = 1; i <= tamaño; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    private static void generarPiramideNumeros(int tamaño) {
        System.out.println("\nPirámide de números:");
        for (int i = 1; i <= tamaño; i++) {
            // Espacios en blanco
            for (int j = 1; j <= tamaño - i; j++) {
                System.out.print("  ");
            }
            // Números ascendentes
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            // Números descendentes
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    private static void generarDiamante(int tamaño) {
        System.out.println("\nPatrón de diamante:");
        // Parte superior
        for (int i = 1; i <= tamaño; i++) {
            for (int j = 1; j <= tamaño - i; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        // Parte inferior
        for (int i = tamaño - 1; i >= 1; i--) {
            for (int j = 1; j <= tamaño - i; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    private static int getValidInteger() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Por favor, ingrese un número entero válido: ");
            }
        }
    }

    private static double getValidDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Por favor, ingrese un número válido: ");
            }
        }
    }

    private static void clearScreen() {
        // Simula limpiar la pantalla imprimiendo líneas vacías
        for (int i = 0; i < 3; i++) {
            System.out.println();
        }
    }
}