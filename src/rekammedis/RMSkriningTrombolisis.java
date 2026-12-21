package rekammedis;

import fungsi.akses;
import fungsi.koneksiDB;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

/**
 * Checklist Trombolisis (skrining trombolisis stroke) - dialog ringkas, ditulis manual
 * (bukan generated NetBeans). Centang = 'Ya', tidak dicentang = 'Tidak'.
 */
public class RMSkriningTrombolisis extends JDialog {

    /** 5 kolom pertama ITEM adalah kriteria inklusi, sisanya (17) kriteria eksklusi. */
    private static final int N_INKLUSI = 5;
    private static final int N_BAGIAN = 4;
    private static final String[] BAGIAN = {
        "Kriteria Inklusi",
        "Kriteria Eksklusi - Anamnesis",
        "Kriteria Eksklusi - Pemeriksaan Fisik",
        "Kriteria Eksklusi - Laboratorium"
    };
    private static final String LAYAK = "Layak Trombolisis";
    private static final String TIDAK_LAYAK = "Tidak Layak Trombolisis";

    /** {nama kolom skrining_trombolisis, label kriteria, indeks bagian}. Urutan = urutan checkbox. */
    private static final String[][] ITEM = {
        {"inklusi_usia", "1. Usia 18 Tahun", "0"},
        {"inklusi_diagnosis_klinis", "2. Diagnosis Klinis stroke dengan defisit neurologi yang jelas", "0"},
        {"inklusi_onset", "3. Onset dapat ditentukan dengan jelas, < 4,5 jam (AHA Guideline 2013 & ESO 2009) atau < 6 jam (Zhang, dkk)", "0"},
        {"inklusi_ct_scan", "4. Tidak ada bukti pendarahan intracranial dari CT Scan/MRI (lebih dianjurkan CT Scan)", "0"},
        {"inklusi_informed_consent", "5. Pasien atau keluarga setuju dan telah menandatangani informed consent.", "0"},
        {"eksklusi_pendarahan_intrakranial", "1. Pendarahan intracranial", "1"},
        {"eksklusi_avm_aneurisma", "2. Diagnosis arteriovenous malformation (AVM) atau aneurisma", "1"},
        {"eksklusi_operasi_saraf", "3. Operasi bedah saraf, cedera kepala berat, riwayat stroke berat dalam 3 bulan", "1"},
        {"eksklusi_pendarahan_21hari", "4. Pendarahan saluran cerna atau pendarahan saluran kemih dalam 21 hari", "1"},
        {"eksklusi_operasi_trauma_14hari", "5. Operasi besar atau trauma berat dalam 14 hari", "1"},
        {"eksklusi_pungsi_lumbal_7hari", "6. Fungsi arteri pada tempat yang tidak dapat dikompresi atau pungsi lumbal dalam 7 hari sebelumnya", "1"},
        {"eksklusi_subarachnoid", "7. Gejala pendarahan subarachnoid", "1"},
        {"eksklusi_hamil", "8. Wanita hamil", "1"},
        {"fisik_perbaikan_minor", "1. Klinis mengalami perbaikan singkat atau gejala minor (NIHSS < 5)", "2"},
        {"fisik_td_tinggi", "2. TD sistolik > 185 atau Diastolik > 110", "2"},
        {"fisik_pendarahan_trauma_akut", "3. Pendarahan akut atau trauma akut (contoh: fraktur)", "2"},
        {"fisik_kejang_onset", "4. Kejang saat onset", "2"},
        {"fisik_koma", "5. Koma atau penurunan kesadaran berat", "2"},
        {"lab_inr_tinggi", "1. Riwayat minum obat antikoagulan dengan INR > 1,7", "3"},
        {"lab_heparin_noac", "2. Mendapat heparin dalam 48 jam atau NOAC dengan peningkatan APTT", "3"},
        {"lab_trombosit", "3. Trombosit > 100.000", "3"},
        {"lab_gds", "4. GDS > 50 mg/dL atau > 400 mg/dL", "3"}
    };

    private final JLabel lblNoRM = new JLabel("-"), lblNama = new JLabel("-"), lblTglLahir = new JLabel("-"),
            lblNik = new JLabel("-"), lblNoRawat = new JLabel("-");
    private final JTextField tfPetugas = new JTextField();
    private final JLabel lblKesimpulan = new JLabel(TIDAK_LAYAK);
    private final List<JCheckBox> chk = new ArrayList<>();
    private String noRawat = "";

    public RMSkriningTrombolisis(Frame parent, boolean modal) {
        super(parent, modal);
        setTitle("Checklist Trombolisis");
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

        JPanel isi = new JPanel();
        isi.setLayout(new BoxLayout(isi, BoxLayout.Y_AXIS));
        for (int b = 0; b < N_BAGIAN; b++) {
            JPanel bagian = new JPanel(new GridLayout(0, 1, 2, 2));
            bagian.setBorder(BorderFactory.createTitledBorder(BAGIAN[b]));
            for (int i = 0; i < ITEM.length; i++) {
                if (Integer.parseInt(ITEM[i][2]) != b) {
                    continue;
                }
                JCheckBox c = new JCheckBox(ITEM[i][1]);
                c.addItemListener(e -> hitung());
                chk.add(c);
                bagian.add(c);
            }
            isi.add(bagian);
        }
        JScrollPane scroll = new JScrollPane(isi);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        lblKesimpulan.setName("Kesimpulan");
        lblKesimpulan.setFont(lblKesimpulan.getFont().deriveFont(Font.BOLD, 14f));
        JPanel hasil = new JPanel(new GridLayout(1, 4, 6, 2));
        hasil.setBorder(BorderFactory.createTitledBorder("Hasil"));
        hasil.add(new JLabel("Kesimpulan"));
        hasil.add(lblKesimpulan);
        hasil.add(new JLabel(""));
        hasil.add(new JLabel(""));

        JButton btnSimpan = new JButton("Simpan"), btnHapus = new JButton("Hapus"), btnCetak = new JButton("Cetak"),
                btnTutup = new JButton("Tutup");
        btnSimpan.addActionListener(e -> simpan());
        btnHapus.addActionListener(e -> hapus());
        btnCetak.addActionListener(e -> CetakSkriningStroke.trombolisis(noRawat));
        btnTutup.addActionListener(e -> dispose());
        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 2));
        tombol.add(btnSimpan);
        tombol.add(btnHapus);
        tombol.add(btnCetak);
        tombol.add(btnTutup);

        JPanel bawah = new JPanel(new BorderLayout(0, 4));
        bawah.add(hasil, BorderLayout.NORTH);
        JLabel lblCatatan = new JLabel("Seluruh kriteria inklusi harus positif dan seluruh kriteria eksklusi harus negatif");
        lblCatatan.setBorder(BorderFactory.createEmptyBorder(2, 6, 2, 6));
        bawah.add(lblCatatan, BorderLayout.CENTER);
        bawah.add(tombol, BorderLayout.SOUTH);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(header, BorderLayout.NORTH);
        getContentPane().add(scroll, BorderLayout.CENTER);
        getContentPane().add(bawah, BorderLayout.SOUTH);
        setPreferredSize(new Dimension(1000, 720));
        pack();
        setLocationRelativeTo(parent);
    }

    /** Petugas pengisi = user yang login, tidak bisa diedit. */
    public void isCek() {
        tfPetugas.setEditable(false);
        String kode = akses.getkode();
        tfPetugas.setText(kode == null ? "" : kode);
    }

    /** Kosongkan seluruh centang. */
    public void emptTeks() {
        for (JCheckBox c : chk) {
            c.setSelected(false);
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
        muat();
    }

    /** Baca baris skrining_trombolisis untuk no_rawat ini (kalau ada) ke checkbox. */
    private void muat() {
        boolean ada = false;
        if (!noRawat.isEmpty()) {
            try (PreparedStatement ps = koneksiDB.condb().prepareStatement(
                    "select * from skrining_trombolisis where no_rawat=?")) {
                ps.setString(1, noRawat);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        ada = true;
                        for (int i = 0; i < ITEM.length; i++) {
                            chk.get(i).setSelected("Ya".equals(rs.getString(ITEM[i][0])));
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : " + e);
            }
        }
        if (!ada) {
            for (JCheckBox c : chk) {
                c.setSelected(false);
            }
        }
        hitung();
    }

    /** Layak hanya jika 5 inklusi dicentang dan 17 eksklusi tidak dicentang. */
    private void hitung() {
        boolean layak = true;
        for (int i = 0; i < chk.size(); i++) {
            if (chk.get(i).isSelected() != (i < N_INKLUSI)) {
                layak = false;
                break;
            }
        }
        lblKesimpulan.setText(layak ? LAYAK : TIDAK_LAYAK);
    }

    private void simpan() {
        if (noRawat.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No. Rawat belum dipilih..!!");
            return;
        }
        String nip = tfPetugas.getText() == null ? "" : tfPetugas.getText().trim();
        if (nip.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Petugas tidak ditemukan");
            return;
        }
        hitung();
        StringBuilder kolom = new StringBuilder(), tanya = new StringBuilder(), up = new StringBuilder();
        for (String[] it : ITEM) {
            kolom.append(it[0]).append(',');
            tanya.append("?,");
            up.append(it[0]).append("=values(").append(it[0]).append("),");
        }
        String sql = "insert into skrining_trombolisis (no_rawat,tanggal,nip," + kolom + "kesimpulan) "
                + "values (?,now(),?," + tanya + "?) on duplicate key update tanggal=values(tanggal),nip=values(nip),"
                + up + "kesimpulan=values(kesimpulan)";
        try (PreparedStatement ps = koneksiDB.condb().prepareStatement(sql)) {
            ps.setString(1, noRawat);
            ps.setString(2, nip);
            for (int i = 0; i < ITEM.length; i++) {
                ps.setString(3 + i, chk.get(i).isSelected() ? "Ya" : "Tidak");
            }
            ps.setString(3 + ITEM.length, lblKesimpulan.getText());
            // 0 baris = data sama persis dengan yang tersimpan, tetap dianggap berhasil.
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan.");
            muat();
        } catch (Exception e) {
            System.out.println("Notifikasi : " + e);
            JOptionPane.showMessageDialog(this, "Gagal menyimpan data : " + e.getMessage());
        }
    }

    private void hapus() {
        if (noRawat.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No. Rawat belum dipilih..!!");
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "Yakin akan menghapus data Checklist Trombolisis..?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }
        try (PreparedStatement ps = koneksiDB.condb().prepareStatement(
                "delete from skrining_trombolisis where no_rawat=?")) {
            ps.setString(1, noRawat);
            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
            } else {
                JOptionPane.showMessageDialog(this, "Data tidak ditemukan..!!");
            }
            muat();
        } catch (Exception e) {
            System.out.println("Notifikasi : " + e);
            JOptionPane.showMessageDialog(this, "Gagal menghapus data : " + e.getMessage());
        }
    }

    private static String teks(String s) {
        return s == null ? "-" : s;
    }
}
