package rekammedis;

import fungsi.akses;
import fungsi.koneksiDB;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.event.ItemEvent;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 * Skrining NIHSS (Stroke) - dialog ringkas, ditulis manual (bukan generated NetBeans).
 */
public class RMSkriningNIHSS extends JDialog {

    /** {kolom tabel, judul item, opsi...} - urutan sama dengan urutan kolom skor_1a..skor_11. */
    private static final String[][] ITEM = {
        {"skor_1a", "1a. Tingkat Kesadaran",
            "0 = Sadar Penuh",
            "1 = Tidak sadar penuh: dapat dibangunkan dengan stimulasi minor (suara)",
            "2 = Tidak sadar penuh: dapat berespon dengan stimulasi berulang atau stimulasi nyeri",
            "3 = Koma: tidak sadar dan tidak berespon dengan stimulasi apapun"},
        {"skor_1b", "1b. Menjawab Pertanyaan",
            "0 = Benar Semua",
            "1 = 1 benar/ETT/disartria",
            "2 = Salah semua/afasia/stupor/koma"},
        {"skor_1c", "1c. Mengikuti Perintah",
            "0 = Mampu melakukan 2 perintah",
            "1 = Mampu melakukan 1 perintah",
            "2 = Tidak mampu melakukan perintah"},
        {"skor_2", "2. Gaze (gerakan mata konyugat horizontal)",
            "0 = Normal",
            "1 = Paresis gaze parsial pada 1 atau 2 mata",
            "2 = Forced deviation, atau paresis gaze total tidak dapat diatasi dengan maneuver okulosefalik"},
        {"skor_3", "3. Visual (lapang pandang pada tes konfrontasi)",
            "0 = Tidak ada gangguan",
            "1 = Hemianopia parsial",
            "2 = Hemianopia komplit",
            "3 = Hemianopia bilateral"},
        {"skor_4", "4. Paresis Wajah",
            "0 = Normal",
            "1 = Paralisis minor (sulcus nasolabial rata, asimetri saat tersenyum)",
            "2 = Paralisis parsial (paralisis total atau near total dari wajah bagian bawah)",
            "3 = Paralisis komplit dari satu atau kedua sisi wajah"},
        {"skor_5a", "5a. Motorik Lengan - KANAN",
            "0 = Tidak ada drift: lengan dapat diangkat 90 (45) selama minimal 10 detik penuh",
            "1 = Drift, turun sebelum 10 detik, tidak mengenai tempat tidur",
            "2 = Ada upaya melawan gravitasi: jatuh mengenai tempat tidur namun ada upaya melawan gravitasi",
            "3 = Tidak ada upaya melawan gravitasi, hanya bergeser",
            "4 = Tidak ada gerakan",
            "UN = Amputasi atau fusi sendi"},
        {"skor_5b", "5b. Motorik Lengan - KIRI",
            "0 = Tidak ada drift: lengan dapat diangkat 90 (45) selama minimal 10 detik penuh",
            "1 = Drift, turun sebelum 10 detik, tidak mengenai tempat tidur",
            "2 = Ada upaya melawan gravitasi: jatuh mengenai tempat tidur namun ada upaya melawan gravitasi",
            "3 = Tidak ada upaya melawan gravitasi, hanya bergeser",
            "4 = Tidak ada gerakan",
            "UN = Amputasi atau fusi sendi"},
        {"skor_6a", "6a. Motorik Tungkai - KANAN",
            "0 = Tidak ada drift: tungkai dapat dipertahankan dalam posisi 30 minimal 5 detik",
            "1 = Drift: tungkai jatuh persis 5 detik, namun tidak mengenai tempat tidur",
            "2 = Ada upaya melawan gravitasi: tungkai jatuh mengenai tempat tidur dalam 5 detik",
            "3 = Tidak ada upaya melawan gravitasi",
            "4 = Tidak ada gerakan",
            "UN = amputasi atau fusi sendi"},
        {"skor_6b", "6b. Motorik Tungkai - KIRI",
            "0 = Tidak ada drift: tungkai dapat dipertahankan dalam posisi 30 minimal 5 detik",
            "1 = Drift: tungkai jatuh persis 5 detik, namun tidak mengenai tempat tidur",
            "2 = Ada upaya melawan gravitasi: tungkai jatuh mengenai tempat tidur dalam 5 detik",
            "3 = Tidak ada upaya melawan gravitasi",
            "4 = Tidak ada gerakan",
            "UN = amputasi atau fusi sendi"},
        {"skor_7", "7. Ataksi anggota gerak",
            "0 = Tidak ada ataksia",
            "1 = Ataksia pada satu ekstremitas",
            "2 = Ataksia pada 2 atau lebih ekstremitas",
            "UN = Amputasi atau fusi sendi"},
        {"skor_8", "8. Sensorik",
            "0 = Normal",
            "1 = Gangguan sensorik ringan-sedang",
            "2 = Gangguan sensorik berat"},
        {"skor_9", "9. Bahasa Terbalik",
            "0 = Normal; tidak ada afasia",
            "1 = Afasia ringan-sedang",
            "2 = Afasia berat",
            "3 = Mutisme, afasia global"},
        {"skor_10", "10. Disartria",
            "0 = Normal",
            "1 = Disartria ringan-sedang",
            "2 = Disartria berat",
            "UN = Intubasi atau hambatan fisik lain"},
        {"skor_11", "11. Pengabaian & Inatensi (Neglect)",
            "0 = Tidak ada neglect",
            "1 = Tidak ada atensi pada salah satu modalitas",
            "2 = Tidak ada atensi pada lebih dari satu modalitas"}
    };

    private final List<JComboBox<String>> cmb = new ArrayList<>();
    private final JLabel lblNoRM = new JLabel("-"), lblNama = new JLabel("-"), lblTglLahir = new JLabel("-"),
            lblNik = new JLabel("-"), lblNoRawat = new JLabel("-");
    private final JTextField tfPetugas = new JTextField();
    private final JLabel lblTotal = new JLabel("0");
    private final JLabel lblKesimpulan = new JLabel(kesimpulan(0));
    private final DefaultTableModel modelRiwayat = new DefaultTableModel(
            new Object[]{"Tanggal", "Total", "Kesimpulan", "tanggal"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tbRiwayat = new JTable(modelRiwayat);
    private String noRawat = "";

    public RMSkriningNIHSS(Frame parent, boolean modal) {
        super(parent, modal);
        setTitle("Skrining NIHSS (Stroke)");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel header = new JPanel(new GridLayout(3, 4, 6, 2));
        header.setBorder(BorderFactory.createTitledBorder("Data Pasien"));
        header.add(new JLabel("No. RM"));
        header.add(lblNoRM);
        header.add(new JLabel("Nama"));
        header.add(lblNama);
        header.add(new JLabel("Tgl. Lahir"));
        header.add(lblTglLahir);
        header.add(new JLabel("NIK"));
        header.add(lblNik);
        header.add(new JLabel("No. Rawat"));
        header.add(lblNoRawat);
        header.add(new JLabel("Petugas"));
        header.add(tfPetugas);

        JPanel items = new JPanel(new GridLayout(0, 2, 6, 2));
        for (String[] it : ITEM) {
            items.add(new JLabel(it[1]));
            JComboBox<String> c = new JComboBox<>();
            c.addItem("Pilih...");
            for (int i = 2; i < it.length; i++) {
                c.addItem(it[i]);
            }
            c.addItemListener(e -> {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    hitung();
                }
            });
            cmb.add(c);
            items.add(c);
        }

        lblTotal.setName("Total");
        lblTotal.setFont(lblTotal.getFont().deriveFont(Font.BOLD, 16f));
        lblKesimpulan.setName("Kesimpulan");
        lblKesimpulan.setFont(lblKesimpulan.getFont().deriveFont(Font.BOLD, 14f));
        JPanel hasil = new JPanel(new GridLayout(1, 4, 6, 2));
        hasil.setBorder(BorderFactory.createTitledBorder("Hasil"));
        hasil.add(new JLabel("Total"));
        hasil.add(lblTotal);
        hasil.add(new JLabel("Kesimpulan"));
        hasil.add(lblKesimpulan);

        JButton btnSimpan = new JButton("Simpan"), btnHapus = new JButton("Hapus"), btnCetak = new JButton("Cetak"),
                btnTutup = new JButton("Tutup");
        btnSimpan.addActionListener(e -> simpan());
        btnHapus.addActionListener(e -> hapus());
        btnCetak.addActionListener(e -> CetakSkriningStroke.nihss(noRawat));
        btnTutup.addActionListener(e -> dispose());
        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 2));
        tombol.add(btnSimpan);
        tombol.add(btnHapus);
        tombol.add(btnCetak);
        tombol.add(btnTutup);

        tbRiwayat.getColumnModel().getColumn(0).setPreferredWidth(160);
        tbRiwayat.getColumnModel().getColumn(1).setPreferredWidth(50);
        tbRiwayat.getColumnModel().getColumn(2).setPreferredWidth(260);
        tbRiwayat.removeColumn(tbRiwayat.getColumnModel().getColumn(3));
        tbRiwayat.setFillsViewportHeight(true);
        JPanel pRiwayat = new JPanel(new BorderLayout());
        pRiwayat.setBorder(BorderFactory.createTitledBorder("Riwayat Pemeriksaan"));
        pRiwayat.add(new JScrollPane(tbRiwayat));
        pRiwayat.setPreferredSize(new Dimension(600, 150));

        JPanel south = new JPanel(new BorderLayout(0, 4));
        south.add(hasil, BorderLayout.NORTH);
        south.add(tombol, BorderLayout.CENTER);
        south.add(pRiwayat, BorderLayout.SOUTH);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(header, BorderLayout.NORTH);
        getContentPane().add(new JScrollPane(items), BorderLayout.CENTER);
        getContentPane().add(south, BorderLayout.SOUTH);
        setSize(1000, 760);
        setLocationRelativeTo(parent);
    }

    /** Petugas pengisi = user yang login, tidak bisa diedit. */
    public void isCek() {
        tfPetugas.setEditable(false);
        String kode = akses.getkode();
        tfPetugas.setText(kode == null ? "" : kode);
    }

    /** Reset seluruh combo ke kondisi awal. */
    public void emptTeks() {
        for (JComboBox<String> c : cmb) {
            c.setSelectedIndex(0);
        }
        hitung();
    }

    public void setNoRm(String noRawat, java.util.Date tanggal) {
        this.noRawat = noRawat == null ? "" : noRawat.trim();
        lblNoRawat.setText(this.noRawat.isEmpty() ? "-" : this.noRawat);
        lblNoRM.setText("-");
        lblNama.setText("-");
        lblTglLahir.setText("-");
        lblNik.setText("-");
        emptTeks();
        if (!this.noRawat.isEmpty()) {
            try (PreparedStatement ps = koneksiDB.condb().prepareStatement(
                    "select reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.tgl_lahir,pasien.no_ktp "
                    + "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                    + "where reg_periksa.no_rawat=?")) {
                ps.setString(1, this.noRawat);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        lblNoRM.setText(teks(rs.getString("no_rkm_medis")));
                        lblNama.setText(teks(rs.getString("nm_pasien")));
                        lblTglLahir.setText(teks(rs.getString("tgl_lahir")));
                        lblNik.setText(teks(rs.getString("no_ktp")));
                    }
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : " + e);
            }
        }
        muatRiwayat();
    }

    private void muatRiwayat() {
        modelRiwayat.setRowCount(0);
        if (noRawat.isEmpty()) {
            return;
        }
        try (PreparedStatement ps = koneksiDB.condb().prepareStatement(
                "select tanggal,total,kesimpulan from skrining_nihss where no_rawat=? order by tanggal desc")) {
            ps.setString(1, noRawat);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String tgl = teks(rs.getString("tanggal"));
                    modelRiwayat.addRow(new Object[]{tgl, teks(rs.getString("total")), teks(rs.getString("kesimpulan")), tgl});
                }
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : " + e);
        }
    }

    private void hitung() {
        int total = 0;
        for (int i = 0; i < cmb.size(); i++) {
            String v = nilai(pilihan(i));
            if (!v.isEmpty() && Character.isDigit(v.charAt(0))) {
                total += Integer.parseInt(v);
            }
        }
        lblTotal.setText(String.valueOf(total));
        lblKesimpulan.setText(kesimpulan(total));
    }

    private void simpan() {
        if (noRawat.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No. Rawat belum dipilih..!!");
            return;
        }
        String nip = tfPetugas.getText() == null ? "" : tfPetugas.getText().trim();
        if (nip.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Petugas belum diisi..!!");
            return;
        }
        hitung();
        StringBuilder kolom = new StringBuilder(), tanya = new StringBuilder();
        for (int i = 0; i < ITEM.length; i++) {
            kolom.append(ITEM[i][0]).append(',');
            tanya.append("?,");
        }
        String sql = "insert into skrining_nihss (no_rawat,tanggal,nip," + kolom + "total,kesimpulan) values (?,?,?,"
                + tanya + "?,?)";
        try (PreparedStatement ps = koneksiDB.condb().prepareStatement(sql)) {
            ps.setString(1, noRawat);
            ps.setTimestamp(2, new Timestamp(System.currentTimeMillis()));
            ps.setString(3, nip);
            for (int i = 0; i < ITEM.length; i++) {
                ps.setString(4 + i, nilai(pilihan(i)));
            }
            ps.setInt(4 + ITEM.length, Integer.parseInt(lblTotal.getText()));
            ps.setString(5 + ITEM.length, lblKesimpulan.getText());
            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(this, "Data berhasil disimpan.");
                emptTeks();
                muatRiwayat();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menyimpan data..!!");
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : " + e);
            JOptionPane.showMessageDialog(this, "Gagal menyimpan data : " + e.getMessage());
        }
    }

    private void hapus() {
        int baris = tbRiwayat.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data riwayat yang akan dihapus..!!");
            return;
        }
        String tgl = String.valueOf(modelRiwayat.getValueAt(baris, 3));
        if (JOptionPane.showConfirmDialog(this, "Yakin akan menghapus data tanggal " + tgl + " ..?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }
        try (PreparedStatement ps = koneksiDB.condb().prepareStatement(
                "delete from skrining_nihss where no_rawat=? and tanggal=?")) {
            ps.setString(1, noRawat);
            ps.setString(2, tgl);
            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
                muatRiwayat();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data..!!");
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : " + e);
            JOptionPane.showMessageDialog(this, "Gagal menghapus data : " + e.getMessage());
        }
    }

    private String pilihan(int i) {
        Object o = cmb.get(i).getSelectedItem();
        return o == null ? "" : o.toString();
    }

    /** Ambil nilai awal opsi: '0'..'4' atau 'UN'; 'Pilih...' dihitung 0. */
    private static String nilai(String opsi) {
        if (opsi == null) {
            return "0";
        }
        String s = opsi.trim();
        if (s.isEmpty() || s.startsWith("Pilih")) {
            return "0";
        }
        int i = 0;
        while (i < s.length() && Character.isLetterOrDigit(s.charAt(i))) {
            i++;
        }
        return i == 0 ? "0" : s.substring(0, i);
    }

    private static String kesimpulan(int total) {
        if (total == 0) {
            return "Tidak ada gejala stroke";
        } else if (total <= 4) {
            return "Stroke ringan";
        } else if (total <= 15) {
            return "Stroke sedang";
        } else if (total <= 20) {
            return "Stroke sedang-berat";
        }
        return "Stroke berat";
    }

    private static String teks(String s) {
        return s == null ? "-" : s;
    }
}
