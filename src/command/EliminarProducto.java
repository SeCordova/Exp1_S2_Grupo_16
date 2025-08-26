package command;

import decorator.Component;

import java.util.List;

public class EliminarProducto implements Command{
    private Component producto;
    private List<Component> carrito;

    public EliminarProducto(Component producto, List<Component> carrito) {
        this.producto = producto;
        this.carrito = carrito;
    }

    @Override
    public void ejecutar(){
        carrito.remove(producto);
        System.out.println(producto.getNombre() + "Eliminado del carrito");
    }
}
