/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.dao;

import src.modelo.Producto;
import src.modelo.Pedido;
import src.modelo.PedidoProducto;
import src.modelo.Proveedor;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import src.modelo.Proveedor;

/**
 * @author jorge.bertri
 */
public class Menu {

    static Scanner sc = new Scanner(System.in);
    //Puedo instanciar estáticamente (static) un objeto de cualquier Dao para luego llamar a los metodos mas fácilmente poniendo solo el nombre de la instancia y ya
    static PedidoProductoDao ppd = new PedidoProductoDao();
    static ProveedorDao proD = new ProveedorDao();

    public static void main(String[] args) {
        int opcion = 0;
        do {
            System.out.println("Elige una opcion para ver sus métodos:\n"
                    + "- 1. ProductoDao\n"
                    + "- 2. PedidoProductoDao\n"
                    + "- 3. PedidoDao\n"
                    + "- 4. ProveedorDao\n"
                    + "- 5. Salir");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    int opcion1 = 0;
                    do {

                        System.out.println("Elige un método:\n" + "- 1. Insertar\n" + "- 2. Listar\n" + "- 3. Bucar Por ID\n" + "- 4. Modificar\n" + "- 5. Eliminar \n" + "- 6. Productos En Pedidos\n" + "- 7. Productos Nunca Pedidos\n" + "- 8. Productos Mas Vendidos\n" + "- 9. Productos Por Encima De La Media\n" + "- 10. Ingresos Por Producto\n" + "- 11. Salir");

                        opcion1 = sc.nextInt();

                        switch (opcion1) {

                            case 1:
                                Producto p = new Producto("Libro: La Sombra Del Viento, Carlos Ruiz Zafón", 19.99);

                                try {
                                    ProductoDao pd = new ProductoDao();
                                    boolean esExitosa = pd.insertar(p);

                                    System.out.println("¿Inserción exitosa? " + esExitosa);

                                } catch (SQLException e) {
                                    e.getErrorCode();
                                    e.getMessage();
                                    e.printStackTrace();
                                }

                                break;
                            case 2:
                                try {
                                    List<Producto> lista = ProductoDao.listar();
                                    for (Producto producto : lista) {
                                        System.out.println(producto);
                                    }
                                } catch (SQLException e) {
                                    e.getErrorCode();
                                    e.getMessage();
                                    e.printStackTrace();
                                }

                                break;
                            case 3:
                                ProductoDao pd = new ProductoDao();
                                try {

                                    Producto pEncontrado = pd.bucarPorID(2);
                                    System.out.println(pEncontrado);

                                } catch (SQLException e) {
                                    e.getErrorCode();
                                    e.getMessage();
                                    e.printStackTrace();
                                }

                                break;
                            case 4:
                                try {
                                    Producto pModificar = new Producto(4, "La Paciente Silenciosa,Alex Michaelides ", 16.99);
                                    boolean esExitosa = ProductoDao.modificar(pModificar);
                                    if (esExitosa) {
                                        System.out.println("Modificación completada " + esExitosa);
                                    }

                                } catch (SQLException e) {
                                    e.getErrorCode();
                                    e.getMessage();
                                    e.printStackTrace();
                                }

                                break;
                            case 5:
                                try {
                                    boolean esExitosa = ProductoDao.eliminar(6);
                                    if (esExitosa) {
                                        System.out.println("¿Eliminación completada? " + esExitosa);
                                    }
                                } catch (SQLException e) {
                                    e.getErrorCode();
                                    e.getMessage();
                                    e.printStackTrace();
                                }
                                break;
                            case 6:

                                try {
                                    List<Producto> listaProd = ProductoDao.productosEnPedidos();
                                    for (Producto producto : listaProd) {
                                        System.out.println(producto);
                                    }

                                } catch (SQLException e) {
                                    e.getErrorCode();
                                    e.getMessage();
                                    e.printStackTrace();
                                }
                                break;
                            case 7:

                                try {
                                    List<Producto> listaProd2 = ProductoDao.productosNuncaPedidos();
                                    for (Producto producto : listaProd2) {
                                        System.out.println(producto);
                                    }

                                } catch (SQLException e) {
                                    e.getErrorCode();
                                    e.getMessage();
                                    e.printStackTrace();
                                }
                                break;
                            case 8:
                                try {
                                    List<Producto> listaProd3 = ProductoDao.productosMasVendidos(2);
                                    for (Producto producto : listaProd3) {
                                        System.out.println(producto);
                                    }

                                } catch (SQLException e) {
                                    e.getErrorCode();
                                    e.getMessage();
                                    e.printStackTrace();
                                }

                                break;
                            case 9:
                                try {
                                    List<Producto> listaProd4 = ProductoDao.productosPorEncimaDeLaMedia();
                                    for (Producto producto : listaProd4) {
                                        System.out.println(producto);
                                    }

                                } catch (SQLException e) {
                                    e.getErrorCode();
                                    e.getMessage();
                                    e.printStackTrace();
                                }

                                break;
                            case 10:
                                try {
                                    List<Producto> ingresos = ProductoDao.ingresosPorProducto(3.00);
                                    for (Producto producto : ingresos) {
                                        System.out.println(producto);
                                    }

                                } catch (SQLException e) {
                                    e.getErrorCode();
                                    e.getMessage();
                                    e.printStackTrace();
                                }

                                break;
                            case 11:
                                System.out.println("Saliendo del menú ProductoDao");
                                break;
                            default:
                                System.out.println("Opción no válida");
                                break;
                        }

                    } while (opcion1 != 11);

                    break;
                case 2:
                    int opcion2 = 0;

                    do {
                        System.out.println("- 1. Insertar Pedido Con Productos\n" + "- 2.Modificar\n" + "- 3.Eliminar\n" + "- 4.Listar Por Pedido\n" + "- 5.Salir");
                        opcion2 = sc.nextInt();
                        switch (opcion2) {
                            case 1:
                                try {
                                    Pedido p2 = new Pedido("08/07/2025", 3);
                                    List<PedidoProducto> pddList = new ArrayList<>();
                                    
                                    pddList.add(new PedidoProducto(0, 1, 3, 4.99));
                                    pddList.add(new PedidoProducto(0, 2, 5, 7.55));
                                    pddList.add(new PedidoProducto(0, 4, 8, 20.5));
                                 
                                    ppd.insertarPedidoConProductos(p2, pddList);
                                } catch (SQLException e) {
                                    e.printStackTrace();
                                    e.getMessage();
                                }

                                break;
                            case 2:

                                try {
                                    PedidoProducto ppd2 = new PedidoProducto(2, 01, 5, 8.99);

                                    boolean esExitoso = ppd.modificar(ppd2);
                                    if (esExitoso) {
                                        System.out.println("¿Modificación extisosa? " + esExitoso);
                                    }

                                } catch (SQLException e) {
                                    e.printStackTrace();
                                    e.getMessage();
                                }

                                break;
                            case 3:

                                try {
                                    PedidoProducto ppd2 = new PedidoProducto(2, 01, 5, 8.99);
                                    boolean esExitoso = ppd.eliminar(2, 01);
                                    if (esExitoso) {
                                        System.out.println("¿Eliminación completa? " + esExitoso);
                                    }

                                } catch (SQLException e) {
                                    e.printStackTrace();
                                    e.getMessage();
                                }
                                break;
                            case 4:
                                try {

                                    List<PedidoProducto> listaPP = ppd.listarPorPedido(1);
                                    for (PedidoProducto pedidoProducto : listaPP) {
                                        System.out.println(pedidoProducto);
                                    }

                                } catch (SQLException e) {
                                    e.printStackTrace();
                                    e.getMessage();
                                }
                                break;
                            case 5:
                                System.out.println("Saliendo del menú PeidoProductoDao");

                                break;
                            default:
                                System.out.println("Opción no valida, ingresa un número del 1 al 5");
                                break;
                        }

                    } while (opcion2 != 5);

                    break;
                case 3:

                    int opcion3 = 0;
                    do {
                        System.out.println("- 1. Insertar Pedido Con Productos\n" + "- 2. Salir");
                        opcion3 = sc.nextInt();
                        switch (opcion3) {
                            case 1:
                                Pedido p = new Pedido("09/12/2025", 4);

                                List<PedidoProducto> listaPP = new ArrayList<>();
                                PedidoProducto pp = new PedidoProducto(3, 4, 10, 16.99);
                                PedidoProducto pp2 = new PedidoProducto(1, 5, 1, 12.99);
                                PedidoProducto pp3 = new PedidoProducto(5, 8, 15, 31.99);
                                listaPP.add(pp);
                                listaPP.add(pp2);
                                listaPP.add(pp3);

                                break;
                            case 2:
                                System.out.println("Has salido de PedidoDao");
                                break;
                            default:
                                System.out.println("Elije una opcion entre 1-2");
                        }

                    } while (opcion3 != 2);

                    break;
                case 4:
                    int opcion4 = 0;
                    do {
                        System.out.println("- 1. Insertar \n" + "- 2. Listar\n" + "- 3. Actualizar\n" + "- 4. Eliminar\n" + "- 5. Salir");
                        opcion4 = sc.nextInt();
                        switch (opcion4) {
                            case 1:
                                Proveedor p = new Proveedor("La Casa Del Libro", "Avenida de la lectura 6", "Madrid");
                                ProveedorDao pd = new ProveedorDao();
                                try {
                                    pd.insertar(p);

                                } catch (SQLException e) {
                                    e.getCause();
                                    e.getMessage();
                                    e.printStackTrace();
                                }

                                break;
                            case 2:
                                ProveedorDao pd2 = new ProveedorDao();
                                try {
                                    ArrayList<Proveedor> listaProv = pd2.listar();
                                    for (Proveedor proveedor : listaProv) {
                                        System.out.println(proveedor);
                                    }
                                } catch (SQLException e) {
                                    e.getCause();
                                    e.getMessage();
                                    e.printStackTrace();
                                }

                                break;
                            case 3:
                                Proveedor p2 = new Proveedor(4, "LibroNET", "Plaza de la Virgencilla", "Burgos");
                                try {
                                    boolean esExitosa = proD.actualizar(p2);
                                } catch (SQLException e) {
                                    e.getCause();
                                    e.getMessage();
                                    e.printStackTrace();
                                }

                                break;
                            case 4:
                                try {
                                    proD.eliminar(4);
                                } catch (SQLException e) {
                                    e.getCause();
                                    e.getMessage();
                                    e.printStackTrace();
                                }

                                break;
                            case 5:
                                System.out.println("Has salido de ProveedorDao");
                                break;
                            default:
                                throw new AssertionError();
                        }

                    } while (opcion4 != 5);

                    break;
                case 5:
                    System.out.println("Saliendo del Programa");
                    break;
                default:
                    System.out.println("Opción no valida, intentelo de nuevo");
                    break;
            }
        } while (opcion != 5);

    }
}
