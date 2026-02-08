package digitallibrary.repository;

import digitallibrary.config.DbConfig;
import digitallibrary.domain.LibraryUser;
import digitallibrary.domain.LibraryUserFactory;
import digitallibrary.domain.Role;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcUserRepository implements UserRepository {

    @Override
    public void add(LibraryUser user) {
        String sql = "INSERT INTO users (id, name, email, role, active) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DbConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, user.getId());
            ps.setString(2, user.getName());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getRole().name());
            ps.setBoolean(5, true);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public LibraryUser findById(Long id) {
        String sql = "SELECT * FROM users WHERE id = ?";

        try (Connection conn = DbConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Role role = Role.valueOf(rs.getString("role"));
                return LibraryUserFactory.create(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        role
                );
            }
            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<LibraryUser> findAll() {
        String sql = "SELECT * FROM users";
        List<LibraryUser> users = new ArrayList<>();

        try (Connection conn = DbConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Role role = Role.valueOf(rs.getString("role"));
                users.add(LibraryUserFactory.create(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        role
                ));
            }
            return users;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(LibraryUser user) {
        String sql = "UPDATE users SET name = ?, email = ?, role = ? WHERE id = ?";

        try (Connection conn = DbConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getRole().name());
            ps.setLong(4, user.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
