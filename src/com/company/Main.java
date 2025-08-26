package com.company;

import command.AgregarProducto;
import command.Invoker;
import decorator.Component;
import decorator.DescuentoDiez;
import decorator.DescuentoVeinte;
import decorator.Producto;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DiscountManager dm = DiscountManager.getInstance();
        Invoker invoker = new Invoker();
        List<Component> carrito = new ArrayList<>();

        int opcion;




        do{
            System.out.println("========MENU========");
            System.out.println("1.Comprar Jeans $13000");
            System.out.println("2.Comprar Polera $5000");
            System.out.println("3.Comprar Chaqueta $15000");
            System.out.println("4.Ver Carrito");
            System.out.println("5. Salir");
            System.out.println("Elige una opcion:");

            opcion = scanner.nextInt();

            switch (opcion){
                case 1:
                        Component jeans = new Producto("Jeans", 13000 );
                        Component jeansConDescuento = new DescuentoDiez(jeans); // Aplica 10%
                        invoker.agregarComando(new AgregarProducto(jeansConDescuento, carrito));
                        invoker.run();
                        break;

                case 2:
                    Component polera = new Producto("Polera", 5000);
                    Component poleraConDescuento = new DescuentoVeinte(polera); // Aplica 20%
                    invoker.agregarComando(new AgregarProducto(poleraConDescuento, carrito));
                    invoker.run();
                    break;

                case 3:
                    Component chaqueta = new Producto("Chaqueta", 15000);
                    invoker.agregarComando(new AgregarProducto(chaqueta, carrito));
                    invoker.run();
                    break;


                case 4:
                    System.out.println("\n--- Carrito ---");
                    double total = 0;
                    for (Component c : carrito) {
                        System.out.println(c.getNombre() + " - $" + c.getPrecio());
                        total += c.getPrecio();
                    }
                    System.out.println("TOTAL: $" + total);
                    break;
                case 5:
                    System.out.println("Gracias por tu compra");
                    break;
                default:
                    System.out.println("Opcion invalida, intente de nuevo.");
            }
        }while (opcion !=5);

        scanner.close();
    }
}
