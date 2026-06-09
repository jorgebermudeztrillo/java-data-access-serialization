
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.dao;

import src.conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import src.modelo.Pedido;
import src.modelo.PedidoProducto;

import java.util.List;

/**
 *
 * @author jorge.bertri
 */
public class PedidoDao {

    public void insertarPedidoConProductos(Pedido p, List<PedidoProducto> l) throws SQLException {

        Connection con = null;
        PreparedStatement psPedido = null;
        PreparedStatement psDetalle = null;
        ResultSet rs = null;

        String sqlPedido = "INSERT INTO pedidos (Fecha, CodProveedor) VALUES (?,?) ";
        String sqlDetalle = "INSERT INTO pedidosproductos (NumPedido ,CodProducto ,Cantidad,Total) VALUES (?,?,?,?)";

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

                for (PedidoProducto producto : l) {

                    psDetalle.setInt(1, numPedido);
                    psDetalle.setInt(2, producto.getCodProducto());
                    psDetalle.setInt(3, producto.getCantidad());
                    psDetalle.setDouble(4, producto.getTotal());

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
            if (rs != null) {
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
}
