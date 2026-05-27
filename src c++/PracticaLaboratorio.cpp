#include <iostream>
#include <vector>
#include <string>
#include <iomanip>   // Para setprecision
using namespace std;
 
int main() {
    // ── DECLARACIÓN DE VARIABLES ──────────────────────
    int    n;                    // Número de estudiantes
    double sumaNotas    = 0.0;  // Acumulador de notas
    double promedio     = 0.0;  // Promedio general
    int    contAprobados  = 0;  // Contador de aprobados
    int    contReprobados = 0;  // Contador de reprobados
    string nombreBuscado;       // Nombre a buscar
    bool   encontrado   = false;
    int    posicion     = -1;
 
    cout << "=========================================\n";
    cout << "  SISTEMA DE GESTION DE CALIFICACIONES  \n";
    cout << "=========================================\n";
 
    // ── ENTRADA: Número de estudiantes ────────────────
    cout << "\nIngrese el numero de estudiantes: ";
    cin >> n;
    cin.ignore(); // Limpiar buffer para getline
 
    // Declarar vectores paralelos
    vector<string> nombres(n);
    vector<double> notas(n);
 
    // ── FASE 1: REGISTRO ──────────────────────────────
    cout << "\n--- REGISTRO DE ESTUDIANTES ---\n";
    for (int i = 0; i < n; i++) {
        cout << "\nEstudiante " << (i + 1) << ":\n";
        cout << "  Nombre : ";
        getline(cin, nombres[i]);
        cout << "  Nota   : ";
        cin  >> notas[i];
        cin.ignore();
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
 
    cout << "\n=========================================\n";
    cout << "         REPORTE ESTADISTICO             \n";
    cout << "=========================================\n";
    cout << fixed << setprecision(2);
    cout << "  Promedio general  : " << promedio        << "\n";
    cout << "  Total aprobados   : " << contAprobados   << "\n";
    cout << "  Total reprobados  : " << contReprobados  << "\n";
    cout << "=========================================\n";
 
    // ── FASE 3: BÚSQUEDA SECUENCIAL ───────────────────
    cout << "\n--- BUSQUEDA DE ESTUDIANTE ---\n";
    cout << "Ingrese el nombre a buscar: ";
    getline(cin, nombreBuscado);
 
    for (int i = 0; i < n; i++) {
        if (nombres[i] == nombreBuscado) {
            encontrado = true;
            posicion   = i;
            break; // Detener búsqueda al primer hallazgo
        }
    }
 
    cout << "\n";
    if (encontrado) {
        string estado = (notas[posicion] >= 7.0) ? "APROBADO" : "REPROBADO";
        cout << "Estudiante encontrado:\n";
        cout << "  Nombre : " << nombres[posicion] << "\n";
        cout << "  Nota   : " << notas[posicion]   << "\n";
        cout << "  Estado : " << estado             << "\n";
    } else {
        cout << "El estudiante '" << nombreBuscado
             << "' no se encuentra registrado.\n";
    }
 
    cout << "\nPrograma finalizado. ¡Hasta luego!\n";
    return 0;
}
