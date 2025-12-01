// Clase principal del programa
public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        AVL arbol = new AVL();

        while (true) {
            System.out.println("\n--- Menu AVL ---");
            System.out.println("1. Insertar un nodo");
            System.out.println("2. Eliminar un nodo");
            System.out.println("3. Buscar un nodo");
            System.out.println("4. Mostrar el árbol en orden");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            int opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la llave a insertar: ");
                    int llaveIns = sc.nextInt();
                    arbol.insertar(llaveIns);
                    System.out.println("Insertado: " + llaveIns);
                    break;
                case 2:
                    System.out.print("Ingrese la llave a eliminar: ");
                    int llaveDel = sc.nextInt();
                    NodoAVL encontrado = arbol.buscar(llaveDel);
                    if (encontrado == null) System.out.println("La llave no existe en el árbol.");
                    else {
                        arbol.eliminar(llaveDel);
                        System.out.println("Eliminado: " + llaveDel);
                    }
                    break;
                case 3:
                    System.out.print("Ingrese la llave a buscar: ");
                    int llaveBus = sc.nextInt();
                    NodoAVL nodo = arbol.buscar(llaveBus);
                    if (nodo != null) System.out.println("Encontrado: " + nodo.llave + " (altura=" + nodo.altura + ")");
                    else System.out.println("No encontrado.");
                    break;
                case 4:
                    System.out.println("Arbol en orden:");
                    arbol.mostrarEnOrden();
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    sc.close();
                    return;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}