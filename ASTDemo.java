// Ejemplo: AST de expresiones aritméticas + Visitor Pattern
// Expresión de ejemplo: (3 + 4) * 2

import java.util.List;
import java.util.ArrayList;

// ---------- 1. Nodos del AST ----------
// Todos los nodos implementan Expr y saben "aceptar" un visitor.
interface Expr {
    <T> T accept(Visitor<T> visitor);
}

// Nodo hoja: un número
class Numero implements Expr {
    int valor;

    Numero(int valor) {
        this.valor = valor;
    }

    public <T> T accept(Visitor<T> visitor) {
        return visitor.visitNumero(this);
    }
}

// Nodo interno: suma de dos expresiones
class Suma implements Expr {
    Expr izquierda;
    Expr derecha;

    Suma(Expr izquierda, Expr derecha) {
        this.izquierda = izquierda;
        this.derecha = derecha;
    }

    public <T> T accept(Visitor<T> visitor) {
        return visitor.visitSuma(this);
    }
}

// Nodo interno: multiplicación de dos expresiones
class Multiplicacion implements Expr {
    Expr izquierda;
    Expr derecha;

    Multiplicacion(Expr izquierda, Expr derecha) {
        this.izquierda = izquierda;
        this.derecha = derecha;
    }

    public <T> T accept(Visitor<T> visitor) {
        return visitor.visitMultiplicacion(this);
    }
}

// ---------- 2. Interfaz del Visitor ----------
// Define una operación por cada tipo de nodo que existe.
interface Visitor<T> {
    T visitNumero(Numero nodo);
    T visitSuma(Suma nodo);
    T visitMultiplicacion(Multiplicacion nodo);
}

// ---------- 3. Un visitor que EVALÚA el árbol ----------
class Evaluador implements Visitor<Integer> {
    public Integer visitNumero(Numero nodo) {
        return nodo.valor;
    }

    public Integer visitSuma(Suma nodo) {
        // recorrido recursivo: primero evalúo los hijos, luego los combino
        return nodo.izquierda.accept(this) + nodo.derecha.accept(this);
    }

    public Integer visitMultiplicacion(Multiplicacion nodo) {
        return nodo.izquierda.accept(this) * nodo.derecha.accept(this);
    }
}

// ---------- 4. Un visitor que IMPRIME el árbol (bonus) ----------
class Impresor implements Visitor<String> {
    public String visitNumero(Numero nodo) {
        return String.valueOf(nodo.valor);
    }

    public String visitSuma(Suma nodo) {
        return "(" + nodo.izquierda.accept(this) + " + " + nodo.derecha.accept(this) + ")";
    }

    public String visitMultiplicacion(Multiplicacion nodo) {
        return "(" + nodo.izquierda.accept(this) + " * " + nodo.derecha.accept(this) + ")";
    }
}

// ---------- 5. Main: construyo el AST de (3 + 4) * 2 y lo recorro ----------
public class ASTDemo {
    public static void main(String[] args) {
        // Construcción manual del árbol (como si ya hubiera pasado por el parser)
        Expr tres = new Numero(3);
        Expr cuatro = new Numero(4);
        Expr suma = new Suma(tres, cuatro);          // (3 + 4)
        Expr dos = new Numero(2);
        Expr raiz = new Multiplicacion(suma, dos);   // (3 + 4) * 2

        // Recorrido 1: evaluar
        Evaluador evaluador = new Evaluador();
        int resultado = raiz.accept(evaluador);

        // Recorrido 2: imprimir en forma de expresión
        Impresor impresor = new Impresor();
        String expresion = raiz.accept(impresor);

        System.out.println("Expresion: " + expresion);
        System.out.println("Resultado: " + resultado);
    }
}
