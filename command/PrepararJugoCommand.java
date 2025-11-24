package command;

import reciver.Exprimidor;

public class PrepararJugoCommand implements Command {
    private Exprimidor exprimidor;
    private String fruta;
    
    public PrepararJugoCommand(Exprimidor exprimidor, String fruta) {
        this.exprimidor = exprimidor;
        this.fruta = fruta;
    }
    
    @Override
    public void execute() {
        exprimidor.prepararJugo(fruta);
    }
    
    @Override
    public String getDescription() {
        return "Jugo de " + fruta;
    }
}
