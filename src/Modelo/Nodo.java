/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.almacenar y estructurar
 */
package Modelo;
import java.util.Map;


/**
 *
 * @author Bella
 */
public class Nodo {
    private Map<Integer, Productos> data;
    private Nodo next;

    public Nodo(Map<Integer, Productos> data) {
        this.data = data;
        this.next = null;
    }

    public Map<Integer, Productos> getData() {
        return data;
    }

    public void setData(Map<Integer, Productos> data) {
        this.data = data;
    }

    public Nodo getNext() {
        return next;
    }

    public void setNext(Nodo next) {
        this.next = next;
    }

    
}
