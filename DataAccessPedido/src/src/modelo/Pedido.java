/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.modelo;

/**
 * @author mantonia.agumig
 */

import java.sql.Date;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;

public class Pedido {

    private int numPedido;
    private Date fecha;
    private int codProveedor;

    public Pedido() {
    }

    public Pedido(String fecha, int codProveedor) {

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate localDate = LocalDate.parse(fecha, dtf);

        this.fecha = Date.valueOf(localDate);
        this.codProveedor = codProveedor;
    }

    public Pedido(int numPedido, Date fecha, int codProveedor) {
        this.numPedido = numPedido;
        this.fecha = fecha;
        this.codProveedor = codProveedor;
    }

    public int getNumPedido() {
        return numPedido;
    }

    public void setNumPedido(int numPedido) {
        this.numPedido = numPedido;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public int getCodProveedor() {
        return codProveedor;
    }

    public void setCodProveedor(int codProveedor) {
        this.codProveedor = codProveedor;
    }


    @Override
    public String toString() {
        return "Pedido{" +
                "numPedido=" + numPedido +
                ", fecha=" + fecha +
                ", codProveedor=" + codProveedor +
                '}';
    }
}
