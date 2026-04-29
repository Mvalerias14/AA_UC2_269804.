
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.busquedas;

/**
 *
 * @author nathalia
 */

// Clase que representa un nodo del árbol
class Nodo {
    int valor;   // El número que guarda el nodo
    Nodo izq;    // Hijo izquierdo (números más pequeños)
    Nodo der;    // Hijo derecho (números más grandes)

    public Nodo(int valor) {
        this.valor = valor;
        this.izq = null;  // Al principio no tiene hijo izquierdo
        this.der = null;  // Al principio no tiene hijo derecho
    }
}

// Clase principal del Árbol Binario de Búsqueda
public class Busquedas {
    
    Nodo raiz; // La raíz del árbol (el primer nodo)
    
    // ==================== INSERTAR ====================
    public void insertar(int valor){
        raiz = insertarRecursivo(raiz, valor); // Empiezo desde la raíz
    }
    
    private Nodo insertarRecursivo(Nodo actual, int valor) {
        if (actual == null) {
            return new Nodo(valor); // Si está vacío, creo el nodo aquí
        }
        
        if (valor < actual.valor) {
            // Si es más pequeño, voy a la izquierda
            actual.izq = insertarRecursivo(actual.izq, valor);
        } else if (valor > actual.valor) {
            // Si es más grande, voy a la derecha
            actual.der = insertarRecursivo(actual.der, valor);
        }
        // Si es igual, no hago nada (no guardo repetidos)
        
        return actual; // Regreso el nodo
    }
    
    // ==================== BUSCAR ====================
    public boolean buscar(int clave){
        return buscarRecursivo(raiz, clave); // Empiezo desde la raíz
    }
   
    private boolean buscarRecursivo(Nodo actual, int clave) {
        if (actual == null) return false; // No encontré nada
        
        if (clave == actual.valor) return true; // ¡Lo encontré!
        
        if (clave < actual.valor) {
            return buscarRecursivo(actual.izq, clave); // Busco a la izquierda
        } else {
            return buscarRecursivo(actual.der, clave); // Busco a la derecha
        }
    }
    
    // ==================== ELIMINAR ====================
    public void eliminar(int valor){
        raiz = eliminarRecursivo(raiz, valor); // Empiezo desde la raíz
    }
    
    private Nodo eliminarRecursivo(Nodo actual, int valor) {
        if (actual == null) return null; // No hay nada que eliminar
        
        // Primero busco el nodo
        if (valor < actual.valor) {
            actual.izq = eliminarRecursivo(actual.izq, valor);
        } else if (valor > actual.valor) {
            actual.der = eliminarRecursivo(actual.der, valor);
        } else {
            // ¡Encontré el nodo a eliminar!
            
            // CASO 1: No tiene hijos
            if (actual.izq == null && actual.der == null) {
                return null; // Lo borro
            }
            
            // CASO 2: Tiene un solo hijo
            if (actual.izq == null) return actual.der; // Solo tiene hijo derecho
            if (actual.der == null) return actual.izq; // Solo tiene hijo izquierdo
            
            // CASO 3: Tiene dos hijos
            // Busco el más pequeño del lado derecho
            actual.valor = encontrarMinimo(actual.der);
            // Elimino ese nodo que usé como reemplazo
            actual.der = eliminarRecursivo(actual.der, actual.valor);
        }
        
        return actual;
    }
    
    // Busca el número más pequeño en un subárbol
    private int encontrarMinimo(Nodo actual) {
        int min = actual.valor;
        while (actual.izq != null) {
            min = actual.izq.valor;
            actual = actual.izq;
        }
        return min;
    }
    
    // ==================== IMPRIMIR ÁRBOL ====================
    public void imprimirArbol() {
        imprimirArbolJerarquico(raiz, 0);
    }
    
    private void imprimirArbolJerarquico(Nodo actual, int nivel){
        if (actual == null) return;
        
        // Primero imprimo la derecha
        imprimirArbolJerarquico(actual.der, nivel + 1);
        
        // Luego imprimo el nodo actual con sangrías
        if (nivel != 0){
            for (int i = 0; i < nivel - 1; i++) System.out.print("|\t");
            System.out.println("|-----" + actual.valor);
        } else {
            System.out.println(actual.valor);
        }
        
        // Finalmente imprimo la izquierda
        imprimirArbolJerarquico(actual.izq, nivel + 1);
    }
}