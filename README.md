# AST y Visitor Pattern

Ejemplo práctico para la exposición del curso de Compiladores — Tema 7: Árboles de Sintaxis Abstracta (AST) y recorridos.

## ¿Qué hace?

Construye el AST de la expresión `(3 + 4) * 2`, lo recorre usando el **Visitor Pattern**, y lo evalúa.

```
Expresion: ((3 + 4) * 2)
Resultado: 14
```

## Estructura

- `Expr` — interfaz que implementan todos los nodos del árbol.
- `Numero`, `Suma`, `Multiplicacion` — los tipos de nodos.
- `Visitor<T>` — interfaz con una operación por cada tipo de nodo.
- `Evaluador` — visitor que calcula el resultado de la expresión.
- `Impresor` — visitor que la convierte de vuelta a texto.

## Cómo correrlo

Necesitas tener Java instalado (JDK 11 o superior).

```bash
javac ASTDemo.java
java ASTDemo
```

## Tema

Compiladores — Árboles de Sintaxis Abstracta (AST) y recorridos, con Visitor Pattern.
