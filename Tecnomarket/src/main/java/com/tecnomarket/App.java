package com.tecnomarket;

import com.tecnomarket.domain.Producto;
import com.tecnomarket.domain.Usuario;
import com.tecnomarket.domain.Carrito;

import java.math.BigDecimal;

public class App {
    public static void main(String[] args) {
        Usuario usuario = new Usuario(1L, "María López", "maria.lopez@example.com", "Secreto123!");
        Producto p1 = new Producto(1001L, "Teclado Mecánico", "Switches azules", new BigDecimal("1499.90"), 15);
        Producto p2 = new Producto(1002L, "Mouse Inalámbrico", "Ergonómico", new BigDecimal("799.50"), 30);
        Producto p3 = new Producto(1003L, "Monitor 24\"", "IPS, 75Hz", new BigDecimal("3799.00"), 8);

        Carrito carrito = new Carrito();
        carrito.addProducto(p1);
        carrito.addProducto(p2);
        carrito.addProducto(p2);
        carrito.addProducto(p3);

        System.out.println("Usuario: " + usuario);
        System.out.println("Productos en carrito:");
        carrito.getProductos().forEach(System.out::println);
        System.out.println("Total actual: L. " + carrito.getTotal());

        boolean removido = carrito.removeProductoPorId(1002L);
        System.out.println("¿Se removió al menos una unidad del producto 1002? " + removido);
        System.out.println("Total después de remover: L. " + carrito.getTotal());
        System.out.println("Recalcular total: L. " + carrito.calcularTotal());
    }
}