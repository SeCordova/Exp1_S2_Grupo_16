package command;

import decorator.Component;

import java.util.List;

public class AgregarProducto implements Command{
    private Component producto;
    private List<Component> carrito;

    public AgregarProducto(Component producto, List<Component> carrito) {
        this.producto = producto;
        this.carrito = carrito;
    }

    @Override

    public void ejecutar(){
        carrito.add(producto);
        System.out.println(producto.getNombre() + " agregado al carrito, Precio: $ " + producto.getPrecio());
    }
}
