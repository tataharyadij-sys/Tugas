package dao;

import config.DatabaseConnection;
import model.Absensi;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AbsensiDAO implements CRUD<Absensi> {

    @Override
    public void create(Absensi a) {
        try {
            Connection c = DatabaseConnection.getConnection();
            String sql = "INSERT INTO tb_absensi (id_karyawan, status, duty_date) VALUES (?,?,?)";
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setInt(1, a.idKaryawan);
            ps.setString(2, a.status);
            ps.setTimestamp(3, Timestamp.valueOf(a.dutyDate));
            ps.executeUpdate();
            System.out.println("Absensi berhasil dicatat");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public List<Absensi> read() {
        List<Absensi> list = new ArrayList<>();
        try {
            Connection c = DatabaseConnection.getConnection();
            ResultSet rs = c.createStatement().executeQuery("SELECT * FROM tb_absensi");
            while (rs.next()) {
                Absensi a = new Absensi(
                        rs.getInt("id_absensi"),
                rs.getInt("id_karyawan"),
                rs.getString("status"),
                rs.getTimestamp("duty_date").toLocalDateTime()
                );
                list.add(a);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

    public int countAbsenByKaryawan(int idKaryawan, int bulan) {
        int totalAbsen = 0;

        try {
            Connection c = DatabaseConnection.getConnection();
            String sql =
                "SELECT COUNT(*) AS total " +
                "FROM tb_absensi " +
                "WHERE id_karyawan=? " +
                "AND status='Absen' " +
                "AND MONTH(duty_date)=?";

            PreparedStatement ps = c.prepareStatement(sql);
            ps.setInt(1, idKaryawan);
            ps.setInt(2, bulan);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                totalAbsen = rs.getInt("total");
            }
        } catch (SQLException e) {
            System.out.println("Error hitung absen: " + e.getMessage());
        }

        return totalAbsen;
    }

    public void delete(int idAbsensi) {
        try {
            Connection c = DatabaseConnection.getConnection();
            String sql = "DELETE FROM tb_absensi WHERE id_absensi=?";

            PreparedStatement ps = c.prepareStatement(sql);
            ps.setInt(1, idAbsensi);
            ps.executeUpdate();

            System.out.println("Absensi berhasil dihapus");
        } catch (SQLException e) {
            System.out.println("Error delete absensi: " + e.getMessage());
        }
    }

    public void cleanByKaryawan(int idKaryawan) {
        try {
            Connection c = DatabaseConnection.getConnection();
            String sql = "DELETE FROM tb_absensi WHERE id_karyawan=?";

            PreparedStatement ps = c.prepareStatement(sql);
            ps.setInt(1, idKaryawan);
            ps.executeUpdate();

            System.out.println("Absensi karyawan berhasil dibersihkan");
        } catch (SQLException e) {
            System.out.println("Error clean absensi: " + e.getMessage());
        }
    }
    
    @Override public void update(Absensi data) {}    

    @Override
    public Absensi readById(int id) {
        throw new UnsupportedOperationException("Unimplemented method 'readById'");
    }

    public void deleteAll() {
         try {
        Connection c = DatabaseConnection.getConnection();
        String sql = "DELETE FROM tb_absensi";
        c.createStatement().executeUpdate(sql);
    } catch (SQLException e) {
        System.out.println("Error clean absensi: " + e.getMessage());
    }

    }

}
