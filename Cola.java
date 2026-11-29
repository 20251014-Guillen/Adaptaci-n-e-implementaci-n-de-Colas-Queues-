/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.colas;

/**
 * Clase que implementa una estructura de datos Cola utilizando nodos enlazados.
    Juan José
 */
public class Cola<T> {

    private NodoCola<T> frente;
    private NodoCola<T> finalCola;
    private int tamano;

    public Cola() {
        this.frente = null;
        this.finalCola = null;
        this.tamano = 0;
    }

    /**
     * Agrega un elemento al final de la cola.
     *
     * @param dato elemento que se agregará.
     */
    public void encolar(T dato) {
        NodoCola<T> nuevo = new NodoCola<>(dato);

        if (estaVacia()) {
            frente = nuevo;
            finalCola = nuevo;
        } else {
            finalCola.setSiguiente(nuevo);
            finalCola = nuevo;
        }

        tamano++;
    }

    /**
     * Retira y devuelve el primer elemento de la cola.
     */
    public T desencolar() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola está vacía");
        }

        T dato = frente.getDato();
        frente = frente.getSiguiente();

        if (frente == null) {
            finalCola = null;
        }

        tamano--;

        return dato;
    }

    /**
     * Consulta el primer elemento de la cola sin eliminarlo.
     */
    public T peek() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola está vacía");
        }

        return frente.getDato();
    }

    /**
     * Comprueba si la cola está vacía.
     */
    public boolean estaVacia() {
        return frente == null;
    }

    /**
     * Obtiene la cantidad de elementos de la cola.
     */
    public int obtenerTamanio() {
        return tamano;
    }

    public NodoCola<T> getFrente() {
        return frente;
    }

    public void setFrente(NodoCola<T> frente) {
        this.frente = frente;
    }

    public NodoCola<T> getFinalCola() {
        return finalCola;
    }

    public void setFinalCola(NodoCola<T> finalCola) {
        this.finalCola = finalCola;
    }

}
