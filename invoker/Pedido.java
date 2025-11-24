package invoker;

import command.Command;
import java.util.ArrayList;
import java.util.List;


public class Pedido {
    private List<Command> comandos;
    private boolean ejecutado;
    
    public Pedido() {
        this.comandos = new ArrayList<>();
        this.ejecutado = false;
    }
    
   
    public void agregarItem(Command command) {
        if (!ejecutado) {
            comandos.add(command);
            System.out.println(command.getDescription() + " agregado al pedido");
        } else {
            System.out.println("No se puede modificar el pedido: ya está en preparación");
        }
    }
    
    public void ejecutar() {
        if (comandos.isEmpty()) {
            System.out.println("El pedido está vacío");
            return;
        }
        
        System.out.println("preparando pedido");
        System.out.println("items: " + comandos.size());
        
        for (Command comando : comandos) {
            System.out.println();
            comando.execute();
        }
        
        ejecutado = true;
        System.out.println("pedido completado");
    }
    
    public void cancelar() {
        if (!ejecutado) {
            System.out.println("Cancelando pedido (no preparado aún)");
            comandos.clear();
            System.out.println("Pedido cancelado exitosamente");
        } else {
            System.out.println("No se puede cancelar: el pedido ya fue preparado");
        }
    }
  
    public boolean isEjecutado() {
        return ejecutado;
    }
    
}
