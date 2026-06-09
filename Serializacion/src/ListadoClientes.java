import com.sun.source.tree.TryTree;

import java.io.*;
import java.util.ArrayList;

public class ListadoClientes implements Serializable {

    //------------------------- Atributos -------------------------

    private ArrayList<Cliente> listaClientes;

    //------------------------- Constructor -------------------------

    public ListadoClientes() {
        this.listaClientes = new ArrayList<>();
    }


    //------------------------- Getter and Setter -------------------------

    public ArrayList<Cliente> getListaClientes() {
        return listaClientes;
    }

    public void setListaClientes(ArrayList<Cliente> listaClientes) {
        this.listaClientes = listaClientes;
    }


    //------------------------- Methods -------------------------


    public Cliente buscarCLienteID(int idCliente) {
        for (Cliente lc : listaClientes) {
            if (lc.getIdCliente() == idCliente) {
                System.out.println("Devuelto ");
                System.out.println(lc);
                return lc;
            }
        }
        System.out.println("No se encontró al cliente ");
        return null;
    }


    public void anadirCliente(Cliente c) {
//    añadirCliente(Cliente cliente): Permite agregar un nuevo cliente al listado.

        if (buscarCLienteID(c.getIdCliente()) == null) {
            listaClientes.add(c);
            System.out.println("Se añadíó el cliente :)");
        } else {
            System.out.println("Ya existe");
        }
    }

    public void mostrarListadoClientes(){
        for (Cliente cliente : listaClientes) {
            System.out.println(cliente);
        }
    }


    public void cargarClientes() {

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("./data/clientes.ser"))) {

            listaClientes = (ArrayList<Cliente>) ois.readObject();

            System.out.println("Listado de Clientes: ");
            
            for (Cliente lc : listaClientes) {
                System.out.println(lc.toString());
            }
        } catch (FileNotFoundException e) {
            e.getMessage();
            e.printStackTrace(System.err);
        } catch (ClassNotFoundException | IOException e) {
            e.printStackTrace(System.err);
            e.getMessage();
        }
    }


    public void actualizarFicheroClientes() throws IOException {
        //    actualizarFicheroClientes(): Actualiza el archivo con la información de los clientes almacenados en el ArrayList.

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("./data/clientes.ser"))) {
            oos.writeObject(listaClientes);
        } catch (IOException e) {
            e.printStackTrace(System.err);
            e.getMessage();
        }

    }

    //------------------------- To String  -------------------------


    @Override
    public String toString() {
        return "ListadoClientes{" +
                "listaClientes=" + listaClientes +
                '}';
    }


}
