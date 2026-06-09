/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.modelo;

/**
 * @author mantonia.agumig
 */
public class Producto {

    private int codProducto;
    private String descripcion;
    private double precioUnidad;

    public Producto() {
    }

    public Producto(int codProducto) {
        this.codProducto = codProducto;
    }

    public Producto(String descripcion, double precioUnidad) {
        this.descripcion = descripcion;
        this.precioUnidad = precioUnidad;
    }


    public Producto(int codProducto, String descripcion, double precioUnidad) {
        this.codProducto = codProducto;
        this.descripcion = descripcion;
        this.precioUnidad = precioUnidad;
    }

    public int getCodProducto() {
        return codProducto;
    }

    public void setCodProducto(int codProducto) {
        this.codProducto = codProducto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecioUnidad() {
        return precioUnidad;
    }

    public void setPrecioUnidad(double precioUnidad) {
        this.precioUnidad = precioUnidad;
    }


    @Override
    public String toString() {
        return "Producto{" +
                "codProducto=" + codProducto +
                ", descripcion='" + descripcion + '\'' +
                ", precioUnidad=" + precioUnidad +
                '}';
    }
}



