import dao.AbsensiDAO;
import dao.KaryawanDAO;
import dao.UserDAO;
import model.Absensi;
import model.User;
import java.time.LocalDate;


import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserDAO userDAO = new UserDAO();

        System.out.println("=== LOGIN SISTEM ABSENSI ===");
        System.out.print("Username: ");
        String user = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        User login = userDAO.login(user, pass);
        
        if (login == null) {
            System.out.println("Login gagal");
            return;
        } else if (login.getRole().equals("admin") || login.getRole().equals("karyawan")) {
            System.out.println("Login sukses sebagai: " + login.getRole());
        } else {
            System.out.println("Role tidak dikenali");
            return;
        }

        if (login.getRole().equals("karyawan")) {
            AbsensiDAO absensiDAO = new AbsensiDAO();

            System.out.println("1. Hadir");
            System.out.println("2. Izin");
            System.out.print("Pilih: ");
            int pilih = sc.nextInt();

            String status = (pilih == 1) ? "Hadir" : "Izin";
            Absensi absensi = new Absensi(login.getIdKaryawan(), status);
            absensiDAO.create(absensi);
        } else if (login.getRole().equals("admin")) {
            System.out.println("1. Check Data Karyawan");
            System.out.println("2. Check Gaji Karyawan");
            System.out.println("3. Ambil Absensi");
            System.out.println("4. Update Gaji Karyawan");
            System.out.println("5. Clean Absensi");
            System.out.print("Pilih: ");
            int pilih = sc.nextInt();

            if (pilih == 1) {
                KaryawanDAO karyawanDao = new KaryawanDAO();
                System.out.println("=== Data Absensi Karyawan ===");
                for (var k : karyawanDao.read()) {
                    System.out.println(
                        "ID: " + k.getIdKaryawan() +
                        ", Nama: " + k.getNama() +
                        ", Jabatan: " + k.getJabatan() +
                        ", Gaji: " + k.getGaji()
                    );
                }
            } else if (pilih == 2) {

                KaryawanDAO karyawanDao = new KaryawanDAO();
                AbsensiDAO absensiDao = new AbsensiDAO();

                System.out.println("=== LIST KARYAWAN ===");
                for (var k : karyawanDao.read()) {
                    System.out.println(
                        "ID: " + k.getIdKaryawan() +
                        ", Nama: " + k.getNama() +
                        ", Jabatan: " + k.getJabatan() +
                        ", Gaji: " + k.getGaji()
                        
                    );
                }

                System.out.print("\nPilih ID Karyawan: ");
                int id = sc.nextInt();

                var karyawan = karyawanDao.readById(id);

                if (karyawan == null) {
                    System.out.println("Karyawan tidak ditemukan");
                    return;
                }

                LocalDate now = LocalDate.now();
                int bulan = now.getMonthValue();

                int totalAbsen = absensiDao.countAbsenByKaryawan(id, bulan);
                double gajiBersih = karyawan.hitungGajiBulanan(totalAbsen);

                System.out.println("\n=== DETAIL GAJI ===");
                System.out.println("Nama           : " + karyawan.getNama());
                System.out.println("Jabatan        : " + karyawan.getJabatan());
                System.out.println("Gaji Pokok     : " + karyawan.getGaji());
                System.out.println("Total Absen    : " + totalAbsen + " hari");
                System.out.println("Potongan       : " + (totalAbsen * 150000));
                System.out.println("Gaji Bersih    : " + gajiBersih);
            
            } else if (pilih == 3) {
                AbsensiDAO absensiDAO = new AbsensiDAO();

                System.out.println("1. Hadir");
                System.out.println("2. Izin");
                System.out.print("Pilih: ");
                int tpilih = sc.nextInt();

                String status = (tpilih == 1) ? "Hadir" : "Izin";
                Absensi absensi = new Absensi(login.getIdKaryawan(), status);
                absensiDAO.create(absensi);
            } else if (pilih == 4) {
                KaryawanDAO karyawanDao = new KaryawanDAO();

                System.out.println("=== LIST KARYAWAN ===");
                for (var k : karyawanDao.read()) {
                    System.out.println(
                        "ID: " + k.getIdKaryawan() +
                        ", Nama: " + k.getNama() +
                        ", Jabatan: " + k.getJabatan() +
                        ", Gaji: " + k.getGaji()
                    );
                }

                System.out.print("\nPilih ID Karyawan untuk update gaji: ");
                int idKaryawan = sc.nextInt();
                System.out.print("Masukkan gaji baru: ");
                double gajiBaru = sc.nextDouble();

                karyawanDao.updateGaji(idKaryawan, gajiBaru);
                
            } else if (pilih == 5) {
                AbsensiDAO absensiDao = new AbsensiDAO();
                absensiDao.deleteAll();
                System.out.println("Semua data absensi telah dihapus.");

            } else {
                System.out.println("Pilihan tidak valid");
            }

        } else {
            System.out.println("Anda tidak bisa mengakses sistem ini");
        }
    }
}
