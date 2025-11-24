package command;

import reciver.Tostadora;

public class TostarPanCommand implements Command {
    private Tostadora tostadora;
    private int cantidad;
    
    public TostarPanCommand(Tostadora tostadora, int cantidad) {
        this.tostadora = tostadora;
        this.cantidad = cantidad;
    }
    
    @Override
    public void execute() {
        tostadora.tostarPan(cantidad);
    }
    
    @Override
    public String getDescription() {
        return cantidad + " tostada(s)";
    }
}
