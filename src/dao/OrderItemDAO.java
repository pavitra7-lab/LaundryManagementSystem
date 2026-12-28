package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.OrderItem;

public class OrderItemDAO {

    public boolean add(OrderItem i) throws SQLException {
        String sql = "INSERT INTO order_items (order_id, service_id, weight_kg, subtotal) "
                   + "VALUES (?, ?, ?, ?)";
        return execute(sql, i.getOrderId(), i.getServiceId(),
                       i.getWeightKg(), i.getSubtotal());
    }

    // All items in one order (hidden if the order is soft deleted)
    public List<OrderItem> viewByOrder(int orderId) throws SQLException {
        String sql = "SELECT i.* FROM order_items i "
                   + "JOIN orders o ON i.order_id = o.order_id "
                   + "WHERE i.order_id = ? AND o.is_deleted = FALSE";
        List<OrderItem> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new OrderItem(rs.getInt("item_id"),
                            rs.getInt("order_id"),
                            rs.getInt("service_id"),
                            rs.getDouble("weight_kg"),
                            rs.getDouble("subtotal")));
                }
            }
        }
        return list;
    }

    public boolean update(OrderItem i) throws SQLException {
        String sql = "UPDATE order_items SET service_id = ?, weight_kg = ?, subtotal = ? "
                   + "WHERE item_id = ?";
        return execute(sql, i.getServiceId(), i.getWeightKg(),
                       i.getSubtotal(), i.getItemId());
    }

    private boolean execute(String sql, Object... values) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            for (int n = 0; n < values.length; n++) {
                ps.setObject(n + 1, values[n]);
            }
            return ps.executeUpdate() > 0;
        }
    }
}