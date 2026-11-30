/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;

/**
 *
 * @author Akbar Rafi
 */
import java.sql.*;
import java.util.ArrayList;

public class Reservasi {
    private int idReservasi;
    private Pasien pasien = new Pasien();
    private String poliTujuan;
    private String tanggal;
    private String jamPraktik;
    private String keluhan;
    private String status;
    private String asalReservasi;

    public Reservasi() {
    }

    public Reservasi(Pasien pasien, String poliTujuan, String tanggal, String jamPraktik, String keluhan, String status, String asalReservasi) {
        this.pasien = pasien;
        this.poliTujuan = poliTujuan;
        this.tanggal = tanggal;
        this.jamPraktik = jamPraktik;
        this.keluhan = keluhan;
        this.status = status;
        this.asalReservasi = asalReservasi;
    }

    public int getIdReservasi() {
        return idReservasi;
    }

    public void setIdReservasi(int idReservasi) {
        this.idReservasi = idReservasi;
    }

    public Pasien getPasien() {
        return pasien;
    }

    public void setPasien(Pasien pasien) {
        this.pasien = pasien;
    }

    public String getPoliTujuan() {
        return poliTujuan;
    }

    public void setPoliTujuan(String poliTujuan) {
        this.poliTujuan = poliTujuan;
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public String getJamPraktik() {
        return jamPraktik;
    }

    public void setJamPraktik(String jamPraktik) {
        this.jamPraktik = jamPraktik;
    }

    public String getKeluhan() {
        return keluhan;
    }

    public void setKeluhan(String keluhan) {
        this.keluhan = keluhan;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAsalReservasi() {
        return asalReservasi;
    }

    public void setAsalReservasi(String asalReservasi) {
        this.asalReservasi = asalReservasi;
    }

    public Reservasi getById(int id) {
        Reservasi r = new Reservasi();
        String sql = "SELECT r.*, p.nim_nip, p.nama AS nama_pasien, p.no_hp "
                   + "FROM reservasi r "
                   + "LEFT JOIN pasien p ON r.id_pasien = p.id_pasien "
                   + "WHERE r.id_reservasi = " + id;
        ResultSet rs = DBHelper.selectQuery(sql);
        try {
            while (rs.next()) {
                r = new Reservasi();
                r.setIdReservasi(rs.getInt("id_reservasi"));
                r.getPasien().setIdPasien(rs.getInt("id_pasien"));
                r.getPasien().setNimNip(rs.getString("nim_nip"));
                r.getPasien().setNama(rs.getString("nama_pasien"));
                r.getPasien().setNoHp(rs.getString("no_hp"));
                r.setPoliTujuan(rs.getString("poli_tujuan"));
                r.setTanggal(rs.getString("tanggal"));
                r.setJamPraktik(rs.getString("jam_praktik"));
                r.setKeluhan(rs.getString("keluhan"));
                r.setStatus(rs.getString("status"));
                r.setAsalReservasi(rs.getString("asal_reservasi"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return r;
    }

    public ArrayList<Reservasi> getAll() {
        ArrayList<Reservasi> listReservasi = new ArrayList<>();
        String sql = "SELECT r.*, p.nim_nip, p.nama AS nama_pasien, p.no_hp "
                   + "FROM reservasi r "
                   + "LEFT JOIN pasien p ON r.id_pasien = p.id_pasien "
                   + "ORDER BY r.tanggal DESC, r.id_reservasi DESC";
        ResultSet rs = DBHelper.selectQuery(sql);
        try {
            while (rs.next()) {
                Reservasi r = new Reservasi();
                r.setIdReservasi(rs.getInt("id_reservasi"));
                r.getPasien().setIdPasien(rs.getInt("id_pasien"));
                r.getPasien().setNimNip(rs.getString("nim_nip"));
                r.getPasien().setNama(rs.getString("nama_pasien"));
                r.getPasien().setNoHp(rs.getString("no_hp"));
                r.setPoliTujuan(rs.getString("poli_tujuan"));
                r.setTanggal(rs.getString("tanggal"));
                r.setJamPraktik(rs.getString("jam_praktik"));
                r.setKeluhan(rs.getString("keluhan"));
                r.setStatus(rs.getString("status"));
                r.setAsalReservasi(rs.getString("asal_reservasi"));
                listReservasi.add(r);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listReservasi;
    }

    public ArrayList<Reservasi> getHariIni() {
        ArrayList<Reservasi> listReservasi = new ArrayList<>();
        String sql = "SELECT r.*, p.nim_nip, p.nama AS nama_pasien, p.no_hp "
                   + "FROM reservasi r "
                   + "LEFT JOIN pasien p ON r.id_pasien = p.id_pasien "
                   + "WHERE r.tanggal = CURDATE() "
                   + "ORDER BY r.id_reservasi DESC";
        ResultSet rs = DBHelper.selectQuery(sql);
        try {
            while (rs.next()) {
                Reservasi r = new Reservasi();
                r.setIdReservasi(rs.getInt("id_reservasi"));
                r.getPasien().setIdPasien(rs.getInt("id_pasien"));
                r.getPasien().setNimNip(rs.getString("nim_nip"));
                r.getPasien().setNama(rs.getString("nama_pasien"));
                r.getPasien().setNoHp(rs.getString("no_hp"));
                r.setPoliTujuan(rs.getString("poli_tujuan"));
                r.setTanggal(rs.getString("tanggal"));
                r.setJamPraktik(rs.getString("jam_praktik"));
                r.setKeluhan(rs.getString("keluhan"));
                r.setStatus(rs.getString("status"));
                r.setAsalReservasi(rs.getString("asal_reservasi"));
                listReservasi.add(r);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listReservasi;
    }

    public ArrayList<Reservasi> search(String keyword) {
        ArrayList<Reservasi> listReservasi = new ArrayList<>();
        String sql = "SELECT r.*, p.nim_nip, p.nama AS nama_pasien, p.no_hp "
                   + "FROM reservasi r "
                   + "LEFT JOIN pasien p ON r.id_pasien = p.id_pasien "
                   + "WHERE p.nama LIKE '%" + keyword + "%' "
                   + "OR p.nim_nip LIKE '%" + keyword + "%' "
                   + "OR r.poli_tujuan LIKE '%" + keyword + "%' "
                   + "OR r.status LIKE '%" + keyword + "%'";
        ResultSet rs = DBHelper.selectQuery(sql);
        try {
            while (rs.next()) {
                Reservasi r = new Reservasi();
                r.setIdReservasi(rs.getInt("id_reservasi"));
                r.getPasien().setIdPasien(rs.getInt("id_pasien"));
                r.getPasien().setNimNip(rs.getString("nim_nip"));
                r.getPasien().setNama(rs.getString("nama_pasien"));
                r.getPasien().setNoHp(rs.getString("no_hp"));
                r.setPoliTujuan(rs.getString("poli_tujuan"));
                r.setTanggal(rs.getString("tanggal"));
                r.setJamPraktik(rs.getString("jam_praktik"));
                r.setKeluhan(rs.getString("keluhan"));
                r.setStatus(rs.getString("status"));
                r.setAsalReservasi(rs.getString("asal_reservasi"));
                listReservasi.add(r);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listReservasi;
    }

    public void save() {
        if (getById(idReservasi).getIdReservasi() == 0) {
            String sql = "INSERT INTO reservasi (id_pasien, poli_tujuan, tanggal, jam_praktik, keluhan, status, asal_reservasi) VALUES ("
                       + this.getPasien().getIdPasien() + ", "
                       + "'" + this.poliTujuan + "', "
                       + "'" + this.tanggal + "', "
                       + "'" + this.jamPraktik + "', "
                       + "'" + this.keluhan + "', "
                       + "'" + this.status + "', "
                       + "'" + this.asalReservasi + "')";
            this.idReservasi = DBHelper.insertQueryGetId(sql);
        } else {
            String sql = "UPDATE reservasi SET "
                       + "id_pasien = " + this.getPasien().getIdPasien() + ", "
                       + "poli_tujuan = '" + this.poliTujuan + "', "
                       + "tanggal = '" + this.tanggal + "', "
                       + "jam_praktik = '" + this.jamPraktik + "', "
                       + "keluhan = '" + this.keluhan + "', "
                       + "status = '" + this.status + "', "
                       + "asal_reservasi = '" + this.asalReservasi + "' "
                       + "WHERE id_reservasi = " + this.idReservasi;
            DBHelper.executeQuery(sql);
        }
    }

    public void delete() {
        String sql = "DELETE FROM reservasi WHERE id_reservasi = " + this.idReservasi;
        DBHelper.executeQuery(sql);
    }
}
