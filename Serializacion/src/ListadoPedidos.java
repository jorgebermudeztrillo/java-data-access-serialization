/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import javax.tools.FileObject;

/**
 *
 * @author jorge.bertri
 */
public class ListadoPedidos implements Serializable{

    //----------------------------------  Atributos ---------------------------------
    private ArrayList<Pedido> listaPedidos;

    //----------------------------------  Constructor ---------------------------------
    public ListadoPedidos() {
        this.listaPedidos = new ArrayList<>();
    }

    //----------------------------------  GetterAndSetter ---------------------------------
    public ArrayList<Pedido> getListaPedidos() {
        return listaPedidos;
    }

    public void setListaPedidos(ArrayList<Pedido> listaPedidos) {
        this.listaPedidos = listaPedidos;
    }

    //----------------------------------  Methods ---------------------------------
    public void anadirPedido(Pedido p) {

        if (p!=null) {
            listaPedidos.add(p);
            System.out.println("Se ha añadido el Pedido :)");
            for (Pedido listaPedido : listaPedidos) {
                System.out.println("Lista de Pedidos: ");
                System.out.println(listaPedido);
            }
        }else {
            System.out.println("Error. No se ha podido añadir el producto");
        }

    }
    
    
    
    public void mostrarPedidosPorCliente(int idCliente){
        
        for (Pedido lp : listaPedidos) {
            if (lp.getIdCliente() == idCliente) {
                System.out.println(lp);
            }
        }
    }
    
    public void actualizarEstadoPedido(int idPedido, Estado nuevoEstado){
            
            for (Pedido lp : listaPedidos) {
                if (lp.getIdPedido()==idPedido) {
                    lp.setEstado(nuevoEstado);
                    System.out.println(lp);
                }
        }     
    }
            
    public void actualizarFicheroPedidos(){
        
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream ("./data/pedidos.ser"))){
        
            oos.writeObject(listaPedidos);
            
            
        } catch (IOException e) {
            e.printStackTrace(System.err);
            e.getMessage();
                    
        }
    }
    
    
    public void cargarPedido(){
        
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("./data/pedidos.ser")) )  {
            
            listaPedidos = (ArrayList<Pedido>) ois.readObject();
            
        }catch(ClassNotFoundException e){
           e.getMessage();
           e.printStackTrace(System.err);
        
       } catch (IOException e) {
            
            e.getMessage();
            e.printStackTrace(System.err);
            
            
        }
        
        
    }
    
    
    

    //----------------------------------  To String ---------------------------------
}
