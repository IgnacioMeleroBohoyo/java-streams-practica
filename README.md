# Java Streams - Práctica

Proyecto pequeño de práctica de DAM para repasar **Streams, records y lambdas en Java 21**.

Analiza un inventario de productos y practica operaciones funcionales:

- Filtrar productos con stock y ordenarlos por precio (`filter`, `sorted`)
- Agrupar por categoría (`groupingBy`)
- Calcular precio medio y producto más caro (`average`, `max`, `Optional`)
- Sumar el valor total en stock (`mapToDouble`, `sum`)
- Unir nombres en un texto (`map`, `joining`)

## Cómo ejecutarlo

Requiere JDK 17 o superior.

```bash
javac Main.java
java Main
```

## Tecnologías

- Java 21
- Streams API y expresiones lambda
- Records
