package model;

public class User {
    protected int idUser;
    private int idKaryawan;
    protected String username;
    protected String password;
    protected String role;
     private String nama;
    private String jabatan;
    private double gaji;


    public User(int idUser, String username, String password, String role, int idKaryawan, String nama, String jabatan, double gaji) {
        this.idUser = idUser;
        this.username = username;
        this.password = password;
        this.role = role;
        this.idKaryawan = idKaryawan;
        this.nama = nama;
        this.jabatan = jabatan;
        this.gaji = gaji;
    }

    public String getRole() { return role.toLowerCase().trim(); }
    public int getIdKaryawan() { return idKaryawan; }
    public String getNama() { return nama; }
    public String getJabatan() { return jabatan; }
    public double getGaji() { return gaji; }
    public double hitungGajiBulanan(int totalAbsen) {
        double potongan = totalAbsen * 150000;
        return gaji - potongan;
    }


}
