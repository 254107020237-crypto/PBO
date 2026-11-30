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

    private JTable tblObatAll;
    private JTextField txtCariObat;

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
        tblObatAll = new JTable();

        pnlContent.add(panelBeranda, "beranda");
        pnlContent.add(buatPanelKosong(), "jadwal");
        pnlContent.add(buatPanelKosong(), "reservasi");
        pnlContent.add(buatPanelKosong(), "master");
        pnlContent.add(buatPanelKosong(), "konfirmasi");
        pnlContent.add(buatPanelObat(), "obat");
        pnlContent.add(buatPanelKosong(), "resep");
        pnlContent.add(buatPanelKosong(), "informasi");
        pnlContent.add(buatPanelKosong(), "notifikasi");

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

    private JPanel buatPanelKosong() {
        return new JPanel();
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

        // Baris Tombol Aksi (Kiri) & Kolom Pencarian (Kanan)
        JPanel pnlAksi = new JPanel(new BorderLayout(10, 0));

        JPanel pnlTombolKiri = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        JButton btnSimpan = new JButton("Simpan Obat");
        JButton btnHapus = new JButton("Hapus Obat Terpilih");
        pnlTombolKiri.add(btnSimpan);
        pnlTombolKiri.add(btnHapus);

        JPanel pnlCariKanan = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        txtCariObat = new JTextField(18);
        JButton btnCari = new JButton("Cari");
        JButton btnReset = new JButton("Reset");
        pnlCariKanan.add(new JLabel("Cari Obat:"));
        pnlCariKanan.add(txtCariObat);
        pnlCariKanan.add(btnCari);
        pnlCariKanan.add(btnReset);

        pnlAksi.add(pnlTombolKiri, BorderLayout.WEST);
        pnlAksi.add(pnlCariKanan, BorderLayout.EAST);

        JPanel pnlAtas = new JPanel(new BorderLayout(8, 8));
        pnlAtas.add(pnlInput, BorderLayout.CENTER);
        pnlAtas.add(pnlAksi, BorderLayout.SOUTH);

        btnSimpan.addActionListener(e -> {
            if (txtKode.getText().trim().isEmpty() || txtNama.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Kode dan Nama Obat wajib diisi!");
                return;
            }
            String sql = "INSERT INTO obat (kode_obat, nama_obat, bentuk, satuan, stok, stok_minimum, keterangan) VALUES ('"
                    + txtKode.getText().trim() + "', '" + txtNama.getText().trim() + "', '" + txtBentuk.getText().trim() + "', '"
                    + txtSatuan.getText().trim() + "', " + txtStok.getText().trim() + ", 5, '" + txtKet.getText().trim() + "')";
            DBHelper.executeQuery(sql);
            txtKode.setText("");
            txtNama.setText("");
            txtKet.setText("");
            txtCariObat.setText("");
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

        btnCari.addActionListener(e -> cariObat(txtCariObat.getText()));
        txtCariObat.addActionListener(e -> cariObat(txtCariObat.getText()));
        btnReset.addActionListener(e -> {
            txtCariObat.setText("");
            refreshSemuaData();
        });

        tblObatAll.setRowHeight(26);
        p.add(pnlAtas, BorderLayout.NORTH);
        p.add(new JScrollPane(tblObatAll), BorderLayout.CENTER);
        return p;
    }

    private void cariObat(String keyword) {
        String kw = keyword.trim().replace("'", "''");
        String sql = "SELECT id, kode_obat, nama_obat, bentuk, satuan, stok, stok_minimum, keterangan FROM obat "
                + "WHERE kode_obat LIKE '%" + kw + "%' "
                + "OR nama_obat LIKE '%" + kw + "%' "
                + "OR bentuk LIKE '%" + kw + "%' "
                + "OR keterangan LIKE '%" + kw + "%'";
        isiTabel(tblObatAll, sql,
                new String[]{"ID", "Kode", "Nama Obat", "Bentuk", "Satuan", "Stok", "Stok Min", "Keterangan"});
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
        isiTabel(tblObatAll, "SELECT id, kode_obat, nama_obat, bentuk, satuan, stok, stok_minimum, keterangan FROM obat",
                new String[]{"ID", "Kode", "Nama Obat", "Bentuk", "Satuan", "Stok", "Stok Min", "Keterangan"});
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmAdminMain().setVisible(true));
    }
}