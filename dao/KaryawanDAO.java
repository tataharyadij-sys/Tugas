package dao;

import config.DatabaseConnection;
import model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KaryawanDAO implements CRUD<User> {

    @Override
    public List<User> read() {
        List<User> list = new ArrayList<>();

        try {
            Connection c = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM tb_user INNER JOIN tb_karyawan ON tb_user.id_user = tb_karyawan.id_user";

            ResultSet rs = c.createStatement().executeQuery(sql);

            while (rs.next()) {
                User k = new User(
                        rs.getInt("id_user"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getInt("id_karyawan"),
                        rs.getString("nama_karyawan"),
                        rs.getString("jabatan_karyawan"),
                        rs.getDouble("gaji_karyawan")
                );
                list.add(k);
            }
        } catch (SQLException e) {
            System.out.println("Error read karyawan: " + e.getMessage());
        }

        return list;
    }

    public User readById(int idKaryawan) {
        try {
            Connection c = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM tb_user INNER JOIN tb_karyawan ON tb_user.id_user = tb_karyawan.id_user WHERE tb_karyawan.id_karyawan=?";

            PreparedStatement ps = c.prepareStatement(sql);
            ps.setInt(1, idKaryawan);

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
            System.out.println("Error readById: " + e.getMessage());
        }

        return null;
    }

    @Override public void create(User k) {}
    @Override public void update(User k) {}
    @Override public void delete(int id) {}

    public void updateGaji(int idKaryawan, double gajiBaru) {
        try {
        Connection c = DatabaseConnection.getConnection();
        String sql = "UPDATE tb_karyawan SET gaji_karyawan=? WHERE id_karyawan=?";

        PreparedStatement ps = c.prepareStatement(sql);
        ps.setDouble(1, gajiBaru);
        ps.setInt(2, idKaryawan);

        int result = ps.executeUpdate();

        if (result > 0) {
            System.out.println("Gaji karyawan berhasil diupdate");
        } else {
            System.out.println("ID karyawan tidak ditemukan");
        }

    } catch (SQLException e) {
        System.out.println("Error update gaji: " + e.getMessage());
    }
}
}
