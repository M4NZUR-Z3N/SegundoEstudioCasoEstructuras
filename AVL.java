class AVL {
    NodoAVL raiz; // Nodo raíz del árbol

    // Funciona igual que en un árbol binario de búsqueda
    // Retorna el nodo si existe, o null si no está en el árbol
    public NodoAVL buscar(int llave) {
        return buscarRec(raiz, llave);
    }

    private NodoAVL buscarRec(NodoAVL nodo, int llave) {
        if (nodo == null) return null;
        if (llave == nodo.llave) return nodo;
        if (llave < nodo.llave) return buscarRec(nodo.izquierdo, llave);
        else return buscarRec(nodo.derecho, llave);
    }

    // Inserta un nuevo nodo siguiendo las reglas del árbol binario de búsqueda
    // Luego recalcula alturas y factores de balance
    public void insertar(int llave) {
        raiz = insertarRec(raiz, llave);
    }

    private NodoAVL insertarRec(NodoAVL nodo, int llave) {
        if (nodo == null) return new NodoAVL(llave);

        if (llave < nodo.llave) nodo.izquierdo = insertarRec(nodo.izquierdo, llave);
        else if (llave > nodo.llave) nodo.derecho = insertarRec(nodo.derecho, llave);
        else return nodo; // duplicados: no insertar

        nodo.actualizarAltura();

        int balance = NodoAVL.alturaDe(nodo.izquierdo) - NodoAVL.alturaDe(nodo.derecho);

        //Aplica rotaciones si es necesario

        // Left Left
        if (balance > 1 && llave < nodo.izquierdo.llave) return nodo.rotarDerecha();

        // Right Right
        if (balance < -1 && llave > nodo.derecho.llave) return nodo.rotarIzquierda();

        // Left Right
        if (balance > 1 && llave > nodo.izquierdo.llave) {
            nodo.izquierdo = nodo.izquierdo.rotarIzquierda();
            return nodo.rotarDerecha();
        }

        // Right Left
        if (balance < -1 && llave < nodo.derecho.llave) {
            nodo.derecho = nodo.derecho.rotarDerecha();
            return nodo.rotarIzquierda();
        }

        return nodo;
    }

    // Elimina un nodo según las reglas del árbol binario de búsqueda
    // Recalcula alturas y factores de balance
    public void eliminar(int llave) {
        raiz = eliminarRec(raiz, llave);
    }

    private NodoAVL eliminarRec(NodoAVL nodo, int llave) {
        if (nodo == null) return null;

        if (llave < nodo.llave) nodo.izquierdo = eliminarRec(nodo.izquierdo, llave);
        else if (llave > nodo.llave) nodo.derecho = eliminarRec(nodo.derecho, llave);
        else {
            // nodo encontrado
            if (nodo.izquierdo == null || nodo.derecho == null) {
                NodoAVL temp = (nodo.izquierdo != null) ? nodo.izquierdo : nodo.derecho;
                if (temp == null) {
                    // sin hijos
                    nodo = null;
                } else {
                    // un hijo
                    nodo = temp;
                }
            } else {
                // dos hijos: obtener sucesor inorder (menor del subárbol derecho)
                NodoAVL temp = minValueNode(nodo.derecho);
                nodo.llave = temp.llave;
                nodo.derecho = eliminarRec(nodo.derecho, temp.llave);
            }
        }

        if (nodo == null) return null;

        nodo.actualizarAltura();

        int balance = NodoAVL.alturaDe(nodo.izquierdo) - NodoAVL.alturaDe(nodo.derecho);

        //Aplica rotaciones si es necesario

        // Left Left
        if (balance > 1 && NodoAVL.alturaDe(nodo.izquierdo.izquierdo) - NodoAVL.alturaDe(nodo.izquierdo.derecho) >= 0)
            return nodo.rotarDerecha();

        // Left Right
        if (balance > 1 && NodoAVL.alturaDe(nodo.izquierdo.izquierdo) - NodoAVL.alturaDe(nodo.izquierdo.derecho) < 0) {
            nodo.izquierdo = nodo.izquierdo.rotarIzquierda();
            return nodo.rotarDerecha();
        }

        // Right Right
        if (balance < -1 && NodoAVL.alturaDe(nodo.derecho.derecho) - NodoAVL.alturaDe(nodo.derecho.izquierdo) >= 0)
            return nodo.rotarIzquierda();

        // Right Left
        if (balance < -1 && NodoAVL.alturaDe(nodo.derecho.derecho) - NodoAVL.alturaDe(nodo.derecho.izquierdo) < 0) {
            nodo.derecho = nodo.derecho.rotarDerecha();
            return nodo.rotarIzquierda();
        }

        return nodo;
    }

    private NodoAVL minValueNode(NodoAVL node) {
        NodoAVL current = node;
        while (current.izquierdo != null) current = current.izquierdo;
        return current;
    }

    // Recorre el árbol en orden
    // Mostrando las llaves de los nodos en orden ascendente
    public void mostrarEnOrden() {
        mostrarEnOrdenRec(raiz);
        System.out.println();
    }

    private void mostrarEnOrdenRec(NodoAVL nodo) {
        if (nodo != null) {
            mostrarEnOrdenRec(nodo.izquierdo);
            System.out.print(nodo.llave + " ");
            mostrarEnOrdenRec(nodo.derecho);
        }
    }
}