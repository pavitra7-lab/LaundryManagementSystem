package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Service;

public class ServiceDAO {

    public boolean add(Service s) throws SQLException {
        String sql = "INSERT INTO services (service_name, price_per_kg) VALUES (?, ?)";
        return execute(sql, s.getServiceName(), s.getPricePerKg());
    }

    public List<Service> viewAll() throws SQLException {
        return search("");
    }

    public List<Service> search(String keyword) throws SQLException {
        String sql = "SELECT * FROM services WHERE is_deleted = FALSE "
                   + "AND service_name LIKE ?";
        List<Service> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Service(rs.getInt("service_id"),
                            rs.getString("service_name"),
                            rs.getDouble("price_per_kg")));
                }
            }
        }
        return list;
    }

    public boolean update(Service s) throws SQLException {
        String sql = "UPDATE services SET service_name = ?, price_per_kg = ? "
                   + "WHERE service_id = ? AND is_deleted = FALSE";
        return execute(sql, s.getServiceName(), s.getPricePerKg(), s.getServiceId());
    }

    public boolean softDelete(int serviceId) throws SQLException {
        String sql = "UPDATE services SET is_deleted = TRUE WHERE service_id = ?";
        return execute(sql, serviceId);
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