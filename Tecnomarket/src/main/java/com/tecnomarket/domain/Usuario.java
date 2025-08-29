package com.tecnomarket.domain;

import java.util.Objects;
import java.util.regex.Pattern;

public class Usuario {
    private long id;
    private String nombre;
    private String correo;
    private String contrasenia;

    private static final Pattern EMAIL_REGEX =
            Pattern.compile("^[\\w.+\\-]+@[\\w\\-]+\\.[A-Za-z]{2,}$");

    public Usuario(long id, String nombre, String correo, String contrasenia) {
        setId(id);
        setNombre(nombre);
        setCorreo(correo);
        setContrasenia(contrasenia);
    }

    public long getId() { return id; }
    public void setId(long id) {
        if (id < 0) throw new IllegalArgumentException("El id no puede ser negativo.");
        this.id = id;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank())
            throw new IllegalArgumentException("El nombre es obligatorio.");
        this.nombre = nombre.trim();
    }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) {
        if (correo == null || correo.isBlank())
            throw new IllegalArgumentException("El correo es obligatorio.");
        String c = correo.trim();
        if (!EMAIL_REGEX.matcher(c).matches())
            throw new IllegalArgumentException("Formato de correo inválido.");
        this.correo = c;
    }

    public String getContrasenia() { return contrasenia; }
    public void setContrasenia(String contrasenia) {
        if (contrasenia == null || contrasenia.isBlank())
            throw new IllegalArgumentException("La contraseña es obligatoria.");
        this.contrasenia = contrasenia;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Usuario)) return false;
        Usuario that = (Usuario) o;
        return id == that.id;
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", correo='" + correo + '\'' +
                '}';
    }
}