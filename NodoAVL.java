class NodoAVL {
    int llave;          // Clave del nodo
    int altura;         // Altura del nodo
    NodoAVL izquierdo;  // Referencia al hijo izquierdo
    NodoAVL derecho;    // Referencia al hijo derecho
    NodoAVL(int llave) {
        this.llave = llave;
        this.altura = 1;
    }

    // Devuelve la altura de un nodo (0 si es null)
    static int alturaDe(NodoAVL nodo) {
        return (nodo == null) ? 0 : nodo.altura;
    }

    // Actualiza la altura del nodo en base a sus hijos
    void actualizarAltura() {
        this.altura = 1 + Math.max(alturaDe(this.izquierdo), alturaDe(this.derecho));
    }

    // Rotación derecha (corrige desbalance hacia la izquierda)
    NodoAVL rotarDerecha() {
        NodoAVL x = this.izquierdo;
        NodoAVL T2 = x.derecho;

        // Rotación
        x.derecho = this;
        this.izquierdo = T2;

        // Actualiza altura
        this.actualizarAltura();
        x.actualizarAltura();

        // x es nueva raíz del subárbol
        return x;
    }

    // Rotación izquierda (corrige desbalance hacia la derecha)
    NodoAVL rotarIzquierda() {
        NodoAVL y = this.derecho;
        NodoAVL T2 = y.izquierdo;

        // Rotación
        y.izquierdo = this;
        this.derecho = T2;

        // Actualiza altura
        this.actualizarAltura();
        y.actualizarAltura();

        // y es nueva raíz del subárbol
        return y;
    }

    // Rotación izquierda-derecha: rotar izquierda al hijo izquierdo, luego rotar derecha
    NodoAVL rotarIzquierdaDerecha() {
        if (this.izquierdo != null) {
            this.izquierdo = this.izquierdo.rotarIzquierda();
        }
        return this.rotarDerecha();
    }

    // Rotación derecha-izquierda: rotar derecha al hijo derecho, luego rotar izquierda
    NodoAVL rotarDerechaIzquierda() {
        if (this.derecho != null) {
            this.derecho = this.derecho.rotarDerecha();
        }
        return this.rotarIzquierda();
    }
}