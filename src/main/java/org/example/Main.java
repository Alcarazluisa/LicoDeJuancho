package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String amarillo = "\u001B[33m";
        System.out.println(amarillo + "Licorera don juancho");

        System.out.println("1. Coctel bloody mary 🍸 -->38000");
        System.out.println("2. Coctel mimosa🍸 -->25000");
        System.out.println("3. Coctel mojito 🍸 -->35000");
        System.out.println("4. Coctel de biche 🍸 -->24000");
        System.out.println("5. Coctel de flores 🍸 -->28000");
        System.out.println("6. Coctel cucaracho 🍸 -->30000");
        System.out.println("7. Coctel paisa--> 🍸 18000");
        System.out.println("8. Coctel refajo colombiano 🍸 -->20000");

        System.out.println("Bienvenido.... queremos conocerte");
        String nombreCliente;
        String nombreAcompañante;
        String telefonoCliente;
        Scanner leerTeclado = new Scanner(System.in);

        System.out.println("Cual su nombre: 👩👨");
        nombreCliente = leerTeclado.nextLine();
        System.out.println("Como se llama tu acompañante: 🐺");
        nombreAcompañante = leerTeclado.nextLine();
        System.out.println("Cual es tu telefono: 📱");
        telefonoCliente = leerTeclado.nextLine();

        System.out.println("Tus datos recogidos: ");
        System.out.println("Su nombre es:" + nombreCliente);
        System.out.println("Su acompañante es: " + nombreAcompañante);
        System.out.println("Su telefono es: " + telefonoCliente);

        System.out.println("Registrando tu orden: 💸");
        Integer opcionMenu = 100;
        Integer cantidadPedidaCliente;
        Integer cantidadPedidaAcompañante;

        while (opcionMenu != 9) {
            System.out.println("Digita que coctel quieres");
            opcionMenu = leerTeclado.nextInt();

            //Evaluando el pedido
            if (opcionMenu == 1) {
                System.out.println("Elegiste bloody mary🍾");
                System.out.println("Cuantos cocteles lleva el pedido? ");
                cantidadPedidaCliente = leerTeclado.nextInt();
                System.out.println("El cliente pidio" + cantidadPedidaCliente);
            } else if (opcionMenu == 2) {
                System.out.println("Elegiste mimosa 🍷");
                System.out.println("Cuantos cocteles lleva el pedido? ");
                cantidadPedidaAcompañante = leerTeclado.nextInt();
                System.out.println("El cliente pidio" + cantidadPedidaAcompañante);
            } else {


                //Nuevo emprendimiento
                System.out.println("DELICIAS DE KATE");

                System.out.println("1.Obleas 🍪-->3000");
                System.out.println("2. Solterita 🍩-->3000");
                System.out.println("3. Salir❌");

                System.out.println("Bienvenido....");
                String nombre;
                Scanner leerTeclado2 = new Scanner(System.in);

                System.out.println("Cual su nombre: 👩👨");
                nombreCliente = leerTeclado.nextLine();

                System.out.println("Registrando tu orden: 💸");
                Integer opcionMenu1 = 100;
                Integer cantidadPedida;

                while (opcionMenu != 3) {
                    System.out.println("Digita que deseas llevar");
                    opcionMenu = leerTeclado.nextInt();

                    //Evaluando el pedido
                    if (opcionMenu == 1) {
                        System.out.println("Elegiste solterita");
                        System.out.println("Cuantos solterita lleva el pedido? ");
                        cantidadPedidaCliente = leerTeclado.nextInt();
                        System.out.println("El cliente pidio" + cantidadPedidaCliente);
                    } else if (opcionMenu == 2) {
                        System.out.println("Elegiste obleas");
                        System.out.println("Cuantos obleas lleva el pedido? ");
                        cantidadPedidaCliente = leerTeclado.nextInt();
                        System.out.println("El cliente pidio" + cantidadPedidaCliente);
                    } else {

                    }
                }


            }
        }
    }
}