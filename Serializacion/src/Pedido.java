
import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;


public class Pedido implements Serializable {

    //------------------------- Atributos -------------------------
    private static int contadorId = 0;
    private int idPedido;
    private int idCliente;
    private ArrayList<Producto> productosPedido;
    private LocalDate fecha;
    private Estado estado;

    //------------------------- Constructor -------------------------
    public Pedido(int idCliente, String fecha, Estado estado) {
        DateTimeFormatter dft = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        this.idPedido = ++contadorId;
        this.idCliente = idCliente;
        this.productosPedido = new ArrayList<>();
        this.fecha = LocalDate.parse(fecha, dft);
        this.estado = estado;
    }

//------------------------- Getter and setters -------------------------
    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public ArrayList<Producto> getProductosPedido() {
        return productosPedido;
    }

    public void setProductosPedido(ArrayList<Producto> productosPedido) {
        this.productosPedido = productosPedido;
    }

    public int getContadorId() {
        return contadorId;
    }

    public void setContadorId(int contadorId) {
        this.contadorId = contadorId;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    //------------------------- Methods -------------------------
    public Producto bucarProductoEnPedido(int idProducto) {

        for (Producto p : productosPedido) {

            if (p.getIdProducto() == idProducto) {
                System.out.println("Prod encontrado :)");
                return p;
            }
        }
        return null;
    }

    public void anadirProducto(Producto p) {
        Producto prodExistente = bucarProductoEnPedido(p.getIdProducto());
        if (prodExistente!=null) {

            p.setCantidadDisponible(p.getCantidadDisponible()+1);
            System.out.println("Producto incremetado cantidad en 1 :)");
        }else{
         productosPedido.add(p);
              System.out.println("Producto  añadido e  cantidad en 1 :)");
        }
        

    }

    //------------------------- To Strign -------------------------
    @Override
    public String toString() {
        return "Pedido{"
                + "idPedido=" + idPedido
                + ", idCliente=" + idCliente
                + ", productosPedido=" + productosPedido
                + ", fecha=" + fecha
                + ", estado='" + estado + '\''
                + '}';
    }
}
