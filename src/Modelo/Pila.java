/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;
import java.util.Map;


/**
 *
 * @author Bella
 */
public class Pila {
    private Nodo top;

    public Pila() {
        this.top = null;
    }
/**agrega*/

    public void push(Map<Integer, Productos> data) {
        Nodo nuevoNodo = new Nodo(data);
        nuevoNodo.setNext(top);
        top = nuevoNodo;
    }
/**elimina y devuelve*/
    public Map<Integer, Productos> pop() {
        if (isEmpty()) {
            throw new RuntimeException("La pila está vacía.");
        }
        Map<Integer, Productos> data = top.getData();
        top = top.getNext();
        return data;
    }
/**verifica vacio*/

    public boolean isEmpty() {
        return top == null;
    }

    public Map<Integer, Productos> peek() {
        if (isEmpty()) {
            throw new RuntimeException("La pila está vacía.");
        }
        return top.getData();
    }

    
}
