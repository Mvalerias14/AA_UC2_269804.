/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Scanner; // Para leer lo que escribe el usuario

/**
 * @author Nathalia
 */
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // Creo el Scanner

        // Menú principal
        System.out.println("=== MENÚ PRINCIPAL ===");
        System.out.println("1. Algoritmos de Ordenamiento");
        System.out.println("2. Árbol Binario de Búsqueda (BST)");
        System.out.print("Opción: ");

        int opcionPrincipal = sc.nextInt(); // Leo lo que elige

        // Voy al menú que eligió
        if (opcionPrincipal == 1) {
            menuOrdenamientos();
        } else if (opcionPrincipal == 2) {
            menuBST();
        } else {
            System.out.println("Opción no válida");
        }

        sc.close(); // Cierro el Scanner
    }
    
    // Método para el menú de ordenamientos
    public static void menuOrdenamientos() {
        Scanner sc = new Scanner(System.in);
        
        int[] arreglo = {19, 2, 36, 8, 1, 24};
        
        System.out.println("\nSeleccione el método de ordenamiento:");
        System.out.println("1. Burbuja");
        System.out.println("2. Selección");
        System.out.println("3. Inserción");
        System.out.println("4. Quicksort");
        System.out.println("5. MergeSort");
        System.out.print("Opción: ");
        
        int opcion = sc.nextInt();
        
        if (opcion == 1) {
            Ordenamientos.burbuja(arreglo);
            System.out.println("Ordenado con Burbuja:");
        } else if (opcion == 2) {
            Ordenamientos.selectionSort(arreglo);
            System.out.println("Ordenado con Selección:");
        } else if (opcion == 3) {
            Ordenamientos.insertionSort(arreglo);
            System.out.println("Ordenado por Inserción:");
        } else if (opcion == 4) {
            System.out.println("Ordenado con Quicksort:");
            Ordenamientos.quickSort(arreglo, 0, arreglo.length - 1);
        } else if (opcion == 5) {
            Ordenamientos.mergeSort(arreglo, 0, arreglo.length - 1);
            System.out.println("Ordenado con MergeSort:");
        } else {
            System.out.println("Opción no válida");
            return;
        }
        
        for (int num : arreglo) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    
    // Método para el menú del árbol BST
    public static void menuBST() {
        Scanner sc = new Scanner(System.in);
        Busqueadas arbol = new Busqueadas();
        
        int[] valores = {30, 15, 45, 10, 20, 40, 50, 25, 35};
        for (int v : valores) {
            arbol.insertar(v);
        }
        
        System.out.println("\n=== ÁRBOL BINARIO DE BÚSQUEDA ===");
        
        int opcion;
        do {
            System.out.println("\n--- MENÚ BST ---");
            System.out.println("1. Insertar un valor");
            System.out.println("2. Buscar un valor");
            System.out.println("3. Eliminar un valor");
            System.out.println("4. Mostrar árbol");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            
            switch(opcion) {
                case 1:
                    System.out.print("Valor a insertar: ");
                    int nuevo = sc.nextInt();
                    arbol.insertar(nuevo);
                    System.out.println(nuevo + " insertado!");
                    break;
                case 2:
                    System.out.print("Valor a buscar: ");
                    int buscar = sc.nextInt();
                    if (arbol.buscar(buscar)) {
                        System.out.println("✅ SÍ está en el árbol");
                    } else {
                        System.out.println("❌ NO está en el árbol");
                    }
                    break;
                case 3:
                    System.out.print("Valor a eliminar: ");
                    int eliminar = sc.nextInt();
                    arbol.eliminar(eliminar);
                    System.out.println(eliminar + " eliminado (si existía)");
                    break;
                case 4:
                    System.out.println("\nEstructura del árbol:");
                    arbol.imprimirArbol();
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while(opcion != 5);
    }
}