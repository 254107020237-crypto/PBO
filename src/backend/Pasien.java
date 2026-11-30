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

public class Pasien {
    private int idPasien;
    private String nimNip;
    private String nama;
    private String tanggalLahir;
    private String jenisKelamin;
    private String noHp;
    private String email;

    public Pasien() {
    }

    public Pasien(String nimNip, String nama, String tanggalLahir, String jenisKelamin, String noHp, String email) {
        this.nimNip = nimNip;
        this.nama = nama;
        this.tanggalLahir = tanggalLahir;
        this.jenisKelamin = jenisKelamin;
        this.noHp = noHp;
        this.email = email;
    }

    public int getIdPasien() {
        return idPasien;
    }

    public void setIdPasien(int idPasien) {
        this.idPasien = idPasien;
    }

    public String getNimNip() {
        return nimNip;
    }

    public void setNimNip(String nimNip) {
        this.nimNip = nimNip;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getTanggalLahir() {
        return tanggalLahir;
    }

    public void setTanggalLahir(String tanggalLahir) {
        this.tanggalLahir = tanggalLahir;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Pasien getById(int id) {
        Pasien p = new Pasien();
        ResultSet rs = DBHelper.selectQuery("SELECT * FROM pasien WHERE id_pasien = " + id);
        try {
            while (rs.next()) {
                p = new Pasien();
                p.setIdPasien(rs.getInt("id_pasien"));
                p.setNimNip(rs.getString("nim_nip"));
                p.setNama(rs.getString("nama"));
                p.setTanggalLahir(rs.getString("tanggal_lahir"));
                p.setJenisKelamin(rs.getString("jenis_kelamin"));
                p.setNoHp(rs.getString("no_hp"));
                p.setEmail(rs.getString("email"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return p;
    }

    public ArrayList<Pasien> getAll() {
        ArrayList<Pasien> listPasien = new ArrayList<>();
        ResultSet rs = DBHelper.selectQuery("SELECT * FROM pasien");
        try {
            while (rs.next()) {
                Pasien p = new Pasien();
                p.setIdPasien(rs.getInt("id_pasien"));
                p.setNimNip(rs.getString("nim_nip"));
                p.setNama(rs.getString("nama"));
                p.setTanggalLahir(rs.getString("tanggal_lahir"));
                p.setJenisKelamin(rs.getString("jenis_kelamin"));
                p.setNoHp(rs.getString("no_hp"));
                p.setEmail(rs.getString("email"));
                listPasien.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listPasien;
    }

    public ArrayList<Pasien> search(String keyword) {
        ArrayList<Pasien> listPasien = new ArrayList<>();
        String sql = "SELECT * FROM pasien WHERE "
                   + "nim_nip LIKE '%" + keyword + "%' "
                   + "OR nama LIKE '%" + keyword + "%' "
                   + "OR no_hp LIKE '%" + keyword + "%'";
        ResultSet rs = DBHelper.selectQuery(sql);
        try {
            while (rs.next()) {
                Pasien p = new Pasien();
                p.setIdPasien(rs.getInt("id_pasien"));
                p.setNimNip(rs.getString("nim_nip"));
                p.setNama(rs.getString("nama"));
                p.setTanggalLahir(rs.getString("tanggal_lahir"));
                p.setJenisKelamin(rs.getString("jenis_kelamin"));
                p.setNoHp(rs.getString("no_hp"));
                p.setEmail(rs.getString("email"));
                listPasien.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listPasien;
    }

    public void save() {
        if (getById(idPasien).getIdPasien() == 0) {
            String sql = "INSERT INTO pasien (nim_nip, nama, tanggal_lahir, jenis_kelamin, no_hp, email) VALUES ("
                       + "'" + this.nimNip + "', "
                       + "'" + this.nama + "', "
                       + "'" + this.tanggalLahir + "', "
                       + "'" + this.jenisKelamin + "', "
                       + "'" + this.noHp + "', "
                       + "'" + this.email + "')";
            this.idPasien = DBHelper.insertQueryGetId(sql);
        } else {
            String sql = "UPDATE pasien SET "
                       + "nim_nip = '" + this.nimNip + "', "
                       + "nama = '" + this.nama + "', "
                       + "tanggal_lahir = '" + this.tanggalLahir + "', "
                       + "jenis_kelamin = '" + this.jenisKelamin + "', "
                       + "no_hp = '" + this.noHp + "', "
                       + "email = '" + this.email + "' "
                       + "WHERE id_pasien = " + this.idPasien;
            DBHelper.executeQuery(sql);
        }
    }

    public void delete() {
        String sql = "DELETE FROM pasien WHERE id_pasien = " + this.idPasien;
        DBHelper.executeQuery(sql);
    }

    @Override
    public String toString() {
        return nama;
    }
}
