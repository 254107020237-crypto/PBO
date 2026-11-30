/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package frontend;

/**
 *
 * @author Akbar Rafi
 */
import backend.DBHelper;
import java.awt.*;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class FrmAdminMain extends JFrame {

    private CardLayout cardLayout;
    private JPanel pnlContent;
    private JLabel lblJudulHeader;
    private PanelBeranda panelBeranda;
    private Map<String, JButton> menuButtons = new HashMap<>();

    private JTable tblReservasiAll, tblPasienAll, tblObatAll, tblKonfirmasi, tblResep, tblJadwal;

    public FrmAdminMain() {
        setTitle("SIPOLI - Sistem Informasi Poliklinik (Admin)");
        setSize(1150, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 1. SIDEBAR KIRI
        JPanel pnlSidebar = new JPanel();
        pnlSidebar.setLayout(new BoxLayout(pnlSidebar, BoxLayout.Y_AXIS));
        pnlSidebar.setBackground(new Color(20, 89, 96));
        pnlSidebar.setPreferredSize(new Dimension(210, 700));
        pnlSidebar.setBorder(new EmptyBorder(20, 12, 20, 12));

        JLabel lblLogo = new JLabel("Sipoli");
        lblLogo.setForeground(Color.WHITE);
        lblLogo.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblLogo.setAlignmentX(Component.LEFT_ALIGNMENT);
        pnlSidebar.add(lblLogo);
        pnlSidebar.add(Box.createVerticalStrut(20));

        pnlSidebar.add(buatTombolMenu("Beranda", "beranda"));
        pnlSidebar.add(buatTombolMenu("Jadwal & Kuota", "jadwal"));
        pnlSidebar.add(buatTombolMenu("Reservasi", "reservasi"));
        pnlSidebar.add(buatTombolMenu("Data Master", "master"));
        pnlSidebar.add(buatTombolMenu("Konfirmasi H-1", "konfirmasi"));
        pnlSidebar.add(buatTombolMenu("Obat & Stok", "obat"));
        pnlSidebar.add(buatTombolMenu("Resep", "resep"));
        pnlSidebar.add(buatTombolMenu("Kirim Informasi", "informasi"));
        pnlSidebar.add(buatTombolMenu("Notifikasi", "notifikasi"));

        // 2. HEADER ATAS
        JPanel pnlHeader = new JPanel(new BorderLayout());
        pnlHeader.setBackground(Color.WHITE);
        pnlHeader.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 225, 230)),
                new EmptyBorder(12, 20, 12, 20)
        ));

        JPanel pnlJudul = new JPanel(new GridLayout(2, 1));
        pnlJudul.setOpaque(false);
        lblJudulHeader = new JLabel("Beranda");
        lblJudulHeader.setFont(new Font("SansSerif", Font.BOLD, 18));
        JLabel lblTanggal = new JLabel("Tanggal: " + LocalDate.now());
        lblTanggal.setForeground(Color.GRAY);
        pnlJudul.add(lblJudulHeader);
        pnlJudul.add(lblTanggal);

        JPanel pnlHeaderKanan = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        pnlHeaderKanan.setOpaque(false);
        JButton btnTambahOffline = new JButton("+ Tambah Pasien offline");
        btnTambahOffline.setBackground(new Color(20, 89, 96));
        btnTambahOffline.setForeground(Color.WHITE);
        btnTambahOffline.addActionListener(e -> {
            DialogPasienOffline dialog = new DialogPasienOffline(this, true);
            dialog.setVisible(true);
            refreshSemuaData();
        });
        pnlHeaderKanan.add(btnTambahOffline);
        pnlHeaderKanan.add(new JLabel("Hallo, Admin"));

        pnlHeader.add(pnlJudul, BorderLayout.WEST);
        pnlHeader.add(pnlHeaderKanan, BorderLayout.EAST);

        // 3. AREA KONTEN TENGAH (CardLayout)
        cardLayout = new CardLayout();
        pnlContent = new JPanel(cardLayout);

        panelBeranda = new PanelBeranda(this);
        tblJadwal = new JTable();
        tblReservasiAll = new JTable();
        tblPasienAll = new JTable();
        tblKonfirmasi = new JTable();
        tblObatAll = new JTable();
        tblResep = new JTable();

        pnlContent.add(panelBeranda, "beranda");
        pnlContent.add(buatPanelTabelSederhana("Jadwal & Kuota Poli", tblJadwal), "jadwal");
        pnlContent.add(buatPanelReservasi(), "reservasi");
        pnlContent.add(buatPanelTabelSederhana("Data Master Pasien", tblPasienAll), "master");
        pnlContent.add(buatPanelKonfirmasi(), "konfirmasi");
        pnlContent.add(buatPanelObat(), "obat");
        pnlContent.add(buatPanelResep(), "resep");
        pnlContent.add(buatPanelKirimInfo(), "informasi");
        pnlContent.add(buatPanelNotifikasi(), "notifikasi");

        JPanel pnlRight = new JPanel(new BorderLayout());
        pnlRight.add(pnlHeader, BorderLayout.NORTH);
        pnlRight.add(pnlContent, BorderLayout.CENTER);

        add(pnlSidebar, BorderLayout.WEST);
        add(pnlRight, BorderLayout.CENTER);

        bukaMenu("beranda", "Beranda");
    }

    private JButton buatTombolMenu(String teks, String cardName) {
        JButton btn = new JButton(teks);
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(20, 89, 96));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMaximumSize(new Dimension(190, 38));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.addActionListener(e -> bukaMenu(cardName, teks));
        menuButtons.put(cardName, btn);
        return btn;
    }

    public void bukaMenu(String cardName, String judul) {
        lblJudulHeader.setText(judul);
        for (Map.Entry<String, JButton> entry : menuButtons.entrySet()) {
            if (entry.getKey().equals(cardName)) {
                entry.getValue().setBackground(new Color(43, 122, 130));
            } else {
                entry.getValue().setBackground(new Color(20, 89, 96));
            }
        }
        refreshSemuaData();
        cardLayout.show(pnlContent, cardName);
    }

    private JPanel buatPanelTabelSederhana(String judul, JTable tabel) {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(new EmptyBorder(15, 15, 15, 15));
        p.add(new JLabel(judul), BorderLayout.NORTH);
        tabel.setRowHeight(26);
        p.add(new JScrollPane(tabel), BorderLayout.CENTER);
        return p;
    }

    private JPanel buatPanelObat() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel pnlInput = new JPanel(new GridLayout(2, 6, 6, 6));
        JTextField txtKode = new JTextField();
        JTextField txtNama = new JTextField();
        JTextField txtBentuk = new JTextField("Tablet");
        JTextField txtSatuan = new JTextField("Strip");
        JTextField txtStok = new JTextField("10");
        JTextField txtKet = new JTextField();

        pnlInput.add(new JLabel("Kode Obat:"));
        pnlInput.add(txtKode);
        pnlInput.add(new JLabel("Nama Obat:"));
        pnlInput.add(txtNama);
        pnlInput.add(new JLabel("Bentuk:"));
        pnlInput.add(txtBentuk);
        pnlInput.add(new JLabel("Satuan:"));
        pnlInput.add(txtSatuan);
        pnlInput.add(new JLabel("Stok:"));
        pnlInput.add(txtStok);
        pnlInput.add(new JLabel("Keterangan:"));
        pnlInput.add(txtKet);

        JPanel pnlTombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnSimpan = new JButton("Simpan Obat");
        JButton btnHapus = new JButton("Hapus Obat Terpilih");
        pnlTombol.add(btnSimpan);
        pnlTombol.add(btnHapus);

        JPanel pnlAtas = new JPanel(new BorderLayout(5, 5));
        pnlAtas.add(pnlInput, BorderLayout.CENTER);
        pnlAtas.add(pnlTombol, BorderLayout.SOUTH);

        btnSimpan.addActionListener(e -> {
            if (txtKode.getText().isEmpty() || txtNama.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Kode dan Nama Obat wajib diisi!");
                return;
            }
            String sql = "INSERT INTO obat (kode_obat, nama_obat, bentuk, satuan, stok, stok_minimum, keterangan) VALUES ('"
                    + txtKode.getText() + "', '" + txtNama.getText() + "', '" + txtBentuk.getText() + "', '"
                    + txtSatuan.getText() + "', " + txtStok.getText() + ", 5, '" + txtKet.getText() + "')";
            DBHelper.executeQuery(sql);
            txtKode.setText("");
            txtNama.setText("");
            txtKet.setText("");
            refreshSemuaData();
        });

        btnHapus.addActionListener(e -> {
            int row = tblObatAll.getSelectedRow();
            if (row >= 0) {
                String id = tblObatAll.getValueAt(row, 0).toString();
                DBHelper.executeQuery("DELETE FROM obat WHERE id = " + id);
                refreshSemuaData();
            } else {
                JOptionPane.showMessageDialog(this, "Pilih baris obat terlebih dahulu!");
            }
        });

        tblObatAll.setRowHeight(26);
        p.add(pnlAtas, BorderLayout.NORTH);
        p.add(new JScrollPane(tblObatAll), BorderLayout.CENTER);
        return p;
    }

    private JPanel buatPanelReservasi() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel pnlAksi = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnKonfirmasi = new JButton("Set Terkonfirmasi");
        JButton btnSelesai = new JButton("Set Selesai");
        JButton btnHapus = new JButton("Hapus Reservasi");
        pnlAksi.add(btnKonfirmasi);
        pnlAksi.add(btnSelesai);
        pnlAksi.add(btnHapus);

        tblReservasiAll.setRowHeight(26);
        p.add(pnlAksi, BorderLayout.NORTH);
        p.add(new JScrollPane(tblReservasiAll), BorderLayout.CENTER);

        btnKonfirmasi.addActionListener(e -> ubahStatusReservasi(tblReservasiAll, "Terkonfirmasi"));
        btnSelesai.addActionListener(e -> ubahStatusReservasi(tblReservasiAll, "Selesai"));
        btnHapus.addActionListener(e -> {
            int row = tblReservasiAll.getSelectedRow();
            if (row >= 0) {
                String id = tblReservasiAll.getValueAt(row, 0).toString();
                DBHelper.executeQuery("DELETE FROM reservasi WHERE id_reservasi = " + id);
                refreshSemuaData();
            } else {
                JOptionPane.showMessageDialog(this, "Pilih baris reservasi terlebih dahulu!");
            }
        });
        return p;
    }

    private JPanel buatPanelKonfirmasi() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(new EmptyBorder(15, 15, 15, 15));

        JButton btnApprove = new JButton("Konfirmasi Kehadiran Pasien Terpilih");
        btnApprove.addActionListener(e -> ubahStatusReservasi(tblKonfirmasi, "Terkonfirmasi"));
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(btnApprove);

        tblKonfirmasi.setRowHeight(26);
        p.add(top, BorderLayout.NORTH);
        p.add(new JScrollPane(tblKonfirmasi), BorderLayout.CENTER);
        return p;
    }

    private JPanel buatPanelResep() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(new EmptyBorder(15, 15, 15, 15));

        JButton btnProses = new JButton("Tandai Resep Selesai / Diserahkan");
        btnProses.addActionListener(e -> {
            int row = tblResep.getSelectedRow();
            if (row >= 0) {
                String id = tblResep.getValueAt(row, 0).toString();
                DBHelper.executeQuery("UPDATE resep SET status = 'Diserahkan' WHERE id_resep = " + id);
                refreshSemuaData();
            } else {
                JOptionPane.showMessageDialog(this, "Pilih baris resep terlebih dahulu!");
            }
        });
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(btnProses);

        tblResep.setRowHeight(26);
        p.add(top, BorderLayout.NORTH);
        p.add(new JScrollPane(tblResep), BorderLayout.CENTER);
        return p;
    }

    private JPanel buatPanelKirimInfo() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(new EmptyBorder(20, 20, 20, 20));
        JTextField txtJudul = new JTextField();
        JTextArea txtPesan = new JTextArea(5, 30);
        JButton btnKirim = new JButton("Kirim Informasi ke Pasien");
        btnKirim.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Informasi \"" + txtJudul.getText() + "\" berhasil dikirim!");
            txtJudul.setText("");
            txtPesan.setText("");
        });

        JPanel form = new JPanel(new BorderLayout(8, 8));
        JPanel atas = new JPanel(new BorderLayout(5, 5));
        atas.add(new JLabel("Judul Pengumuman: "), BorderLayout.WEST);
        atas.add(txtJudul, BorderLayout.CENTER);
        form.add(atas, BorderLayout.NORTH);
        form.add(new JScrollPane(txtPesan), BorderLayout.CENTER);
        form.add(btnKirim, BorderLayout.SOUTH);

        p.add(form, BorderLayout.NORTH);
        return p;
    }

    private JPanel buatPanelNotifikasi() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(new EmptyBorder(20, 20, 20, 20));
        JTextArea area = new JTextArea(
                "- Sistem SIPOLI aktif.\n"
                + "- Cek menu Konfirmasi H-1 untuk pasien besok yang belum konfirmasi.\n"
                + "- Cek menu Resep untuk permintaan obat yang menunggu diproses."
        );
        area.setEditable(false);
        p.add(new JScrollPane(area), BorderLayout.CENTER);
        return p;
    }

    private void ubahStatusReservasi(JTable tabel, String statusBaru) {
        int row = tabel.getSelectedRow();
        if (row >= 0) {
            String id = tabel.getValueAt(row, 0).toString();
            DBHelper.executeQuery("UPDATE reservasi SET status = '" + statusBaru + "' WHERE id_reservasi = " + id);
            refreshSemuaData();
        } else {
            JOptionPane.showMessageDialog(this, "Pilih baris data terlebih dahulu!");
        }
    }

    private void isiTabel(JTable tabel, String query, String[] kolom) {
        DefaultTableModel model = new DefaultTableModel(new Object[][]{}, kolom) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        try {
            ResultSet rs = DBHelper.selectQuery(query);
            while (rs != null && rs.next()) {
                Object[] row = new Object[kolom.length];
                for (int i = 0; i < kolom.length; i++) {
                    row[i] = rs.getObject(i + 1);
                }
                model.addRow(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        tabel.setModel(model);
    }

    private void refreshSemuaData() {
        panelBeranda.refreshDashboard();
        isiTabel(tblJadwal, "SELECT id_poli, nama_poli, kuota_harian FROM poli",
                new String[]{"ID", "Nama Poli", "Kuota Harian"});
        isiTabel(tblReservasiAll,
                "SELECT r.id_reservasi, p.nama, r.poli_tujuan, r.tanggal, r.jam_praktik, r.asal_reservasi, r.status "
                + "FROM reservasi r JOIN pasien p ON r.id_pasien = p.id_pasien ORDER BY r.id_reservasi DESC",
                new String[]{"ID", "Nama Pasien", "Poli", "Tanggal", "Jam", "Asal", "Status"});
        isiTabel(tblPasienAll, "SELECT id_pasien, nim_nip, nama, jenis_kelamin, no_hp, email FROM pasien",
                new String[]{"ID", "NIM/NIP", "Nama", "JK", "No HP", "Email"});
        isiTabel(tblKonfirmasi,
                "SELECT r.id_reservasi, p.nama, r.poli_tujuan, r.tanggal, r.status "
                + "FROM reservasi r JOIN pasien p ON r.id_pasien = p.id_pasien WHERE r.status = 'Menunggu'",
                new String[]{"ID", "Nama Pasien", "Poli", "Tanggal", "Status"});
        isiTabel(tblObatAll, "SELECT id, kode_obat, nama_obat, bentuk, satuan, stok, stok_minimum, keterangan FROM obat",
                new String[]{"ID", "Kode", "Nama Obat", "Bentuk", "Satuan", "Stok", "Stok Min", "Keterangan"});
        isiTabel(tblResep,
                "SELECT rs.id_resep, p.nama, o.nama_obat, rs.jumlah, rs.aturan_pakai, rs.status "
                + "FROM resep rs JOIN reservasi r ON rs.id_reservasi = r.id_reservasi "
                + "JOIN pasien p ON r.id_pasien = p.id_pasien JOIN obat o ON rs.id_obat = o.id",
                new String[]{"ID", "Pasien", "Obat", "Jumlah", "Aturan Pakai", "Status"});
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmAdminMain().setVisible(true));
    }
}