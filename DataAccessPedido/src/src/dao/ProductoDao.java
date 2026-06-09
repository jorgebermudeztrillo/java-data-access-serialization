/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.dao;

/**
 * @author jorge.bertri
 */
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

import java.util.List;

import src.conexion.ConexionBD;

import java.sql.Statement;
import java.util.ArrayList;

import src.modelo.Producto;

public class ProductoDao {

    public boolean insertar(Producto p) throws SQLException {

        String sql = "INSERT INTO productos (Descripcion,PrecioUnidad) VALUES (?,?);";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, p.getDescripcion());
            ps.setDouble(2, p.getPrecioUnidad());

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    p.setCodProducto(rs.getInt(1));
                }
            }

            int filasAfectadas = ps.executeUpdate();

            return filasAfectadas > 0;

        }
    }

    public static List<Producto> listar() throws SQLException {

        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT  CodProducto,Descripcion,PrecioUnidad  FROM productos;";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Producto p = new Producto();
                p.setCodProducto(rs.getInt("CodProducto"));
                p.setDescripcion(rs.getString("Descripcion"));
                p.setPrecioUnidad(rs.getDouble("PrecioUnidad"));

                lista.add(p);
            }
        }
        return lista;
    }

    public Producto bucarPorID(int id) throws SQLException {

        String sql = "SELECT CodProducto, Descripcion, PrecioUnidad FROM productos WHERE CodProducto = ?";
        Producto p = null;

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    p = new Producto();
                    p.setCodProducto(rs.getInt(1));
                    p.setDescripcion(rs.getString(2));
                    p.setPrecioUnidad(rs.getDouble(3));
                }
            }
        }
        return p;
    }

    public static boolean modificar(Producto p) throws SQLException {

        String sql = "UPDATE productos SET Descripcion=?,PrecioUnidad=? WHERE CodProducto =? ";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getDescripcion());
            ps.setDouble(2, p.getPrecioUnidad());
            ps.setInt(3, p.getCodProducto());

            int filasAfec = ps.executeUpdate();

            return filasAfec > 0;
        }

    }

    public static boolean eliminar(int id) throws SQLException {

        String sqlPedidosProducto = "DELETE FROM pedidosproductos WHERE CodProducto=?";
        String sqlProducto = "DELETE FROM productos WHERE CodProducto=?";

        Connection con = null;
        PreparedStatement psProducto = null;
        PreparedStatement psPedidosProducto = null;

        try {

            con = ConexionBD.conectar();
            con.setAutoCommit(false);

            psPedidosProducto = con.prepareStatement(sqlPedidosProducto);
            psPedidosProducto.setInt(1, id);
            psPedidosProducto.executeUpdate();

            psProducto = con.prepareStatement(sqlProducto);
            psProducto.setInt(1, id);
            int filasAfecProd = psProducto.executeUpdate();

            con.commit();

            return filasAfecProd > 0;

        } catch (Exception e) {
            if (con != null) {
                con.rollback();
            }
            throw e;
        } finally {
            if (psPedidosProducto != null) {
                psPedidosProducto.close();
            }
            if (psProducto != null) {
                psProducto.close();
            }
            if (con != null) {
                con.setAutoCommit(true);
                con.close();
            }
        }
    }

    //-------------------------------------- PRODUCTOS QUE APARECEN EN PEDIDOS -------------------------------------
    public static List<Producto> productosEnPedidos() throws SQLException {
        List<Producto> lista = new ArrayList();

        String sql = "    SELECT pct.*   \n"
                + "    FROM productos pct\n"
                + "    INNER JOIN pedidosproductos pp on pct.CodProducto = pp.CodProducto\n"
                + "    INNER JOIN pedidos p on p.NumPedido = pp.NumPedido ";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Producto p = new Producto();

                p.setCodProducto(rs.getInt("CodProducto"));
                p.setDescripcion(rs.getString("Descripcion"));
                p.setPrecioUnidad(rs.getDouble("PrecioUnidad"));

                lista.add(p);
            }
        }
        return lista;
    }

    //-------------------------------------- PRODUCTOS NUNCA PEDIDOS -------------------------------------
    public static List<Producto> productosNuncaPedidos() throws SQLException {

        List<Producto> lista = new ArrayList<>();

        String sql = "SELECT * FROM productos \n"
                + "WHERE CodProducto NOT IN (SELECT CodProducto FROM pedidosproductos)";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Producto p = new Producto();

                p.setCodProducto(rs.getInt("CodProducto"));
                p.setDescripcion(rs.getString("Descripcion"));
                p.setPrecioUnidad(rs.getDouble("PrecioUnidad"));

                lista.add(p);
            }
        }
        return lista;
    }

    //-------------------------------------- PRODUCTOS MAS VENDIDOS  -------------------------------------
    public static List<Producto> productosMasVendidos(int cantidadMinima) throws SQLException {

        List<Producto> lista = new ArrayList<>();

        String sql = "SELECT p.Descripcion FROM productos p INNER JOIN pedidosproductos pp on p.CodProducto = pp.CodProducto WHERE pp.Cantidad > ?";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cantidadMinima);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Producto p = new Producto();
                    p.setDescripcion(rs.getString("Descripcion"));
                    lista.add(p);
                }
            }

        }
        return lista;
    }

    //-------------------------------------- PRODUCTOS CUYO PRECIO ESTA POR ENCIMA DE LA MEDIA  -------------------------------------
    public static List<Producto> productosPorEncimaDeLaMedia() throws SQLException {

        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT CodProducto, Descripcion, PrecioUnidad\n"
                + "FROM productos\n"
                + "WHERE PrecioUnidad > (SELECT AVG(PrecioUnidad) FROM productos);";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Producto p = new Producto();

                p.setCodProducto(rs.getInt("CodProducto"));
                p.setDescripcion(rs.getString("Descripcion"));
                p.setPrecioUnidad(rs.getDouble("PrecioUnidad"));

                lista.add(p);
            }
        }
        return lista;
    }

    //-------------------------------------- INGRESOS GENERADOS POR CADA PRODUCTO  -------------------------------------
    public static List<Producto> ingresosPorProducto(double minimoIngresos) throws SQLException {

        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT p.CodProducto, p.Descripcion, p.PrecioUnidad, SUM(pp.Cantidad * pp.Total) AS IngresosTotales "
                + "FROM productos p "
                + "INNER JOIN pedidosproductos pp ON p.CodProducto = pp.CodProducto "
                + "GROUP BY p.CodProducto, p.Descripcion, p.PrecioUnidad "
                + "HAVING SUM(pp.Cantidad * pp.Total) > ?";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, minimoIngresos);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Producto p = new Producto();

                    p.setCodProducto(rs.getInt("CodProducto"));
                    p.setDescripcion(rs.getString("Descripcion"));
                    p.setPrecioUnidad(rs.getDouble("PrecioUnidad"));

                    double ingresos = rs.getDouble("IngresosTotales");
                    System.out.println("Producto: " + p.getDescripcion() + " - Ingresos: " + ingresos);

                    lista.add(p);
                }
            }
        }
        return lista;
    }

}
