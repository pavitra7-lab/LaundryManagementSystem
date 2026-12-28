package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Customer;

public class CustomerDAO {

    public boolean add(Customer c) throws SQLException {
        String sql = "INSERT INTO customers (name, phone, address) VALUES (?, ?, ?)";
        return execute(sql, c.getName(), c.getPhone(), c.getAddress());
    }

    public List<Customer> viewAll() throws SQLException {
        return search("");
    }

    public List<Customer> search(String keyword) throws SQLException {
        String sql = "SELECT * FROM customers WHERE is_deleted = FALSE "
                   + "AND (name LIKE ? OR phone LIKE ?)";
        List<Customer> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Customer(rs.getInt("customer_id"), rs.getString("name"),
                            rs.getString("phone"), rs.getString("address")));
                }
            }
        }
        return list;
    }

    public boolean update(Customer c) throws SQLException {
        String sql = "UPDATE customers SET name = ?, phone = ?, address = ? "
                   + "WHERE customer_id = ? AND is_deleted = FALSE";
        return execute(sql, c.getName(), c.getPhone(), c.getAddress(), c.getCustomerId());
    }

    public boolean softDelete(int customerId) throws SQLException {
        String sql = "UPDATE customers SET is_deleted = TRUE WHERE customer_id = ?";
        return execute(sql, customerId);
    }

    // Shared by add, update and softDelete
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