package invoker;

import java.util.ArrayList;
import java.util.List;

public class Mesero {
    private String nombre;
    private List<Pedido> pedidosPendientes;
    private List<Pedido> pedidosCompletados;
    
    public Mesero(String nombre) {
        this.nombre = nombre;
        this.pedidosPendientes = new ArrayList<>();
        this.pedidosCompletados = new ArrayList<>();
    }
    
    public Pedido crearPedido() {
        Pedido pedido = new Pedido();
        pedidosPendientes.add(pedido);
        System.out.println("\nMesero " + nombre + ": Nuevo pedido creado");
        return pedido;
    }
    
    public void enviarPedidoACocina(Pedido pedido) {
        if (pedidosPendientes.contains(pedido)) {
            System.out.println("\nMesero " + nombre + ": Enviando pedido a la cocina");
            pedido.ejecutar();
            pedidosPendientes.remove(pedido);
            pedidosCompletados.add(pedido);
        } else {
            System.out.println("El pedido no está en la lista de pendientes");
        }
    }
    
    public void cancelarPedido(Pedido pedido) {
        System.out.println("\nMesero " + nombre + ": Procesando cancelación del pedido");
        
        if (pedidosPendientes.contains(pedido)) {
            pedido.cancelar();
            pedidosPendientes.remove(pedido);
            System.out.println("Pedido eliminado de la lista de pendientes");
        } else if (pedidosCompletados.contains(pedido)) {
            pedido.cancelar();
        } else {
            System.out.println("Pedido no encontrado");
        }
    }
    
    public String getNombre() {
        return nombre;
    }
}
