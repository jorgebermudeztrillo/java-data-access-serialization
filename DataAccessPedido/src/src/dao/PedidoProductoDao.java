/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.dao;

import src.conexion.ConexionBD;

import java.sql.Connection;

import src.modelo.PedidoProducto;
import src.modelo.Pedido;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * @author jorge.bertri
 */
public class PedidoProductoDao {

    public void insertarPedidoConProductos(Pedido p, List<PedidoProducto> l) throws SQLException {

        Connection con = null;
        PreparedStatement psPedido = null;
        PreparedStatement psDetalle = null;
        ResultSet rs = null;

        String sqlPedido = "INSERT INTO pedidos (Fecha, CodProveedor)VALUES (?,?)";

        String sqlDetalle = "INSERT INTO pedidosproductos (NumPedido, CodProducto,Cantidad,Total)VALUES (?,?,?,?)";

        try {

            con = ConexionBD.conectar();
            con.setAutoCommit(false);

            psPedido = con.prepareStatement(sqlPedido, Statement.RETURN_GENERATED_KEYS);
            psPedido.setDate(1, p.getFecha());
            psPedido.setInt(2, p.getCodProveedor());

            psPedido.executeUpdate();

            rs = psPedido.getGeneratedKeys();

            if (rs.next()) {
                int numPedido = rs.getInt(1);
                p.setNumPedido(numPedido);
                psDetalle = con.prepareStatement(sqlDetalle);

                for (PedidoProducto pedidoProducto : l) {

                    psDetalle.setInt(1, numPedido);
                    psDetalle.setInt(2, pedidoProducto.getCodProducto());
                    psDetalle.setInt(3, pedidoProducto.getCantidad());
                    psDetalle.setDouble(4, pedidoProducto.getTotal());

                    psDetalle.executeUpdate();

                }
            }

            con.commit();

        } catch (SQLException e) {
            if (con != null) {
                con.rollback();
            }
            throw e;

        } finally {
            if (rs!=null) {
                rs.close();
            }
            if (psDetalle != null) {
                psDetalle.close();
            }
            if (psPedido != null) {
                psPedido.close();
            }
            if (con != null) {
                con.setAutoCommit(true);
                con.close();
                
            }
        }
    }

    public boolean modificar(PedidoProducto pp) throws SQLException {

        String sql = "UPDATE pedidosproductos SET Cantidad=?, Total=? WHERE NumPedido  =? AND CodProducto =?; ";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, pp.getCantidad());
            ps.setDouble(2, pp.getTotal());
            ps.setInt(3, pp.getNumPedido());
            ps.setInt(4, pp.getCodProducto());

            int filasAfec = ps.executeUpdate();

            return filasAfec > 0;
        }
    }

    public boolean eliminar(int numeroPedido, int codProducto) throws SQLException {

        String sql = "DELETE FROM pedidosproductos WHERE numeroPedido =? AND codProducto =?;";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, numeroPedido);
            ps.setInt(2, codProducto);

            int filasAfec = ps.executeUpdate();
            return filasAfec > 0;

        }

    }

    public ArrayList<PedidoProducto> listarPorPedido(int numeroPedido) throws SQLException {

        ArrayList<PedidoProducto> lista = new ArrayList<>();
        String sql = "SELECT NumPedido,CodProducto ,Cantidad,Total FROM pedidosproductos WHERE NumPedido =?";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, numeroPedido);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    PedidoProducto pp = new PedidoProducto();
                    pp.setNumPedido(rs.getInt("NumPedido"));
                    pp.setCodProducto(rs.getInt("CodProducto"));
                    pp.setCantidad(rs.getInt("Cantidad"));
                    pp.setTotal(rs.getDouble("Total"));

                    lista.add(pp);
                }
            }
        }

        return lista;
    }

}
