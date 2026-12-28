package dao;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.*;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import model.User;

public class UserDAO {

    public boolean add(User u) throws SQLException {
        String sql = "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";
        return execute(sql, u.getUsername(), hash(u.getPassword()), u.getRole());
    }

    public List<User> viewAll() throws SQLException {
        return search("");
    }

    public List<User> search(String keyword) throws SQLException {
        String sql = "SELECT * FROM users WHERE is_deleted = FALSE AND username LIKE ?";
        List<User> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new User(rs.getInt("user_id"), rs.getString("username"),
                            rs.getString("password"), rs.getString("role")));
                }
            }
        }
        return list;
    }

    public boolean update(User u) throws SQLException {
        String sql = "UPDATE users SET username = ?, role = ? "
                   + "WHERE user_id = ? AND is_deleted = FALSE";
        return execute(sql, u.getUsername(), u.getRole(), u.getUserId());
    }

    public boolean softDelete(int userId) throws SQLException {
        String sql = "UPDATE users SET is_deleted = TRUE WHERE user_id = ?";
        return execute(sql, userId);
    }

    public boolean login(String username, String password) throws SQLException {
        String sql = "SELECT 1 FROM users WHERE username = ? AND password = ? "
                   + "AND is_deleted = FALSE";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, hash(password));
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private String hash(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(
                    md.digest(password.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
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