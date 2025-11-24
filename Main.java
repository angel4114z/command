import reciver.*;
import invoker.*;
import command.*;

public class Main {
    
    public static void main(String[] args) {
        Cafetera cafetera = new Cafetera();
        Tostadora tostadora = new Tostadora();
        Exprimidor exprimidor = new Exprimidor();
        
        Mesero mesero = new Mesero("1");
        
        System.out.println("Pedido 1:");
        Pedido pedido1 = mesero.crearPedido();
        pedido1.agregarItem(new PrepararCafeCommand(cafetera, "Capuchino"));
        pedido1.agregarItem(new TostarPanCommand(tostadora, 2));
        mesero.enviarPedidoACocina(pedido1);
        
        System.out.println("\nPedido 2 - Cancelado antes de preparar");
        Pedido pedido2 = mesero.crearPedido();
        pedido2.agregarItem(new PrepararCafeCommand(cafetera, "Espresso"));
        mesero.cancelarPedido(pedido2);
        
        System.out.println("\nPedido 3 - Intento de cancelar después de preparar");
        Pedido pedido3 = mesero.crearPedido();
        pedido3.agregarItem(new PrepararJugoCommand(exprimidor, "naranja"));
        mesero.enviarPedidoACocina(pedido3);
        System.out.println("\nIntentando cancelar pedido ya ejecutado:");
        mesero.cancelarPedido(pedido3);
    }
}
