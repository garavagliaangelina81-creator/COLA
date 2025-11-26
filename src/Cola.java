import java.util.function.Consumer;

public class Cola<T> {

    private Nodo<T> frente;
    private Nodo<T> fin;

    public Cola() {
        frente = null;
        fin = null;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    // Encolar
    public void encolar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato, null);

        if (estaVacia()) {
            frente = nuevo;
        } else {
            fin.setSiguiente(nuevo);
        }

        fin = nuevo;
    }

    // Desencolar
    public T desencolar() {
        if (estaVacia()) {
            return null;
        }

        T dato = frente.getDato();
        frente = frente.getSiguiente();

        if (frente == null) {
            fin = null;
        }

        return dato;
    }

    public T verFrente() {
        return estaVacia() ? null : frente.getDato();
    }

    // Mostrar visualmente la cola
    public void mostrar() {
        if (estaVacia()) {
            System.out.println("Cola vacía.");
            return;
        }

        Nodo<T> actual = frente;
        while (actual != null) {
            System.out.print(actual.getDato() + " --> ");
            actual = actual.getSiguiente();
        }
        System.out.println("null");
    }
    public void forEach(Consumer<T> accion) {
    Nodo<T> actual = frente;
    while (actual != null) {
        accion.accept(actual.getDato());
        actual = actual.getSiguiente();
    }
}

}
