import java.util.Scanner;
 
/**
 * Sistema de Gestión y Análisis de Calificaciones
 * Programación estructurada en consola
 */
public class PracticaLaboratorio{
 
    public static void main(String[] args) {
 
        Scanner scanner = new Scanner(System.in);
 
        // ── DECLARACIÓN DE VARIABLES ──────────────────────
        int    n;                       // Número de estudiantes
        double sumaNotas    = 0.0;     // Acumulador de notas
        double promedio;               // Promedio general
        int    contAprobados  = 0;     // Contador de aprobados
        int    contReprobados = 0;     // Contador de reprobados
        String nombreBuscado;          // Nombre a buscar
        boolean encontrado  = false;
        int     posicion    = -1;
 
        System.out.println("=========================================");
        System.out.println("  SISTEMA DE GESTION DE CALIFICACIONES  ");
        System.out.println("=========================================");
 
        // ── ENTRADA: Número de estudiantes ────────────────
        System.out.print("\nIngrese el numero de estudiantes: ");
        n = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer
 
        // Declarar arreglos paralelos
        String[] nombres = new String[n];
        double[] notas   = new double[n];
 
        // ── FASE 1: REGISTRO ──────────────────────────────
        System.out.println("\n--- REGISTRO DE ESTUDIANTES ---");
        for (int i = 0; i < n; i++) {
            System.out.println("\nEstudiante " + (i + 1) + ":");
            System.out.print("  Nombre : ");
            nombres[i] = scanner.nextLine();
            System.out.print("  Nota   : ");
            notas[i]   = scanner.nextDouble();
            scanner.nextLine(); // Limpiar buffer
        }
 
        // ── FASE 2: PROCESAMIENTO Y REPORTE ───────────────
        for (int i = 0; i < n; i++) {
            sumaNotas += notas[i];
            if (notas[i] >= 7.0) {
                contAprobados++;
            } else {
                contReprobados++;
            }
        }
        promedio = sumaNotas / n;
 
        System.out.println("\n=========================================");
        System.out.println("         REPORTE ESTADISTICO             ");
        System.out.println("=========================================");
        System.out.printf("  Promedio general  : %.2f%n", promedio);
        System.out.println("  Total aprobados   : " + contAprobados);
        System.out.println("  Total reprobados  : " + contReprobados);
        System.out.println("=========================================");
 
        // ── FASE 3: BÚSQUEDA SECUENCIAL ───────────────────
        System.out.println("\n--- BUSQUEDA DE ESTUDIANTE ---");
        System.out.print("Ingrese el nombre a buscar: ");
        nombreBuscado = scanner.nextLine();
 
        for (int i = 0; i < n; i++) {
            if (nombres[i].equalsIgnoreCase(nombreBuscado)) {
                encontrado = true;
                posicion   = i;
                break; // Detener la búsqueda al encontrar
            }
        }
 
        System.out.println();
        if (encontrado) {
            String estado = (notas[posicion] >= 7.0) ? "APROBADO" : "REPROBADO";
            System.out.println("Estudiante encontrado:");
            System.out.println("  Nombre : " + nombres[posicion]);
            System.out.printf ("  Nota   : %.2f%n", notas[posicion]);
            System.out.println("  Estado : " + estado);
        } else {
            System.out.println("El estudiante '" + nombreBuscado
                             + "' no se encuentra registrado.");
        }
 
        System.out.println("\nPrograma finalizado. ¡Hasta luego!");
        scanner.close();
    }
}
