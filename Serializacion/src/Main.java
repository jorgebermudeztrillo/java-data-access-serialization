
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

import java.util.Scanner;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("-----------------------------------------------------------------------------------------------------------------------");
        System.out.println("--------------------------------CREAMOS PRODUCTOS Y LOS AGREGAMOS----------------------------------------------------------");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------");

        //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        ////////////////////////////////////////////////// CREAMOS PRODUCTOS Y LOS AGREGAMOS/////////////////////////////////////////////////////
        //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        
        Producto p1 = new Producto("Portatil", "Laptop de 15.6'' con procesador Ryzen 5 y 8GB RAM", 599.99, 10);
        Producto p2 = new Producto("Raton", "Ratón inalámbrico ergonómico con receptor USB", 19.99, 25);
        Producto p3 = new Producto("Teclado", "Teclado mecánico retroiluminado con switches Outemu Blue", 49.99, 15);
        Producto p4 = new Producto("Monitor", "Pantalla LED Full HD de 24 pulgadas con panel IPS", 129.90, 8);
        Producto p5 = new Producto("Auriculares", "Auriculares Bluetooth con micrófono y batería de larga duración", 59.99, 20);
        Producto p6 = new Producto("Disco", "Disco duro portátil USB 3.0 compatible con Windows y Mac", 64.99, 12);
        Producto p7 = new Producto("Memoria", "Pendrive metálico de alta velocidad USB 3.2", 12.49, 40);
        Producto p8 = new Producto("Impresora", "Impresora multifunción con Wi-Fi y soporte para HP Smart", 89.99, 6);
        Producto p9 = new Producto("Tablet", "Tablet de 10.5'' con 4GB RAM y 64GB de almacenamiento", 199.90, 9);
        Producto p10 = new Producto("Cámara", "Cámara web Full HD 1080p con micrófono estéreo integrado", 79.99, 7);

        ListadoProductos lp = new ListadoProductos();

        lp.anadirProducto(p1);
        lp.anadirProducto(p2);
        lp.anadirProducto(p3);
        lp.anadirProducto(p4);
        lp.anadirProducto(p5);
        lp.anadirProducto(p6);
        lp.anadirProducto(p7);
        lp.anadirProducto(p8);
        lp.anadirProducto(p9);
        lp.anadirProducto(p10);


        System.out.println("-----------------------------------------------------------------------------------------------------------------------");
        System.out.println("--------------------------------CREAMOS CLIENTES Y LOS AGREGAMOS----------------------------");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------");

        ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        ////////////////////////////////////////////////// CREAMOS CLIENTES Y LOS AGREGAMOS///////////////////////////////////////////////////
        //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        
        Cliente c1 = new Cliente("Laura Martínez", "laura.martinez@gmail.com", "Calle Mayor 12, Madrid", "612345678");
        Cliente c2 = new Cliente("Carlos Gómez", "carlos.gomez@hotmail.com", "Av. del Puerto 45, Valencia", "678901234");
        Cliente c3 = new Cliente("María López", "maria.lopez@yahoo.es", "Calle Luna 8, Sevilla", "654987321");
        Cliente c4 = new Cliente("Javier Fernández", "javier.fernandez@gmail.com", "Paseo de Gracia 120, Barcelona", "600112233");
        Cliente c5 = new Cliente("Ana Torres", "ana.torres@hotmail.com", "Calle Sol 34, Málaga", "699887766");
        Cliente c6 = new Cliente("Sergio Ramírez", "sergio.ramirez@gmail.com", "Calle del Mar 22, Alicante", "622334455");
        Cliente c7 = new Cliente("Lucía Navarro", "lucia.navarro@outlook.com", "Av. América 10, Murcia", "688990011");
        Cliente c8 = new Cliente("David Pérez", "david.perez@gmail.com", "Calle Real 56, Zaragoza", "611223344");
        Cliente c9 = new Cliente("Isabel Sánchez", "isabel.sanchez@yahoo.com", "Calle Jardines 9, Granada", "677889900");
        Cliente c10 = new Cliente("Pedro Castillo", "pedro.castillo@gmail.com", "Av. de la Paz 77, Bilbao", "633445566");

        ListadoClientes lc = new ListadoClientes();

        lc.anadirCliente(c1);
        lc.anadirCliente(c2);
        lc.anadirCliente(c3);
        lc.anadirCliente(c4);
        lc.anadirCliente(c5);
        lc.anadirCliente(c6);
        lc.anadirCliente(c7);
        lc.anadirCliente(c8);
        lc.anadirCliente(c9);
        lc.anadirCliente(c10);
        System.out.println("-----------------------------------------------------------------------------------------------------------------------");
        System.out.println("--------------------------------CREAMOS PEDIDOS Y LOS AGREGAMOS----------------------------------------------------------");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------");

        //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        ////////////////////////////////////////////////// CREAMOS PEDIDOS Y LOS AGREGAMOS///////////////////////////////////////////////////
        //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


        ListadoPedidos listaPedidos1 = new ListadoPedidos();
        Pedido pedido1 = new Pedido(1, "16/08/2025", Estado.PENDIENTE);


        listaPedidos1.anadirPedido(pedido1);

        System.out.println("-----------------------------------------------------------------------------------------------------------------------");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------");


        int opcion = 0;
        while (opcion != 9) {
            System.out.println("Dime opcion: ");
            opcion = sc.nextInt();
            switch (opcion) {

                case 1:
                    System.out.println("1.      Ver datos de producto por nombre");
                    lp.buscarProductoDisponiblePorNombre("Teclado");

                    break;
                case 2:

                    System.out.println("2.      Ver datos de cliente por ID");

                    lc.buscarCLienteID(4);

                    break;
                case 3:

                    System.out.println("3.      Mostrar listado de productos ordenados por precio");

                    lp.ordenarProductosPorPrecio();

                    break;
                case 4:
                    System.out.println("4.      Añadir nuevo cliente");

                    Cliente c11 = new Cliente("Elena Ruiz", "elena.ruiz@gmail.com", "Calle Gran Vía 22, Madrid", "634556677");

                    lc.anadirCliente(c11);
                    lc.mostrarListadoClientes();

                    break;
                case 5:
                    System.out.println("5.      Añadir nuevo producto");
                    Producto p11 = new Producto("Altavoz", "Altavoz portátil resistente al agua con sonido potente y batería de 12 horas", 109.99, 14);

                    lp.anadirProducto(p11);
                    lp.mostrarListaProductos();
                    break;
                case 6:

                    System.out.println("6.      Realizar nuevo pedido");

                    Pedido pedido2 = new Pedido(2, "09/03/2025",Estado.ENTREGADO );
                    listaPedidos1.anadirPedido(pedido2);

                    break;
                case 7:

                    System.out.println("7.      Mostrar pedidos por cliente");

                    listaPedidos1.mostrarPedidosPorCliente(2);

                    break;
                case 8:

                    System.out.println("8.      Actualizar estado de un pedido");

                    listaPedidos1.actualizarEstadoPedido(1, Estado.ENTREGADO);

                    break;
                case 9:
                    System.out.println("Has salido del programa. XAO PESCAO ");

                    break;

                default:
                    System.out.println("Escribe un numero del 1 al 9");
                    throw new AssertionError();

            }
        }
    }
}
