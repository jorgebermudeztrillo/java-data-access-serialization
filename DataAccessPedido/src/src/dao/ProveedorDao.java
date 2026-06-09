/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.dao;

import src.conexion.ConexionBD;

import java.sql.Statement;

import src.modelo.Proveedor;

import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;



/**
 * @author jorge.bertri
 */
public class ProveedorDao {

    public  void insertar(Proveedor p) throws SQLException {

        String sql = "INSERT INTO proveedores (NomProveedor, DirProveedor, Localidad) VALUES (?, ?, ?)";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = ConexionBD.conectar();
            con.setAutoCommit(false);

            ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, p.getNomProveedor());
            ps.setString(2, p.getDirProveedor());
            ps.setString(3, p.getLocalidad());

            ps.executeUpdate();

            rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);
                p.setCodProveedor(id);
            }

            con.commit();

        } catch (SQLException e) {
            if (con != null) {
                con.rollback();
            }
            throw e;

        } finally {
            if (rs != null) {
                rs.close();
            }
            if (ps != null) {
                ps.close();
            }
            if (con != null) {
                con.setAutoCommit(true);
                con.close();
            }
        }
    }

    public ArrayList<Proveedor> listar() throws SQLException {

        ArrayList<Proveedor> listaProv = new ArrayList<>();
        String sql = "SELECT CodProveedor ,NomProveedor,DirProveedor,Localidad FROM PROVEEDORES; ";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Proveedor p = new Proveedor();
                p.setCodProveedor(rs.getInt("CodProveedor"));
                p.setNomProveedor(rs.getString("NomProveedor"));
                p.setDirProveedor(rs.getString("DirProveedor"));
                p.setLocalidad(rs.getString("Localidad"));

                listaProv.add(p);
            }
        }
        return listaProv;
    }

    public boolean actualizar(Proveedor p) throws SQLException {

        String sql = "UPDATE proveedores SET NomProveedor=?,DirProveedor=?,Localidad=? WHERE CodProveedor=?;";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNomProveedor());
            ps.setString(2, p.getDirProveedor());
            ps.setString(3, p.getLocalidad());
            ps.setInt(4, p.getCodProveedor());


            int filasAfectadas = ps.executeUpdate();
          return filasAfectadas >0;
        }
    }

    public boolean eliminar (int id) throws SQLException{


        String sql = "DELETE FROM proveedores WHERE CodProveedor =?";

        try (Connection con = ConexionBD.conectar();
        PreparedStatement ps = con.prepareStatement(sql)){

            ps.setInt(1,id);

            int filasAfectadas = ps.executeUpdate();
          return filasAfectadas >0;
        }
    }
    
    
}
