/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.colas;

/**
 * Clase principal para probar el funcionamiento de la Cola.
    Juan José
 */
public class Main {

    public static void main(String[] args) {

        Cola<Integer> cola = new Cola<>();

        System.out.println("--Estructura de datos--");

        // Comprobar si la cola está vacía
        System.out.println("\nLa cola estaa vacia? " + cola.estaVacia());

        // Agregar elementos
        System.out.println("\n--Agregar elementos--");

        cola.encolar(10);
        cola.encolar(20);
        cola.encolar(30);

        System.out.println("Se agregaron: 10, 20 y 30");

        // Consultar el primer elemento
        System.out.println("\n--Consultar frente--");
        System.out.println("Elemento al frente: " + cola.peek());

        // Mostrar tamaño
        System.out.println("\n--Mostrar tamaño--");
        System.out.println("cantidad de elementos: " + cola.obtenerTamanio());

        // Eliminar elementos
        System.out.println("\n--Eliminar elementos--");

        System.out.println("elemento eliminado: " + cola.desencolar());
        System.out.println("elemento eliminado: " + cola.desencolar());

        // Consultar nuevamente el frente
        System.out.println("\nelemento actual al frente: " + cola.peek());

        // Mostrar tamaño actualizado
        System.out.println("tamaño actual: " + cola.obtenerTamanio());

        // Eliminar el último elemento
        System.out.println("\nelemento eliminado: " + cola.desencolar());

        // Comprobar si está vacía
        System.out.println("\n--Comprobar cola vacia--");
        System.out.println("La cola esta vacia " + cola.estaVacia());

        // Manejo de excepciones
        System.out.println("\n--Manejo de excepciones--");

        try {
            cola.desencolar();
        } catch (IllegalStateException e) {
            System.out.println("error controlado: " + e.getMessage());
        }

        try {
            cola.peek();
        } catch (IllegalStateException e) {
            System.out.println("error controlado: " + e.getMessage());
        }

        System.out.println("\n-Fin de las pruebas-");
    }
}
