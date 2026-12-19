package in.kce.wad.dao;

import java.sql.*;
import java.util.*;
import java.security.SecureRandom;
import java.security.MessageDigest;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

import in.kce.wad.model.User;
import in.kce.wad.util.DBUtil;

public class UserDAO {

    private byte[] hash(String password, byte[] salt) {
        try {
            PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(), salt, 600000, 256);

            return SecretKeyFactory
                .getInstance("PBKDF2WithHmacSHA256")
                .generateSecret(spec).getEncoded();

        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    private String encodePassword(String password) {

        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        return Base64.getEncoder().encodeToString(salt)
            + ":" + Base64.getEncoder()
            .encodeToString(hash(password, salt));
    }

    public boolean register(User u) throws SQLException {

        String sql = "INSERT INTO placement_users "
            + "(username,password,email,cgpa,skills,company,role) "
            + "VALUES (?,?,?,?,?,?,?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, encodePassword(u.getPassword()));
            ps.setString(3, u.getEmail());
            ps.setDouble(4, u.getCgpa());
            ps.setString(5, u.getSkills());
            ps.setString(6, u.getCompany());
            ps.setString(7, u.getRole());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

        	if (e.getErrorCode() == 1062) {
                return false;
            }

            throw e;
        }
    }

    public boolean login(String username, String password)
            throws SQLException {

        String sql = "SELECT password FROM placement_users "
                   + "WHERE username=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String[] parts =
                        rs.getString("password").split(":");

                    if (parts.length != 2) {
                        return false;
                    }

                    byte[] salt = Base64.getDecoder()
                        .decode(parts[0]);

                    byte[] saved = Base64.getDecoder()
                        .decode(parts[1]);

                    return MessageDigest.isEqual(
                        saved, hash(password, salt));
                }

                return false;
            }
        }
    }

    public List<User> getAllUsers() throws SQLException {

        List<User> users = new ArrayList<>();

        String sql = "SELECT id,username,email,cgpa,skills,"
            + "company,role,created_at "
            + "FROM placement_users ORDER BY id";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User u = new User();

                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setEmail(rs.getString("email"));
                u.setCgpa(rs.getDouble("cgpa"));
                u.setSkills(rs.getString("skills"));
                u.setCompany(rs.getString("company"));
                u.setRole(rs.getString("role"));
                u.setCreatedAt(rs.getString("created_at"));

                users.add(u);
            }
        }

        return users;
    }
}