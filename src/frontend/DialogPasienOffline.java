/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package frontend;

/**
 *
 * @author Akbar Rafi
 */
import backend.Pasien;
import backend.Reservasi;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class DialogPasienOffline extends JDialog {

    private CardLayout cardLayout;
    private JPanel pnlMain;
    private Pasien pasienTerpilih = null;

    // Komponen Card 1: Form Pendaftaran Offline
    private JTextField txtCariPasien, txtTanggal;
    private JTable tblHasilPasien;
    private JLabel lblPasienTerpilih;
    private JComboBox<String> cmbPenanganan;
    private JTextArea txtKeluhan;

    // Komponen Card 2: Form Tambah Pasien Baru
    private JTextField txtNim, txtNama, txtTglLahir, txtNoHp, txtEmail;
    private JRadioButton rbLaki, rbPerempuan;

    public DialogPasienOffline(Frame parent, boolean modal) {
        super(parent, "Tambah Pasien Offline", modal);
        setSize(620, 560);
        setLocationRelativeTo(parent);

        cardLayout = new CardLayout();
        pnlMain = new JPanel(cardLayout);
        pnlMain.add(buatPanelOffline(), "offline");
        pnlMain.add(buatPanelPasienBaru(), "baru");

        add(pnlMain);
        cardLayout.show(pnlMain, "offline");
        tampilkanHasilPasien("");
    }

    private JPanel buatPanelOffline() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        // Bagian Atas: Pencarian Pasien + Tombol Tambah Pasien Baru
        JPanel pnlAtas = new JPanel(new BorderLayout(5, 5));
        JPanel pnlBarCari = new JPanel(new BorderLayout(5, 5));
        txtCariPasien = new JTextField();
        JButton btnCari = new JButton("Cari");
        JButton btnBaru = new JButton("+ Tambah Pasien Baru");

        JPanel pnlTombolAtas = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        pnlTombolAtas.add(btnCari);
        pnlTombolAtas.add(btnBaru);

        pnlBarCari.add(new JLabel("Cari NIM/NIP/Nama: "), BorderLayout.WEST);
        pnlBarCari.add(txtCariPasien, BorderLayout.CENTER);
        pnlBarCari.add(pnlTombolAtas, BorderLayout.EAST);

        tblHasilPasien = new JTable();
        JScrollPane scrollTabel = new JScrollPane(tblHasilPasien);
        scrollTabel.setPreferredSize(new Dimension(560, 130));

        lblPasienTerpilih = new JLabel("Pasien terpilih: (Belum dipilih - klik baris pada tabel)");
        lblPasienTerpilih.setForeground(new Color(20, 89, 96));
        lblPasienTerpilih.setFont(new Font("SansSerif", Font.BOLD, 12));

        pnlAtas.add(pnlBarCari, BorderLayout.NORTH);
        pnlAtas.add(scrollTabel, BorderLayout.CENTER);
        pnlAtas.add(lblPasienTerpilih, BorderLayout.SOUTH);

        // Bagian Tengah: Form Layanan & Keluhan
        JPanel pnlForm = new JPanel(new GridLayout(3, 2, 8, 8));
        pnlForm.setBorder(BorderFactory.createTitledBorder("Layanan & Jadwal Kunjungan"));

        cmbPenanganan = new JComboBox<>(new String[]{"Perawat", "Poli Umum", "Poli Gigi", "Konseling"});
        txtTanggal = new JTextField(LocalDate.now().toString());
        txtKeluhan = new JTextArea(3, 20);
        txtKeluhan.setLineWrap(true);

        pnlForm.add(new JLabel("Penanganan Offline:"));
        pnlForm.add(cmbPenanganan);
        pnlForm.add(new JLabel("Tanggal (YYYY-MM-DD):"));
        pnlForm.add(txtTanggal);
        pnlForm.add(new JLabel("Keluhan Awal (opsional):"));
        pnlForm.add(new JScrollPane(txtKeluhan));

        // Bagian Bawah: Tombol Batal & Simpan
        JPanel pnlBawah = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnBatal = new JButton("Batal");
        JButton btnSimpan = new JButton("Simpan Pendaftaran");
        btnSimpan.setBackground(new Color(20, 89, 96));
        btnSimpan.setForeground(Color.WHITE);
        pnlBawah.add(btnBatal);
        pnlBawah.add(btnSimpan);

        panel.add(pnlAtas, BorderLayout.NORTH);
        panel.add(pnlForm, BorderLayout.CENTER);
        panel.add(pnlBawah, BorderLayout.SOUTH);

        // Event Listeners
        btnCari.addActionListener(e -> tampilkanHasilPasien(txtCariPasien.getText()));
        btnBaru.addActionListener(e -> cardLayout.show(pnlMain, "baru"));
        btnBatal.addActionListener(e -> dispose());

        tblHasilPasien.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int row = tblHasilPasien.getSelectedRow();
                if (row >= 0) {
                    int id = Integer.parseInt(tblHasilPasien.getValueAt(row, 0).toString());
                    pasienTerpilih = new Pasien().getById(id);
                    lblPasienTerpilih.setText("Pasien terpilih: " + pasienTerpilih.getNama()
                            + " (" + pasienTerpilih.getNimNip() + ")");
                }
            }
        });

        btnSimpan.addActionListener(e -> simpanPendaftaranOffline());
        return panel;
    }

    private JPanel buatPanelPasienBaru() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JButton btnKembali = new JButton("<- Kembali ke Pendaftaran Offline");
        JPanel pnlHeader = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlHeader.add(btnKembali);

        JPanel pnlForm = new JPanel(new GridLayout(6, 2, 10, 10));
        pnlForm.setBorder(BorderFactory.createTitledBorder("Identitas Pasien Baru"));

        txtNim = new JTextField();
        txtNama = new JTextField();
        txtTglLahir = new JTextField("2005-01-01");
        txtNoHp = new JTextField();
        txtEmail = new JTextField();

        rbLaki = new JRadioButton("Laki-laki", true);
        rbPerempuan = new JRadioButton("Perempuan");
        ButtonGroup bgJk = new ButtonGroup();
        bgJk.add(rbLaki);
        bgJk.add(rbPerempuan);
        JPanel pnlJk = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        pnlJk.add(rbLaki);
        pnlJk.add(rbPerempuan);

        pnlForm.add(new JLabel("NIM / NIP *:"));
        pnlForm.add(txtNim);
        pnlForm.add(new JLabel("Nama Lengkap *:"));
        pnlForm.add(txtNama);
        pnlForm.add(new JLabel("Tanggal Lahir (YYYY-MM-DD) *:"));
        pnlForm.add(txtTglLahir);
        pnlForm.add(new JLabel("Jenis Kelamin *:"));
        pnlForm.add(pnlJk);
        pnlForm.add(new JLabel("Nomor HP *:"));
        pnlForm.add(txtNoHp);
        pnlForm.add(new JLabel("Email (opsional):"));
        pnlForm.add(txtEmail);

        JPanel pnlBawah = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSimpanBaru = new JButton("Simpan & Pilih Pasien");
        btnSimpanBaru.setBackground(new Color(20, 89, 96));
        btnSimpanBaru.setForeground(Color.WHITE);
        pnlBawah.add(btnSimpanBaru);

        panel.add(pnlHeader, BorderLayout.NORTH);
        panel.add(pnlForm, BorderLayout.CENTER);
        panel.add(pnlBawah, BorderLayout.SOUTH);

        btnKembali.addActionListener(e -> cardLayout.show(pnlMain, "offline"));
        btnSimpanBaru.addActionListener(e -> simpanPasienBaru());
        return panel;
    }

    private void tampilkanHasilPasien(String keyword) {
        String[] kolom = {"ID", "NIM/NIP", "Nama Pasien", "No HP"};
        DefaultTableModel model = new DefaultTableModel(new Object[][]{}, kolom) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        ArrayList<Pasien> list = new Pasien().search(keyword);
        for (Pasien p : list) {
            model.addRow(new Object[]{p.getIdPasien(), p.getNimNip(), p.getNama(), p.getNoHp()});
        }
        tblHasilPasien.setModel(model);
    }

    private void simpanPasienBaru() {
        if (txtNim.getText().trim().isEmpty() || txtNama.getText().trim().isEmpty()
                || txtTglLahir.getText().trim().isEmpty() || txtNoHp.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lengkapi semua field yang bertanda bintang (*)!");
            return;
        }

        String jk = rbLaki.isSelected() ? "Laki-laki" : "Perempuan";
        Pasien p = new Pasien(
                txtNim.getText().trim(),
                txtNama.getText().trim(),
                txtTglLahir.getText().trim(),
                jk,
                txtNoHp.getText().trim(),
                txtEmail.getText().trim()
        );
        p.save();

        if (p.getIdPasien() > 0) {
            pasienTerpilih = p;
            lblPasienTerpilih.setText("Pasien terpilih: " + p.getNama() + " (" + p.getNimNip() + ")");
            tampilkanHasilPasien("");
            txtNim.setText("");
            txtNama.setText("");
            txtNoHp.setText("");
            txtEmail.setText("");
            JOptionPane.showMessageDialog(this, "Pasien baru disimpan dan otomatis terpilih.");
            cardLayout.show(pnlMain, "offline");
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan! Pastikan NIM belum terdaftar dan format tanggal YYYY-MM-DD.");
        }
    }

    private void simpanPendaftaranOffline() {
        if (pasienTerpilih == null) {
            JOptionPane.showMessageDialog(this, "Pilih pasien di tabel atau tambah pasien baru terlebih dahulu!");
            return;
        }

        Reservasi r = new Reservasi();
        r.setPasien(pasienTerpilih);
        r.setPoliTujuan(cmbPenanganan.getSelectedItem().toString());
        r.setTanggal(txtTanggal.getText().trim());
        r.setJamPraktik("09.00-12.00");
        r.setKeluhan(txtKeluhan.getText().trim());
        r.setStatus("Terkonfirmasi");
        r.setAsalReservasi("Offline");
        r.save();

        JOptionPane.showMessageDialog(this, "Pendaftaran pasien offline berhasil disimpan!");
        dispose();
    }
}
