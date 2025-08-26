package decorator;

public abstract class Decorator implements Component {
    protected Component componente;

    public Decorator(Component componente) {
        this.componente = componente;
    }

    @Override
    public String getNombre(){
        return componente.getNombre();
    }
}
