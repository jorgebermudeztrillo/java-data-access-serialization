
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;

public class ListadoProductos implements Serializable {

    //------------------------- Atributos -------------------------
    private ArrayList<Producto> listadoProductos;

    //------------------------- Contructor -------------------------
    public ListadoProductos() {
        this.listadoProductos = new ArrayList<>();
    }

    //------------------------- Getter And Setter -------------------------
    public ArrayList<Producto> getListadoProductos() {
        return listadoProductos;
    }

    public void setListadoProductos(ArrayList<Producto> listadoProductos) {
        this.listadoProductos = listadoProductos;
    }

    //------------------------- Methods -------------------------
    public void anadirProducto(Producto p) {

        Producto existente = buscarProductoDisponiblePorNombre(p.getNombreProducto());

        if (existente != null) {
            // Incrementamos la cantidad del producto que ya está en la lista
            existente.setCantidadDisponible(existente.getCantidadDisponible() + p.getCantidadDisponible());
            System.out.println("Cantidad del producto actualizada correctamente :)");
        } else {
            // Producto nuevo, se añade a la lista
            listadoProductos.add(p);
            System.out.println("Producto añadido correctamente :)");
        }
    }

    public void mostrarListaProductos(){
        for (Producto listadoProducto : listadoProductos) {
            System.out.println(listadoProducto);
        }

    }

    public Producto buscarProductoDisponiblePorNombre(String nombreProducto) {

        for (Producto lp : listadoProductos) {
            if (lp.getNombreProducto().equals(nombreProducto) && lp.getCantidadDisponible() > 0) {
                System.out.println("El producto  se encontró :)");
                System.out.println(lp);
                return lp;
            }
        }



        System.out.println("El producto no se encontró:(");
        return null;

    }

    public void ordenarProductosPorPrecio() {

        int n = listadoProductos.size();
        
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (listadoProductos.get(j).getPrecio() > listadoProductos.get(j + 1).getPrecio()) {
                    // Intercambiar productos[j] y productos[j+1]
                    Producto temp = listadoProductos.get(j);
                    listadoProductos.set(j, listadoProductos.get(j + 1));
                    listadoProductos.set(j + 1, temp);
                }
            }
        }

        // Mostrar productos ordenados
        for (Producto p : listadoProductos) {
            System.out.println(p);
        }
        
        

//  public void ordenarPrecio(){
//
//productos.sort(Comparator.comparingDouble(Producto::getPrecio).reversed());
//
//      for (Producto producto : productos) {
//
//          System.out.println(producto);
//
//      }
//  }
 

    }

    public void actualizarFicheroProductos() {

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("./data/productos.ser"))) {

            oos.writeObject(oos);

        } catch (IOException e) {
            e.printStackTrace(System.err);
            e.getMessage();
        }

    }

    public void cargarProductos() {

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("./data/productos.ser"))) {

            listadoProductos = (ArrayList<Producto>) ois.readObject();

        } catch (ClassNotFoundException e) {
            e.printStackTrace(System.err);
            e.getMessage();

        } catch (IOException e) {
            e.printStackTrace(System.err);
            e.getMessage();

        }

    }

    //------------------------- To String -------------------------
    @Override
    public String toString() {
        return "ListadoProductos{"
                + "listadoProductos=" + listadoProductos
                + '}';
    }
}
