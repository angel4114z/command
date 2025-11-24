package command;

import reciver.Cafetera;

public class PrepararCafeCommand implements Command {
    private Cafetera cafetera;
    private String tipoCafe;
    
    public PrepararCafeCommand(Cafetera cafetera, String tipoCafe) {
        this.cafetera = cafetera;
        this.tipoCafe = tipoCafe;
    }
    
    @Override
    public void execute() {
        cafetera.prepararCafe(tipoCafe);
    }
    
    @Override
    public String getDescription() {
        return tipoCafe;
    }
}
