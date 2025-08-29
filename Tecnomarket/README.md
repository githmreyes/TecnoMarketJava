# TecnoMarket – Implementación de Clases Básicas (SEM2)

**Asignatura:** CSE6041 – Programación Orientada a Objetos  
**Semana:** 2 – Fundamentos de la POO  
**Tarea:** Asignación No. 2 – Implementación de Clases Básicas para una Plataforma e-Commerce

## 1) Descripción del proyecto
Este repositorio implementa las clases base de un e-Commerce académico: **`Producto`**, **`Usuario`** y **`Carrito`**, incluyendo atributos, constructores y operaciones de carrito (**añadir**, **remover**, **calcular/actualizar total**) con precisión monetaria basada en `BigDecimal`.

## 2) Tecnologías
- Java 24 (JDK-24)
- Maven
- Eclipse IDE (sugerido)

## 3) Estructura
```
tecnomarket/
 ├─ pom.xml
 └─ src/
    ├─ main/java/com/tecnomarket/App.java
    └─ main/java/com/tecnomarket/domain/{Producto.java, Usuario.java, Carrito.java}
```

## 4) Ejecutar
**Eclipse:** Importar como *Existing Maven Project* y ejecutar `App`.  
**Maven CLI:**
```bash
mvn -q clean package
mvn -q exec:java
```

## 5) Notas
- `BigDecimal` se usa para manejar dinero con precisión.
- Validaciones defensivas en setters (no nulos/negativos).
- El concepto de “destructor” se documenta a nivel teórico; en Java se usan `AutoCloseable` y *try-with-resources*.
