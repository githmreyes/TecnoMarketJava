package com.tecnomarket.domain;

import java.math.BigDecimal;
import java.util.Objects;

public class Producto {
    private long id;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private int stock;

    public Producto(long id, String nombre, String descripcion, BigDecimal precio, int stock) {
        setId(id);
        setNombre(nombre);
        setDescripcion(descripcion != null ? descripcion : "");
        setPrecio(precio);
        setStock(stock);
    }

    public long getId() { return id; }
    public void setId(long id) {
        if (id < 0) throw new IllegalArgumentException("El id no puede ser negativo.");
        this.id = id;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("El nombre es obligatorio.");
        this.nombre = nombre.trim();
    }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) {
        this.descripcion = (descripcion != null) ? descripcion.trim() : "";
    }

    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) {
        if (precio == null) throw new IllegalArgumentException("El precio es obligatorio.");
        if (precio.signum() < 0) throw new IllegalArgumentException("El precio no puede ser negativo.");
        this.precio = precio.setScale(2, java.math.RoundingMode.HALF_UP);
    }

    public int getStock() { return stock; }
    public void setStock(int stock) {
        if (stock < 0) throw new IllegalArgumentException("El stock no puede ser negativo.");
        this.stock = stock;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Producto)) return false;
        Producto that = (Producto) o;
        return id == that.id;
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                '}';
    }
}