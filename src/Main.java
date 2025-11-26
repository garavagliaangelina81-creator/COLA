public class Main {
    public static void main(String[] args) {

        Supermercado sm = new Supermercado();

        sm.agregarCliente(new Cliente("Juan", 5));
        sm.agregarCliente(new Cliente("Ana", 12));
        sm.agregarCliente(new Cliente("Luis", 1));

        sm.mostrarCola();

        sm.atenderCliente();
        sm.mostrarCola();

        sm.cerrar(); // vacía la cola atendiendo a todos
    }
}
