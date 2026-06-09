/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.modelo;

/**
 *
 * @author mantonia.agumig
 */
public class PedidoProducto {

    private int numPedido;
    private int codProducto;
    private int cantidad;
    private double total;

    public PedidoProducto() {
    }

    public PedidoProducto(int numPedido, int codProducto, int cantidad, double total) {
        this.numPedido = numPedido;
        this.codProducto = codProducto;
        this.cantidad = cantidad;
        this.total = total;
    }

    public int getNumPedido() {
        return numPedido;
    }

    public void setNumPedido(int numPedido) {
        this.numPedido = numPedido;
    }

    public int getCodProducto() {
        return codProducto;
    }

    public void setCodProducto(int codProducto) {
        this.codProducto = codProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "PedidoProducto{" +
                "numPedido=" + numPedido +
                ", codProducto=" + codProducto +
                ", cantidad=" + cantidad +
                ", total=" + total +
                '}';
    }
}
