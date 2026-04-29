
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Arrays; // Para poder imprimir el arreglo bonito en QuickSort

/**
 *
 * @author Nathalia
 */
public class Ordenamientos {
    
    // ==================== BURBUJA ====================
    public static void burbuja(int[] arreglo) { // complejidad O(n^2)
           
        int n = arreglo.length; // Guardamos el tamaño del arreglo
        
        // Ciclo para las pasadas que necesitamos
        for (int i = 0; i < n - 1; i++) { 
            
            // Ciclo para comparar pares de números
            for (int j = 0; j < n - i - 1; j++) {
                
                // Si el de la izquierda es MAYOR que el de la derecha, los intercambio
                if (arreglo[j] > arreglo[j + 1]) {
                    
                    // Intercambio usando una variable auxiliar
                    int aux = arreglo[j];        // Guardo el de la izquierda en aux
                    arreglo[j] = arreglo[j + 1]; // El izquierdo ahora es el derecho
                    arreglo[j + 1] = aux;        // El derecho ahora es el que guardé
                }
            }
        }
    }
    
    // ==================== SELECCIÓN ====================
    public static void selectionSort(int[] arr){ // complejidad O(n^2)

        int n = arr.length; // Tamaño del arreglo
                           
        for (int i = 0; i < n - 1; i++){ // Voy posición por posición
     
            int indiceMinimo = i; // Supongo que el mínimo está en i
            
            // Busco el número más pequeño en el resto del arreglo
            for (int j = i + 1; j < n; j++){
                
                // Si encuentro uno más pequeño, actualizo el índice
                if (arr[j] < arr[indiceMinimo]){
                    indiceMinimo = j;
                }
            }
            
            // Intercambio el mínimo encontrado con la posición i
            int aux = arr[indiceMinimo];     // Guardo el mínimo
            arr[indiceMinimo] = arr[i];      // En su lugar pongo el de i
            arr[i] = aux;                    // En i pongo el mínimo
        }   
    }
    
    // ==================== INSERCIÓN ====================
    public static void insertionSort(int[] arr){ // complejidad O(n^2)
          
        int n = arr.length; // Tamaño del arreglo
        
        // Empiezo desde el segundo elemento (índice 1)
        for (int i = 1; i < n; i++){
            
            int key = arr[i];  // Guardo el valor actual
            int j = i - 1;     // Empiezo a comparar con el de la izquierda
            
            // Muevo los números mayores una posición a la derecha
            while (j >= 0 && arr[j] > key){
                arr[j + 1] = arr[j]; // Muevo el número a la derecha
                j = j - 1;           // Sigo revisando hacia la izquierda
            }
            arr[j + 1] = key; // Inserto el valor en su lugar correcto
        }
    }
    
    // ==================== QUICKSORT ====================
    public static void quickSort(int[] arr, int inicio, int fin){ // O(n log n) promedio
       
        if (inicio < fin){ // Si hay más de un elemento
            
            // Encuentro la posición del pivote
            int pivoteIndice = particion(arr, inicio, fin);
            
            // Muestro cómo va quedando el arreglo
            System.out.println("El índice del pivote es: " + pivoteIndice + ". El arreglo actualmente es: " + Arrays.toString(arr));
            
            // Ordeno la parte izquierda (números más pequeños que el pivote)
            System.out.println("Izquierda");
            quickSort(arr, inicio, pivoteIndice - 1);
            
            // Ordeno la parte derecha (números más grandes que el pivote)
            System.out.println("Derecha");
            quickSort(arr, pivoteIndice + 1, fin);
        }
    }
    
    public static int particion(int[] arr, int inicio, int fin){
        
        int pivote = arr[fin]; // Elijo el último elemento como pivote
        int i = inicio - 1;    // Índice para los números más pequeños
        
        for (int j = inicio; j < fin; j++){
            
            // Si el número actual es más pequeño que el pivote
            if (arr[j] < pivote){
                i++; // Aumento el contador de pequeños
                
                // Intercambio el número actual con el de la posición i
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        
        // Pongo el pivote en su lugar correcto (después de los más pequeños)
        int temp = arr[i + 1];
        arr[i + 1] = arr[fin];
        arr[fin] = temp;
        
        return i + 1; // Devuelvo dónde quedó el pivote
    }
    
    // ==================== MERGESORT ====================
    public static void mergeSort(int[] arreglo, int izquierda, int derecha) {
        
        if (izquierda < derecha) { // Si hay más de un elemento
            
            int medio = (izquierda + derecha) / 2; // Encuentro el punto medio
            
            // Ordeno la mitad izquierda
            mergeSort(arreglo, izquierda, medio);
            
            // Ordeno la mitad derecha
            mergeSort(arreglo, medio + 1, derecha);
            
            // Mezclo las dos mitades ordenadas
            merge(arreglo, izquierda, medio, derecha);
        }
    }
    
    public static void merge(int[] arreglo, int izquierda, int medio, int derecha) {
        
        // Tamaño de cada mitad
        int n1 = medio - izquierda + 1; // Tamaño izquierdo
        int n2 = derecha - medio;       // Tamaño derecho
        
        // Creo arreglos temporales
        int[] izquierdaArr = new int[n1];
        int[] derechaArr = new int[n2];
        
        // Copio los datos al arreglo izquierdo
        for (int i = 0; i < n1; i++) {
            izquierdaArr[i] = arreglo[izquierda + i];
        }
        
        // Copio los datos al arreglo derecho
        for (int j = 0; j < n2; j++) {
            derechaArr[j] = arreglo[medio + 1 + j];
        }
        
        // Índices para recorrer los arreglos
        int i = 0; // Para el izquierdo
        int j = 0; // Para el derecho
        int k = izquierda; // Para el arreglo original
        
        // Comparo y voy poniendo el número más pequeño
        while (i < n1 && j < n2) {
            if (izquierdaArr[i] <= derechaArr[j]) {
                arreglo[k] = izquierdaArr[i]; // Pongo el izquierdo
                i++;
            } else {
                arreglo[k] = derechaArr[j]; // Pongo el derecho
                j++;
            }
            k++;
        }
        
        // Si quedaron números en la izquierda, los copio todos
        while (i < n1) {
            arreglo[k] = izquierdaArr[i];
            i++;
            k++;
        }
        
        // Si quedaron números en la derecha, los copio todos
        while (j < n2) {
            arreglo[k] = derechaArr[j];
            j++;
            k++;
        }
    }
}