package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import conexion.ConexionBD;
import modelo.dto.ProductoDTO;

public class ProductoDAO {

    // ── CREATE ────────────────────────────────────────────────────────────────
	public String registrarCompra(String documento, ProductoDTO dto) {
	    String resultado = "error";
	    ConexionBD conexion = new ConexionBD();
	    PreparedStatement ps = null;

	    try {
	        Connection conn = conexion.getConnection();
	        if (conn == null) return "no";

	        // Ajustado a tu NUEVA estructura: total_sin_desc y total_con_desc
	        String sql = "INSERT INTO compra "
	                + "(documento_cliente, nombre_producto, precio_unitario, "
	                + "cantidad, descuento, total_sin_desc, total_con_desc, mensaje_descuento) "
	                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

	        ps = conn.prepareStatement(sql);
	        ps.setString(1, documento);
	        ps.setString(2, dto.getNombreProducto());
	        ps.setDouble(3, dto.getValorUnitario());
	        ps.setInt(4, dto.getCantidad());
	        ps.setDouble(5, dto.getDescuentoPorcentaje());
	        ps.setDouble(6, dto.getTotalSinDescuento()); // total_sin_desc en la BD
	        ps.setDouble(7, dto.getTotalConDescuento()); // total_con_desc en la BD
	        ps.setString(8, dto.getMensajeDescuento());

	        ps.executeUpdate();
	        resultado = "ok";

	    } catch (SQLException e) {
	        System.out.println("Error al registrar compra: " + e.getMessage());
	    } finally {
	        try { if (ps != null) ps.close(); } catch (SQLException e) { e.printStackTrace(); }
	        conexion.desconectar();
	    }
	    return resultado;
	}

    // ── READ individual ───────────────────────────────────────────────────────
    public ProductoDTO consultarPorDocumento(String documento) {
        ProductoDTO dto = null;
        ConexionBD conexion = new ConexionBD();
        PreparedStatement ps = null;
        ResultSet rs = null;

        String sql = "SELECT * FROM compra WHERE documento_cliente = ? "
                   + "ORDER BY id DESC LIMIT 1";
        try {
            Connection conn = conexion.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, documento);
            rs = ps.executeQuery();
            if (rs.next()) {
                dto = new ProductoDTO();
                dto.setNombreProducto    (rs.getString("nombre_producto"));
                dto.setValorUnitario    (rs.getDouble("precio_unitario"));
                dto.setCantidad          (rs.getInt   ("cantidad"));
                dto.setDescuentoPorcentaje(rs.getDouble("descuento"));
                dto.setTotalSinDescuento (rs.getDouble("total_sin_desc"));
                dto.setTotalConDescuento (rs.getDouble("total_con_desc"));
                dto.setMensajeDescuento  (rs.getString("mensaje_descuento"));
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar compra: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) { e.printStackTrace(); }
            conexion.desconectar();
        }
        return dto;
    }

    // ── READ lista ────────────────────────────────────────────────────────────
    public ArrayList<ProductoDTO> consultarLista() {
        ArrayList<ProductoDTO> lista = new ArrayList<>();
        ConexionBD conexion = new ConexionBD();
        PreparedStatement ps = null;
        ResultSet rs = null;

        String sql = "SELECT * FROM compra";
        try {
            Connection conn = conexion.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                ProductoDTO dto = new ProductoDTO();
                dto.setNombreProducto    (rs.getString("nombre_producto"));
                dto.setValorUnitario    (rs.getDouble("precio_unitario"));
                dto.setCantidad          (rs.getInt   ("cantidad"));
                dto.setDescuentoPorcentaje(rs.getDouble("descuento"));
                dto.setTotalSinDescuento (rs.getDouble("total_sin_desc"));
                dto.setTotalConDescuento (rs.getDouble("total_con_desc"));
                dto.setMensajeDescuento  (rs.getString("mensaje_descuento"));
                lista.add(dto);
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar lista compras: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) { e.printStackTrace(); }
            conexion.desconectar();
        }
        return lista;
    }

    // ── DELETE ────────────────────────────────────────────────────────────────
    public String eliminar(String documento) {
        String resultado = "error";
        ConexionBD conexion = new ConexionBD();
        PreparedStatement ps = null;

        String sql = "DELETE FROM compra WHERE documento_cliente = ?";
        try {
            Connection conn = conexion.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, documento);
            ps.execute();
            resultado = "ok";
        } catch (SQLException e) {
            System.out.println("Error al eliminar compra: " + e.getMessage());
        } finally {
            try { if (ps != null) ps.close(); } catch (SQLException e) { e.printStackTrace(); }
            conexion.desconectar();
        }
        return resultado;
    }

    public ProductoDTO consultarCompraPorCliente(String documento) {
        return consultarPorDocumento(documento); 
    }

	
}