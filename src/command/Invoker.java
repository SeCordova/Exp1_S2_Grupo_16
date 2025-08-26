package command;

import java.util.ArrayList;
import java.util.List;

public class Invoker {
    private List<Command> comandos = new ArrayList<Command>();

    public void agregarComando(Command command){
        comandos.add(command);
    }

    public void run(){
        for(Command command : comandos){
            command.ejecutar();
        }
        comandos.clear();
    }
}
