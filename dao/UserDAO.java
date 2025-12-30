package dao;

import config.DatabaseConnection;
import model.User;

import java.sql.*;

public class UserDAO {

    public User login(String username, String password) {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM tb_user INNER JOIN tb_karyawan ON tb_user.id_user = tb_karyawan.id_user WHERE username=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username.trim());
            ps.setString(2, password.trim());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new User(
                        rs.getInt("id_user"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getInt("id_karyawan"),
                        rs.getString("nama_karyawan"),
                        rs.getString("jabatan_karyawan"),
                        rs.getDouble("gaji_karyawan")
                );
            }
        } catch (SQLException e) {
            System.out.println("Login error: " + e.getMessage());
        }
        return null;
    }
}
