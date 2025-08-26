package decorator;

public class DescuentoVeinte extends Decorator{
    public DescuentoVeinte(Component componente) {
        super(componente);
    }

    @Override
    public double getPrecio() {
        return componente.getPrecio() * 0.8;
    }

    @Override
    public String getNombre() {
        return componente.getNombre() + " (20% de descuento)";
    }
}
