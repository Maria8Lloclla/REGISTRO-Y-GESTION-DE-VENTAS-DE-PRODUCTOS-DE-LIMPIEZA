/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Bella
 */
public class Inventario {
     private Map<Integer, Productos> productos;

    public Inventario() {
        this.productos = new HashMap<>();
    }

    public void agregarProducto(Productos producto) {
        productos.put(producto.getId(), producto);
    }

    public void eliminarProducto(int id, int cantidad) {
        if (productos.containsKey(id)) {
            Productos producto = productos.get(id);
            producto.setStock(producto.getStock() - cantidad);
            if (producto.getStock() <= 0) {
                productos.remove(id);
            }
        }
    }

    public void mostrarInventario() {
        for (Productos producto : productos.values()) {
            System.out.println(producto);
        }
    }

    public Map<Integer, Productos> obtenerEstado() {
        Map<Integer, Productos> estado = new HashMap<>();
        for (Map.Entry<Integer, Productos> entry : productos.entrySet()) {
            Productos prod = entry.getValue();
            estado.put(entry.getKey(), new Productos(prod.getId(), prod.getCodigo(), prod.getNombre(), prod.getProveedor(), prod.getProveedorPro(), prod.getStock(), prod.getPrecio()));
        }
        return estado;
    }

    public void restaurarEstado(Map<Integer, Productos> estado) {
        this.productos = new HashMap<>(estado);
    }

}