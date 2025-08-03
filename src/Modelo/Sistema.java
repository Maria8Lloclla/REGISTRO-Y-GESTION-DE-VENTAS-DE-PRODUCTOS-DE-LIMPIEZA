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
public class Sistema {
     private Inventario inventario;
    private Pila pilaDeshacer;
    private Pila pilaRehacer;

    public Sistema() {
        this.inventario = new Inventario();
        this.pilaDeshacer = new Pila();
        this.pilaRehacer = new Pila();
    }

    public void agregarProducto(Productos producto) {
        pilaDeshacer.push(inventario.obtenerEstado());
        inventario.agregarProducto(producto);
        pilaRehacer = new Pila(); // Limpiar pila de rehacer
    }

    public void eliminarProducto(int id, int cantidad) {
        pilaDeshacer.push(inventario.obtenerEstado());
        inventario.eliminarProducto(id, cantidad);
        pilaRehacer = new Pila(); // Limpiar pila de rehacer
    }

    public void deshacer() {
        if (!pilaDeshacer.isEmpty()) {
            pilaRehacer.push(inventario.obtenerEstado());
            Map<Integer, Productos> estadoAnterior = pilaDeshacer.pop();
            inventario.restaurarEstado(estadoAnterior);
        }
    }

    public void rehacer() {
        if (!pilaRehacer.isEmpty()) {
            pilaDeshacer.push(inventario.obtenerEstado());
            Map<Integer, Productos> estadoParaRehacer = pilaRehacer.pop();
            inventario.restaurarEstado(estadoParaRehacer);
        }
    }

    public void mostrarInventario() {
        inventario.mostrarInventario();
    }

}
