package decorator;

public class DescuentoDiez extends Decorator{

    public DescuentoDiez(Component componente) {
        super(componente);
    }

    @Override
    public double getPrecio(){
        return componente.getPrecio() * 0.9;
    }

    @Override
    public String getNombre(){
        return componente.getNombre() + " (10% de descuento)";
    }
}
