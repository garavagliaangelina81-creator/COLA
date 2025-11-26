public class Supermercado {

    private Cola<Cliente> colaClientes;

    public Supermercado() {
        colaClientes = new Cola<>();
    }

    public void agregarCliente(Cliente c) {
        colaClientes.encolar(c);
        System.out.println("Llega: " + c);
    }

    public Cliente atenderCliente() {
        Cliente atendido = colaClientes.desencolar();

        if (atendido != null) {
            System.out.println("Atendiendo a: " + atendido +
                    " (tarda " + atendido.tiempoAtencion() + " seg)");
        } else {
            System.out.println("No hay clientes para atender.");
        }

        return atendido;
    }
    public int tiempoTotalDeEspera() {
    final int[] total = {0};
    colaClientes.forEach(cliente -> total[0] += cliente.tiempoAtencion());
    return total[0];
}
public void mostrarCola() {
    colaClientes.forEach(cliente ->
        System.out.print(cliente.getNombre() + "(" + cliente.getCantidadProductos() + " prod) --> ")
    );
    System.out.println("null");
}



    public void cerrar() {
        System.out.println("Cerrando supermercado. Vaciando cola...");

        while (!colaClientes.estaVacia()) {
            atenderCliente();
        }

        System.out.println("La cola está vacía. Fin del día.");
    }
   
}


