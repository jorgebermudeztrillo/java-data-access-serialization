/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.modelo;

/**
 *
 * @author mantonia.agumig
 */
public class Proveedor {

    private int codProveedor;
    private String nomProveedor;
    private String dirProveedor;
    private String localidad;

    public Proveedor() {
    }

    public Proveedor( String nomProveedor, String dirProveedor, String localidad) {
        this.nomProveedor = nomProveedor;
        this.dirProveedor = dirProveedor;
        this.localidad = localidad;
    }
    public Proveedor(int codProveedor, String nomProveedor, String dirProveedor, String localidad) {
        this.codProveedor = codProveedor;
        this.nomProveedor = nomProveedor;
        this.dirProveedor = dirProveedor;
        this.localidad = localidad;
    }

    public int getCodProveedor() {
        return codProveedor;
    }

    public void setCodProveedor(int codProveedor) {
        this.codProveedor = codProveedor;
    }

    public String getNomProveedor() {
        return nomProveedor;
    }

    public void setNomProveedor(String nomProveedor) {
        this.nomProveedor = nomProveedor;
    }

    public String getDirProveedor() {
        return dirProveedor;
    }

    public void setDirProveedor(String dirProveedor) {
        this.dirProveedor = dirProveedor;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    @Override
    public String toString() {
        return "Proveedor{" +
                "codProveedor=" + codProveedor +
                ", nomProveedor='" + nomProveedor + '\'' +
                ", dirProveedor='" + dirProveedor + '\'' +
                ", localidad='" + localidad + '\'' +
                '}';
    }
}
