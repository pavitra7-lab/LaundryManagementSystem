package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Order;

public class OrderDAO {

    public boolean add(Order o) throws SQLException {
        String sql = "INSERT INTO orders (customer_id, user_id) VALUES (?, ?)";
        return execute(sql, o.getCustomerId(), o.getUserId());
    }

    public List<Order> viewAll() throws SQLException {
        return search("");
    }

    // Search by customer name or order status
    public List<Order> search(String keyword) throws SQLException {
        String sql = "SELECT o.* FROM orders o "
                   + "JOIN customers c ON o.customer_id = c.customer_id "
                   + "WHERE o.is_deleted = FALSE "
                   + "AND (c.name LIKE ? OR o.status LIKE ?)";
        List<Order> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Order(rs.getInt("order_id"),
                            rs.getInt("customer_id"),
                            rs.getInt("user_id"),
                            rs.getTimestamp("order_date").toLocalDateTime(),
                            rs.getString("status")));
                }
            }
        }
        return list;
    }

    public boolean update(Order o) throws SQLException {
        String sql = "UPDATE orders SET customer_id = ?, status = ? "
                   + "WHERE order_id = ? AND is_deleted = FALSE";
        return execute(sql, o.getCustomerId(), o.getStatus(), o.getOrderId());
    }

    public boolean softDelete(int orderId) throws SQLException {
        String sql = "UPDATE orders SET is_deleted = TRUE WHERE order_id = ?";
        return execute(sql, orderId);
    }

    private boolean execute(String sql, Object... values) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            for (int i = 0; i < values.length; i++) {
                ps.setObject(i + 1, values[i]);
            }
            return ps.executeUpdate() > 0;
        }
    }
}