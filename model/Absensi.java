package model;

import java.time.LocalDateTime;

public class Absensi {
    public int idAbsensi;
    public int idKaryawan;
    public String status;
    public LocalDateTime dutyDate;

    public Absensi(int idKaryawan, String status) {
        this.idKaryawan = idKaryawan;
        this.status = status.toUpperCase();
        this.dutyDate = LocalDateTime.now();
    }

   public Absensi(int idAbsensi, int idKaryawan, String status, LocalDateTime dutyDate) {
        this.idAbsensi = idAbsensi;
        this.idKaryawan = idKaryawan;
        this.status = status;
        this.dutyDate = dutyDate;
    }

    public int getIdAbsensi() {
        return idAbsensi;
    }

    public int getIdKaryawan() {
        return idKaryawan;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getDutyDate() {
        return dutyDate;
    }
}
