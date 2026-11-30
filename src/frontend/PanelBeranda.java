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
import backend.Reservasi;
import java.awt.*;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class PanelBeranda extends JPanel {

    private FrmAdminMain parentFrame;
    private JLabel lblTotalReservasi, lblKuotaTerisi, lblKonfirmasiH1, lblResepMenunggu;
    private JLabel lblTindakanKonseling, lblTindakanReschedule, lblTindakanResep;
    private JTable tblReservasiHariIni;
    private JLabel lblKuotaUmum, lblKuotaGigi, lblKuotaKonseling;
    private JProgressBar pbPoliUmum, pbPoliGigi, pbKonseling;

    public PanelBeranda(FrmAdminMain parentFrame) {
        this.parentFrame = parentFrame;
        setLayout(new BorderLayout(12, 12));
        setBorder(new EmptyBorder(15, 15, 15, 15));
        setBackground(new Color(234, 244, 245));

        JPanel pnlKonten = new JPanel();
        pnlKonten.setLayout(new BoxLayout(pnlKonten, BoxLayout.Y_AXIS));
        pnlKonten.setOpaque(false);

        // 1. Baris 4 Kartu KPI
        JPanel pnlKpi = new JPanel(new GridLayout(1, 4, 12, 0));
        pnlKpi.setOpaque(false);
        pnlKpi.setMaximumSize(new Dimension(Integer.MAX_VALUE, 95));

        lblTotalReservasi = buatAngkaLabel();
        lblKuotaTerisi = buatAngkaLabel();
        lblKonfirmasiH1 = buatAngkaLabel();
        lblResepMenunggu = buatAngkaLabel();

        pnlKpi.add(buatKartuKpi("Reservasi hari ini", lblTotalReservasi, Color.WHITE));
        pnlKpi.add(buatKartuKpi("Kuota terisi", lblKuotaTerisi, Color.WHITE));
        pnlKpi.add(buatKartuKpi("Konfirmasi H-1 menunggu", lblKonfirmasiH1, new Color(254, 246, 207)));
        pnlKpi.add(buatKartuKpi("Resep menunggu", lblResepMenunggu, new Color(225, 238, 255)));

        // 2. Box Perlu Tindakan
        JPanel pnlTindakan = new JPanel(new GridLayout(3, 1, 5, 5));
        pnlTindakan.setBackground(Color.WHITE);
        pnlTindakan.setBorder(BorderFactory.createTitledBorder("Perlu tindakan"));
        pnlTindakan.setMaximumSize(new Dimension(Integer.MAX_VALUE, 125));

        lblTindakanKonseling = new JLabel("0 Pasien besok belum konfirmasi");
        lblTindakanReschedule = new JLabel("0 Reservasi perlu reschedule");
        lblTindakanResep = new JLabel("0 Resep perlu diproses");

        pnlTindakan.add(buatBarisTindakan(lblTindakanKonseling, "konfirmasi", "Konfirmasi H-1"));
        pnlTindakan.add(buatBarisTindakan(lblTindakanReschedule, "reservasi", "Reservasi"));
        pnlTindakan.add(buatBarisTindakan(lblTindakanResep, "resep", "Resep"));

        // 3. Box Tabel Reservasi Hari Ini
        JPanel pnlTabel = new JPanel(new BorderLayout(5, 5));
        pnlTabel.setBackground(Color.WHITE);
        pnlTabel.setBorder(BorderFactory.createTitledBorder("Reservasi hari ini"));

        JButton btnLihatSemua = new JButton("Lihat semua");
        btnLihatSemua.addActionListener(e -> parentFrame.bukaMenu("reservasi", "Reservasi"));
        JPanel pnlTopTabel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pnlTopTabel.setOpaque(false);
        pnlTopTabel.add(btnLihatSemua);

        tblReservasiHariIni = new JTable();
        tblReservasiHariIni.setRowHeight(26);
        JScrollPane spTabel = new JScrollPane(tblReservasiHariIni);
        spTabel.setPreferredSize(new Dimension(600, 170));

        pnlTabel.add(pnlTopTabel, BorderLayout.NORTH);
        pnlTabel.add(spTabel, BorderLayout.CENTER);

        // 4. Box Kuota Hari Ini
        JPanel pnlKuota = new JPanel(new GridLayout(3, 1, 6, 6));
        pnlKuota.setBackground(Color.WHITE);
        pnlKuota.setBorder(BorderFactory.createTitledBorder("Kuota hari ini"));
        pnlKuota.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        lblKuotaUmum = new JLabel("0/10");
        lblKuotaGigi = new JLabel("0/5");
        lblKuotaKonseling = new JLabel("0/5");
        pbPoliUmum = new JProgressBar();
        pbPoliGigi = new JProgressBar();
        pbKonseling = new JProgressBar();

        pnlKuota.add(buatBarisKuota("Poli Umum", lblKuotaUmum, pbPoliUmum));
        pnlKuota.add(buatBarisKuota("Poli Gigi", lblKuotaGigi, pbPoliGigi));
        pnlKuota.add(buatBarisKuota("Konseling", lblKuotaKonseling, pbKonseling));

        pnlKonten.add(pnlKpi);
        pnlKonten.add(Box.createVerticalStrut(12));
        pnlKonten.add(pnlTindakan);
        pnlKonten.add(Box.createVerticalStrut(12));
        pnlKonten.add(pnlTabel);
        pnlKonten.add(Box.createVerticalStrut(12));
        pnlKonten.add(pnlKuota);

        add(new JScrollPane(pnlKonten), BorderLayout.CENTER);
        refreshDashboard();
    }

    private JLabel buatAngkaLabel() {
        JLabel lbl = new JLabel("0");
        lbl.setFont(new Font("SansSerif", Font.BOLD, 24));
        return lbl;
    }

    private JPanel buatKartuKpi(String judul, JLabel lblAngka, Color bg) {
        JPanel card = new JPanel(new BorderLayout(5, 5));
        card.setBackground(bg);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 220, 225)),
                new EmptyBorder(10, 14, 10, 14)
        ));
        card.add(new JLabel(judul), BorderLayout.NORTH);
        card.add(lblAngka, BorderLayout.CENTER);
        return card;
    }

    private JPanel buatBarisTindakan(JLabel lblTeks, String cardTujuan, String judulMenu) {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        JButton btnLihat = new JButton("Lihat >");
        btnLihat.addActionListener(e -> parentFrame.bukaMenu(cardTujuan, judulMenu));
        row.add(lblTeks, BorderLayout.WEST);
        row.add(btnLihat, BorderLayout.EAST);
        return row;
    }

    private JPanel buatBarisKuota(String namaPoli, JLabel lblInfo, JProgressBar pb) {
        JPanel row = new JPanel(new BorderLayout(5, 3));
        row.setOpaque(false);
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(new JLabel(namaPoli), BorderLayout.WEST);
        top.add(lblInfo, BorderLayout.EAST);
        pb.setForeground(new Color(20, 89, 96));
        row.add(top, BorderLayout.NORTH);
        row.add(pb, BorderLayout.CENTER);
        return row;
    }

    public void refreshDashboard() {
        loadKPI();
        tampilkanData();
        loadKuota();
    }

    private void loadKPI() {
        try {
            ResultSet rs1 = DBHelper.selectQuery("SELECT COUNT(*) AS jml FROM reservasi WHERE tanggal = CURDATE()");
            if (rs1 != null && rs1.next()) lblTotalReservasi.setText(rs1.getString("jml"));

            ResultSet rs2 = DBHelper.selectQuery("SELECT COUNT(*) AS jml FROM reservasi WHERE tanggal = CURDATE() AND status <> 'Dibatalkan'");
            if (rs2 != null && rs2.next()) lblKuotaTerisi.setText(rs2.getString("jml") + "/20");

            ResultSet rs3 = DBHelper.selectQuery("SELECT COUNT(*) AS jml FROM reservasi WHERE tanggal = DATE_ADD(CURDATE(), INTERVAL 1 DAY) AND status = 'Menunggu'");
            if (rs3 != null && rs3.next()) {
                String jml = rs3.getString("jml");
                lblKonfirmasiH1.setText(jml);
                lblTindakanKonseling.setText(jml + " Pasien besok belum konfirmasi");
            }

            ResultSet rs4 = DBHelper.selectQuery("SELECT COUNT(*) AS jml FROM reservasi WHERE status = 'Reschedule'");
            if (rs4 != null && rs4.next()) {
                lblTindakanReschedule.setText(rs4.getString("jml") + " Reservasi perlu reschedule");
            }

            ResultSet rs5 = DBHelper.selectQuery("SELECT COUNT(*) AS jml FROM resep WHERE status = 'Menunggu'");
            if (rs5 != null && rs5.next()) {
                String jml = rs5.getString("jml");
                lblResepMenunggu.setText(jml);
                lblTindakanResep.setText(jml + " Resep perlu diproses");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void tampilkanData() {
        String[] kolom = {"Pasien", "Poli", "Jam Praktik", "Asal", "Status"};
        DefaultTableModel model = new DefaultTableModel(new Object[][]{}, kolom) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        ArrayList<Reservasi> list = new Reservasi().getHariIni();
        for (Reservasi r : list) {
            model.addRow(new Object[]{
                r.getPasien().getNama(), r.getPoliTujuan(), r.getJamPraktik(), r.getAsalReservasi(), r.getStatus()
            });
        }
        tblReservasiHariIni.setModel(model);
    }

    private void loadKuota() {
        try {
            String[] daftarPoli = {"Poli Umum", "Poli Gigi", "Konseling"};
            int[] maksKuota = {10, 5, 5};
            JProgressBar[] bars = {pbPoliUmum, pbPoliGigi, pbKonseling};
            JLabel[] labels = {lblKuotaUmum, lblKuotaGigi, lblKuotaKonseling};

            for (int i = 0; i < daftarPoli.length; i++) {
                ResultSet rs = DBHelper.selectQuery(
                    "SELECT COUNT(*) AS jml FROM reservasi WHERE tanggal = CURDATE() AND status <> 'Dibatalkan' AND poli_tujuan = '" + daftarPoli[i] + "'"
                );
                int terisi = (rs != null && rs.next()) ? rs.getInt("jml") : 0;
                bars[i].setMaximum(maksKuota[i]);
                bars[i].setValue(terisi);

                if (terisi >= maksKuota[i]) {
                    labels[i].setText(terisi + "/" + maksKuota[i] + " penuh");
                    labels[i].setForeground(Color.RED);
                    bars[i].setForeground(Color.RED);
                } else {
                    labels[i].setText(terisi + "/" + maksKuota[i]);
                    labels[i].setForeground(Color.DARK_GRAY);
                    bars[i].setForeground(new Color(20, 89, 96));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}