package com.tecnomarket.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Carrito {

    private final List<Producto> productosSeleccionados;
    private BigDecimal total;

    public Carrito() {
        this.productosSeleccionados = new ArrayList<>();
        this.total = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }

    public List<Producto> getProductos() {
        return Collections.unmodifiableList(productosSeleccionados);
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void addProducto(Producto producto) {
        if (producto == null)
            throw new IllegalArgumentException("El producto no puede ser nulo.");
        productosSeleccionados.add(producto);
        total = total.add(producto.getPrecio()).setScale(2, RoundingMode.HALF_UP);
    }

    public boolean removeProductoPorId(long id) {
        for (int i = 0; i < productosSeleccionados.size(); i++) {
            if (productosSeleccionados.get(i).getId() == id) {
                Producto eliminado = productosSeleccionados.remove(i);
                total = total.subtract(eliminado.getPrecio())
                             .max(BigDecimal.ZERO)
                             .setScale(2, RoundingMode.HALF_UP);
                return true;
            }
        }
        return false;
    }

    public BigDecimal calcularTotal() {
        BigDecimal nuevoTotal = BigDecimal.ZERO;
        for (Producto p : productosSeleccionados) {
            nuevoTotal = nuevoTotal.add(p.getPrecio());
        }
        total = nuevoTotal.setScale(2, RoundingMode.HALF_UP);
        return total;
    }
}