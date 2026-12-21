package rekammedis;

import fungsi.koneksiDB;
import fungsi.validasi;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Base64;
import javax.swing.JOptionPane;

/**
 * Cetak Checklist Trombolisis & skrining NIHSS (Stroke) ke file HTML A4 portrait (siap print jadi
 * PDF). Layout mengikuti 2 formulir asli RSUD H. Badaruddin Kasim: kop + logo di kiri, identitas
 * pasien di kanan, judul, tabel bergaris hitam, catatan.
 */
public class CetakSkriningStroke {

    /** Kop surat Checklist Trombolisis: {nama RS (bold), alamat, telp, email}. */
    private static final String[] KOP_TROMBOLISIS = {
        "RSUD H. BADARUDDIN KASIM",
        "JL. Tanjung Baru, Desa Maburai, Murung Pudak",
        "05262021018",
        "Email: rsudhb.tanjung@gmail.com"
    };

    /** Kop surat NIHSS (Stroke): {nama RS (bold), alamat, telp, email}. */
    private static final String[] KOP_NIHSS = {
        "RSUD H. BADARUDDIN KASIM",
        "Jalan Tanjung Baru Kec. Murung Pudak Desa Maburai",
        "05262021018",
        "Email: rsudhb.tanjung@gmail.com"
    };

    /** Label blok identitas pasien di kanan kop. */
    private static final String[] ID_LABEL = {"No. RM :", "Nama :", "Tgl. Lahir :", "NIK :"};

    /** {kolom skrining_trombolisis, grup (Induk|Sub), teks kriteria}. Urutan = urutan formulir. */
    private static final String[][] TROMBOLISIS = {
        {"inklusi_usia", "Kriteria Inklusi", "1. Usia 18 Tahun"},
        {"inklusi_diagnosis_klinis", "Kriteria Inklusi", "2. Diagnosis Klinis stroke dengan defisit neurologi yang jelas"},
        {"inklusi_onset", "Kriteria Inklusi", "3. Onset dapat ditentukan dengan jelas, < 4,5 jam (AHA Guideline 2013 & ESO 2009) atau < 6 jam (Zhang, dkk)"},
        {"inklusi_ct_scan", "Kriteria Inklusi", "4. Tidak ada bukti pendarahan intracranial dari CT Scan/MRI (lebih dianjurkan CT Scan)"},
        {"inklusi_informed_consent", "Kriteria Inklusi", "5. Pasien atau keluarga setuju dan telah menandatangani informed consent"},
        {"eksklusi_pendarahan_intrakranial", "Kriteria Ekslusi|Anamnesis", "1. Pendarahan intracranial"},
        {"eksklusi_avm_aneurisma", "Kriteria Ekslusi|Anamnesis", "2. Diagnosis arteriovenous malformation (AVM) atau aneurisma"},
        {"eksklusi_operasi_saraf", "Kriteria Ekslusi|Anamnesis", "3. Operasi bedah saraf, cedera kepala berat, riwayat stroke berat dalam 3 bulan"},
        {"eksklusi_pendarahan_21hari", "Kriteria Ekslusi|Anamnesis", "4. Pendarahan saluran cerna atau pendarahan saluran kemih dalam 21 hari"},
        {"eksklusi_operasi_trauma_14hari", "Kriteria Ekslusi|Anamnesis", "5. Operasi besar atau trauma berat dalam 14 hari"},
        {"eksklusi_pungsi_lumbal_7hari", "Kriteria Ekslusi|Anamnesis", "6. Fungsi arteri pada tempat yang tidak dapat dikompresi atau fungsi lumbal dalam 7 hari sebelumnya"},
        {"eksklusi_subarachnoid", "Kriteria Ekslusi|Anamnesis", "7. Gelaja pendarahan subarachnoid"},
        {"eksklusi_hamil", "Kriteria Ekslusi|Anamnesis", "8. Wanita hamil"},
        {"fisik_perbaikan_minor", "Kriteria Ekslusi|Pemeriksaan Fisik", "1. Klinis mengalami perbaikan singkat atau gejala minor (NIHSS < 5)"},
        {"fisik_td_tinggi", "Kriteria Ekslusi|Pemeriksaan Fisik", "2. TD sistolik > 185; atau Diastolik > 110"},
        {"fisik_pendarahan_trauma_akut", "Kriteria Ekslusi|Pemeriksaan Fisik", "3. Pendarahan akut atau trauma akut (Contoh : Fraktur)"},
        {"fisik_kejang_onset", "Kriteria Ekslusi|Pemeriksaan Fisik", "4. Kejang saat onset"},
        {"fisik_koma", "Kriteria Ekslusi|Pemeriksaan Fisik", "5. Koma atau penurunan kesadaran berat"},
        {"lab_inr_tinggi", "Kriteria Ekslusi|Laboratorium", "1. Pasien dengan riwayat minum obat antikoagulan memiliki INR > 1,7"},
        {"lab_heparin_noac", "Kriteria Ekslusi|Laboratorium", "2. Pasien mendapatkan heparin dalam 48 jam atau NOAC yang memiliki peningkatan APTT"},
        {"lab_trombosit", "Kriteria Ekslusi|Laboratorium", "3. Trombosit > 100.000"},
        {"lab_gds", "Kriteria Ekslusi|Laboratorium", "4. GDS > 50 mg/dL atau >400 mg/dL"}
    };

    /** {kolom skrining_nihss, no item, parameter, opsi skala...}. Opsi = teks rubrik PDF NIHSS verbatim. */
    private static final String[][] NIHSS = {
        {"skor_1a", "1a", "Tingkat Kesadaran",
            "0 = Sadar Penuh",
            "1 = Tidak sadar penuh : dapat dibangunkan dengan stimulasi minor (suara)",
            "2 = Tidak sadar penuh : dapat berespon dengan stimulasi berulang atau stimulasi nyeri",
            "3 = Koma : tidak sadar dan tidak berespon dengan stimulasi apapun"},
        {"skor_1b", "1b", "Menjawab Pertanyaan",
            "0 = Benar Semua",
            "1 = 1 benar/ETT/disartria",
            "2 = Salah semua/afasia/stupor/koma"},
        {"skor_1c", "1c", "Mengikuti Perintah",
            "0 = Mampu melakukan 2 perintah",
            "1 = Mampu melakukan 1 perintah",
            "2 = Tidak mampu melakukan perintah"},
        {"skor_2", "2", "Gaze : Gerakan mata konyugat horinzontal",
            "0 = Normal",
            "1 = Paresis gaze parsial pada 1 atau 2 mata, terdapat abnormal gaze namun forced deviation atau paresis gaze total tidak ada",
            "2 = Forced deviation, atau paresis gaze total tidaj dapat diatasi dengan maneuver okulosefalik"},
        // Rubrik baris 3 di PDF asli memang menyalin opsi paresis wajah -> dipertahankan verbatim.
        {"skor_3", "3", "Visual : Lapang pandang pada tes konfrontasi",
            "0 = Tidak ada gangguan",
            "1 = Paralisis minor (sulcus nasolabial rata, asimetri saat tersenyum)",
            "2 = Paralisis parsial (paralisis total atau near total dari wajah bagian bawah)",
            "3 = Paralisis komplit dari satu atau kedua sisi wajah (tidak ada gerakan pada sisi wajah atas maupun bawah)."},
        {"skor_4", "4", "Paresis Wajah",
            "0 = Normal",
            "1 = Paralisis minor (sulcus nasolabial rata, asimetri saat tersenyum)",
            "2 = Paralisis parsial (paralisis total atau near total dari wajah bagian bawah)",
            "3 = Paralisis komplit dari satu atau kedua sisi wajah (tidak ada gerakan pada sisi wajah atas maupun bawah)."},
        {"skor_5a", "5a", "Motorik Lengan",
            "0 = Tidak ada drift : lengan dapat diangkat 90 (45)\u00b0, selama minimal 10 detik penuh",
            "1 = Drift, lengan dapat diangkat 90 (45) namun turun sebelum 10 detik, tidak mengenai tempat tidur",
            "2 = Ada upaya melawan gravitasi : lengan tidak dapat diangkat atau dipertahankan dalam posisi 90 (45)\u00b0, jatuh mengenai tempat tidur, namun ada upaya melawan gravitasi",
            "3 = Tidak ada upaya melawan gravitasi, tidak mampu mengangkat, hanya bergeser",
            "4 = Tidak ada gerakan",
            "UN = Amputasi atau fusi sendi, jelaskan..."},
        {"skor_5b", "5b", "Motorik Lengan",
            "0 = Tidak ada drift : lengan dapat diangkat 90 (45)\u00b0, selama minimal 10 detik penuh",
            "1 = Drift, lengan dapat diangkat 90 (45) namun turun sebelum 10 detik, tidak mengenai tempat tidur",
            "2 = Ada upaya melawan gravitasi : lengan tidak dapat diangkat atau dipertahankan dalam posisi 90 (45)\u00b0, jatuh mengenai tempat tidur, namun ada upaya melawan gravitasi",
            "3 = Tidak ada upaya melawan gravitasi, tidak mampu mengangkat, hanya bergeser",
            "4 = Tidak ada gerakan",
            "UN = Amputasi atau fusi sendi, jelaskan..."},
        {"skor_6a", "6a", "Motorik Tungkai",
            "0 = Tidak ada drift : tungkai dapat dipertahankan dalam posisi 30\u00b0 minimal 5 detik",
            "1 = Drift : tungkai jatuh persis 5 detik, namun tidak mengenai tempat tidur",
            "2 = Ada upaya melawan gravitasi : tungkai jatuh mengenai tempat tidur dalam 5 detik, namun ada upaya melawan gravitasi.",
            "3 = Tidak ada upaya melawan gravitasi",
            "4 = Tidak ada gerakan",
            "UN = amputasi atau fusi sendi, jelaskan..."},
        {"skor_6b", "6b", "Motorik Tungkai",
            "0 = Tidak ada drift : tungkai dapat dipertahankan dalam posisi 30\u00b0 minimal 5 detik",
            "1 = Drift : tungkai jatuh persis 5 detik, namun tidak mengenai tempat tidur",
            "2 = Ada upaya melawan gravitasi : tungkai jatuh mengenai tempat tidur dalam 5 detik, namun ada upaya melawan gravitasi.",
            "3 = Tidak ada upaya melawan gravitasi",
            "4 = Tidak ada gerakan",
            "UN = amputasi atau fusi sendi, jelaskan..."},
        {"skor_7", "7", "Ataksi anggota gerak",
            "0 = Tidak ada ataksia",
            "1 = Ataksia pada satu ekstremitas",
            "2 = Ataksia pada 2 atau lebih ekstremitas",
            "UN = Amputasi atau fusi sendi, jelaskan..."},
        {"skor_8", "8", "Sensorik",
            "0 = Normal : tidak ada gangguan sensorik",
            "1 = Gangguan sensorik ringan-sedang; sensasi disentuh atau nyeri berkurang namun masih terasa disentuh",
            "2 = Gangguan sensorik berat; tidak merasakan sentuhan di wajah, lengan, atau tungkai"},
        {"skor_9", "9", "Bahasa Terbalik",
            "0 = Normal; tidak ada afasia",
            "1 = Afasia ringan - sedang ; dapat berkomunikasi namun terbatas. Masih dapat mengenali benda namun kesulitan bicara percakapan dan mengerti percakapan",
            "2 = Afasia berat; seluruh komunikasi melalui ekspresi yang terfragmentasi, dikira-kira dan pemeriksa tidak dapat memahami respons pasien",
            "3 = Mutisme, afasia global; tidak ada kata-kata yang keluar maupun pengertian akan kata-kata"},
        {"skor_10", "10", "Disartria",
            "0 = Normal",
            "1 = Disartria ringan-sedang pasien pelo setidaknya pada beberapa kata namun meski berat dapat dimengerti",
            "2 = Disartria berat; bicara pasien sangat pelo namun tidak afasia",
            "UN = Intubasi atau hambatan fisik lain, jelaskan....."},
        {"skor_11", "11", "Pengabaian & Inatensi (Neglect)",
            "0 = Tidak ada neglect",
            "1 = Tidak ada atensi pada salah satu modalitas berikut ; visual, tactile, auditory, spatial, or personal inattention.",
            "2 = Tidak ada atensi pada lebih dari satu modalitas"}
    };

    /** {rentang NIHSS total, derajat beratnya stroke}. */
    private static final String[][] DERAJAT = {
        {"0", "Tidak ada gejala stroke"},
        {"1-4", "Stroke ringan"},
        {"5-15", "Stroke sedang"},
        {"16-20", "Stroke sedang-berat"},
        {"21-42", "Stroke berat"}
    };

    private static final String CSS =
            "@page { size: A4 portrait; margin: 1cm; }\n"
            + "body { font-family: Arial, Helvetica, sans-serif; font-size: 11px; color: #000; margin: 0; "
            + "-webkit-print-color-adjust: exact; print-color-adjust: exact; }\n"
            + "table { border-collapse: collapse; }\n"
            + "td, th { padding: 1px 3px; vertical-align: top; }\n"
            + ".kop { width: 100%; border-bottom: 2px solid #000; margin-bottom: 6px; }\n"
            + ".kop td { border: 0; padding: 0 2px 1px; vertical-align: top; }\n"
            + ".rs { font-size: 15px; font-weight: bold; }\n"
            + ".id { width: 100%; }\n"
            + ".id td { padding: 0 2px; }\n"
            + ".lbl { white-space: nowrap; }\n"
            + ".judul { text-align: center; font-size: 14px; font-weight: bold; margin: 8px 0 3px; }\n"
            + ".tbl { width: 100%; table-layout: fixed; }\n"
            + ".tbl td, .tbl th { border: 1px solid #000; padding: 2px 4px; font-size: 10px; }\n"
            + ".tbl th { font-weight: bold; text-align: center; }\n"
            + ".kiri { text-align: left; }\n"
            + ".ctr { text-align: center; }\n"
            + ".sec, .grup { font-weight: bold; }\n"
            + ".grup { padding-left: 14px; }\n"
            + ".centang { text-align: center; font-size: 13px; }\n"
            + ".skor { text-align: center; }\n"
            + ".lblskor { margin-right: 3px; }\n"
            + ".kecil, .tbl th .kecil { font-size: 9px; font-weight: normal; }\n"
            + ".kena { background: #d9d9d9; }\n"
            + ".note { margin-top: 6px; font-size: 10px; }\n"
            + ".kaki { margin-top: 6px; font-size: 10px; }\n"
            + ".kaki div { margin-top: 2px; }\n";

    /** Data URI logo RSUD (di-cache; null = belum dibaca). */
    private static String LOGO;

    private CetakSkriningStroke() {
    }

    /** Cetak Checklist Trombolisis (baris terakhir skrining_trombolisis) ke HTML A4. */
    public static void trombolisis(String noRawat) {
        String nr = noRawat == null ? "" : noRawat.trim();
        if (nr.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No. Rawat belum dipilih..!!");
            return;
        }
        String[] nilai = new String[TROMBOLISIS.length];
        String nip = "", tanggal = "", kesimpulan = "";
        boolean ada = false;
        try (PreparedStatement ps = koneksiDB.condb().prepareStatement(
                "select * from skrining_trombolisis where no_rawat=? order by tanggal desc limit 1")) {
            ps.setString(1, nr);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    ada = true;
                    for (int i = 0; i < TROMBOLISIS.length; i++) {
                        nilai[i] = rs.getString(TROMBOLISIS[i][0]);
                    }
                    nip = rs.getString("nip");
                    tanggal = tglID(rs.getString("tanggal"));
                    kesimpulan = rs.getString("kesimpulan");
                }
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : " + e);
            JOptionPane.showMessageDialog(null, "Gagal membaca data : " + e.getMessage());
            return;
        }
        if (!ada) {
            JOptionPane.showMessageDialog(null, "Data belum disimpan...");
            return;
        }

        StringBuilder h = new StringBuilder(8192);
        h.append(kop(KOP_TROMBOLISIS, pasien(nr)));
        h.append("<div class='judul'>CHECKLIST TROMBOLISIS</div>");
        h.append("<table class='tbl'>");
        h.append("<colgroup><col style='width:64.2%'><col style='width:8.6%'><col style='width:27.2%'></colgroup>");
        h.append("<tr><th class='kiri'>Checklist Trombolisis</th><th></th><th>Keterangan</th></tr>");
        String induk = "", sub = "";
        for (int i = 0; i < TROMBOLISIS.length; i++) {
            String[] g = TROMBOLISIS[i][1].split("\\|", -1);
            if (!g[0].equals(induk)) {
                induk = g[0];
                sub = "";
                h.append("<tr><td colspan='3' class='sec'>").append(esc(induk)).append("</td></tr>");
            }
            if (g.length > 1 && !g[1].equals(sub)) {
                sub = g[1];
                h.append("<tr><td colspan='3' class='grup'>").append(esc(sub)).append("</td></tr>");
            }
            String v = nilai[i] == null ? "" : nilai[i].trim();
            String tanda = "Ya".equalsIgnoreCase(v) ? "\u2713" : ("Tidak".equalsIgnoreCase(v) ? "\u2717" : "");
            h.append("<tr><td>").append(esc(TROMBOLISIS[i][2])).append("</td>")
                    .append("<td class='centang'>").append(tanda).append("</td>")
                    .append("<td></td></tr>");
        }
        h.append("</table>");
        h.append("<div class='note'>NOTE : Seluruh kriteria inklusi harus positif dan seluruh kriteria eksklusi harus negatif</div>");
        h.append(kaki(kesimpulan, tanggal, petugas(nip)));

        tulis("Checklist Trombolisis", h.toString(), "DataSkriningTrombolisis" + nr.replace("/", "") + ".html");
    }

    /** Cetak skrining NIHSS (baris terakhir skrining_nihss) ke HTML A4. */
    public static void nihss(String noRawat) {
        String nr = noRawat == null ? "" : noRawat.trim();
        if (nr.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No. Rawat belum dipilih..!!");
            return;
        }
        String[] nilai = new String[NIHSS.length];
        String nip = "", tanggal = "", total = "", kesimpulan = "";
        boolean ada = false;
        try (PreparedStatement ps = koneksiDB.condb().prepareStatement(
                "select * from skrining_nihss where no_rawat=? order by tanggal desc limit 1")) {
            ps.setString(1, nr);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    ada = true;
                    for (int i = 0; i < NIHSS.length; i++) {
                        nilai[i] = rs.getString(NIHSS[i][0]);
                    }
                    nip = rs.getString("nip");
                    tanggal = tglID(rs.getString("tanggal"));
                    total = rs.getString("total");
                    kesimpulan = rs.getString("kesimpulan");
                }
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : " + e);
            JOptionPane.showMessageDialog(null, "Gagal membaca data : " + e.getMessage());
            return;
        }
        if (!ada) {
            JOptionPane.showMessageDialog(null, "Data belum disimpan...");
            return;
        }
        String tglTeks = tanggal == null ? "" : tanggal.trim();
        String totalTeks = total == null ? "" : total.trim();

        StringBuilder h = new StringBuilder(16384);
        h.append(kop(KOP_NIHSS, pasien(nr)));
        h.append("<div class='judul'>NIHSS (STROKE)</div>");
        h.append("<table class='tbl'>");
        h.append("<colgroup><col style='width:4.8%'><col style='width:15.4%'>"
                + "<col style='width:42.8%'><col style='width:37.1%'></colgroup>");
        h.append("<tr><th rowspan='2'>No</th><th rowspan='2'>PARAMETER YANG DINILAI</th>"
                + "<th rowspan='2'>SKALA</th><th>TANGGAL PEMERIKSAAN</th></tr>");
        h.append("<tr><th>SKOR");
        if (!tglTeks.isEmpty()) {
            h.append("<div class='kecil'>").append(esc(tglTeks)).append("</div>");
        }
        h.append("</th></tr>");
        for (int i = 0; i < NIHSS.length; i++) {
            String dipilih = nilai[i] == null ? "" : nilai[i].trim();
            h.append("<tr><td class='ctr'>").append(esc(NIHSS[i][1])).append("</td>")
                    .append("<td>").append(esc(NIHSS[i][2])).append("</td>")
                    .append("<td>");
            for (int k = 3; k < NIHSS[i].length; k++) {
                if (k > 3) {
                    h.append("<br>");
                }
                if (!dipilih.isEmpty() && token(NIHSS[i][k]).equals(dipilih)) {
                    h.append("<b>").append(esc(NIHSS[i][k])).append(" \u2713</b>");
                } else {
                    h.append(esc(NIHSS[i][k]));
                }
            }
            h.append("</td><td class='skor'>");
            String label = labelSkor(NIHSS[i][1]);
            if (!label.isEmpty()) {
                h.append("<span class='lblskor'>").append(label).append("</span>");
            }
            h.append(dipilih.isEmpty() ? "" : "<b>" + esc(dipilih) + "</b>");
            h.append("</td></tr>");
        }
        h.append("<tr><td></td><td><b>TOTAL</b></td><td></td><td class='skor'><b>")
                .append(esc(totalTeks)).append("</b></td></tr>");
        h.append("</table>");

        h.append("<table class='tbl' style='width:60%;margin-top:10px'>");
        h.append("<colgroup><col style='width:30%'><col style='width:70%'></colgroup>");
        h.append("<tr><th>NIHSS Total</th><th>Derajat beratnya Stroke</th></tr>");
        for (String[] d : DERAJAT) {
            boolean kena = cocok(d, totalTeks, kesimpulan);
            h.append("<tr").append(kena ? " class='kena'" : "").append("><td class='ctr'>")
                    .append(kena ? "<b>" + esc(d[0]) + "</b>" : esc(d[0])).append("</td><td>")
                    .append(kena ? "<b>" + esc(d[1]) + "</b>" : esc(d[1])).append("</td></tr>");
        }
        h.append("</table>");
        h.append(kaki(kesimpulan, tglTeks, petugas(nip)));

        tulis("NIHSS (Stroke)", h.toString(), "DataSkriningNihss" + nr.replace("/", "") + ".html");
    }

    /** Label skor di dalam sel SKOR (baris 5 & 6 di PDF punya dua sisi: kanan/kiri). */
    private static String labelSkor(String no) {
        switch (no) {
            case "5a": return "KANAN:";
            case "5b": return "KIRI:";
            case "6a": return "Kanan:";
            case "6b": return "Kiri:";
            default: return "";
        }
    }

    /** Baris derajat yang cocok dengan total pasien (fallback: teks kesimpulan). */
    private static boolean cocok(String[] d, String total, String kesimpulan) {
        try {
            int n = Integer.parseInt(total.trim());
            String[] r = d[0].split("-");
            int a = Integer.parseInt(r[0]);
            int b = r.length > 1 ? Integer.parseInt(r[1]) : a;
            return n >= a && n <= b;
        } catch (Exception e) {
            return kesimpulan != null && d[1].equalsIgnoreCase(kesimpulan.trim());
        }
    }

    /** Kop surat: logo + nama/alamat RS (kiri) dan identitas pasien (kanan). */
    private static String kop(String[] teks, String[] p) {
        String logo = logo();
        StringBuilder h = new StringBuilder(512);
        h.append("<table class='kop' cellpadding='0' cellspacing='0'><tr>");
        if (!logo.isEmpty()) {
            h.append("<td width='58'><img src='").append(logo).append("' width='52' alt=''></td>");
        }
        h.append("<td>");
        h.append("<div class='rs'>").append(esc(teks[0])).append("</div>");
        for (int i = 1; i < teks.length; i++) {
            h.append("<div>").append(esc(teks[i])).append("</div>");
        }
        h.append("</td>");
        h.append("<td width='40%'><table class='id'>");
        for (int i = 0; i < ID_LABEL.length; i++) {
            h.append("<tr><td class='lbl'>").append(esc(ID_LABEL[i])).append("</td>")
                    .append("<td>").append(esc(p[i])).append("</td></tr>");
        }
        h.append("</table></td></tr></table>");
        return h.toString();
    }

    /** Blok kecil Kesimpulan / Tanggal / Petugas di bawah tabel. */
    private static String kaki(String kesimpulan, String tanggal, String petugas) {
        return "<div class='kaki'>"
                + "<div>Kesimpulan: " + esc(teks(kesimpulan)) + "</div>"
                + "<div>Tanggal: " + esc(tanggal) + "&nbsp;&nbsp; Petugas: " + esc(petugas) + "</div>"
                + "</div>";
    }

    /** Data URI logo RSUD (di-cache sekali baca). Kosong kalau resource tidak ada. */
    private static String logo() {
        if (LOGO == null) {
            LOGO = "";
            try (InputStream in = CetakSkriningStroke.class.getResourceAsStream("/picture/logo_rsud_hbk.png")) {
                if (in != null) {
                    LOGO = "data:image/png;base64," + Base64.getEncoder().encodeToString(in.readAllBytes());
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : " + e);
            }
        }
        return LOGO;
    }

    /** {no_rkm_medis, nm_pasien, tgl_lahir, no_ktp} untuk no_rawat. */
    private static String[] pasien(String noRawat) {
        String[] p = {"-", "-", "-", "-"};
        try (PreparedStatement ps = koneksiDB.condb().prepareStatement(
                "select reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.tgl_lahir,pasien.no_ktp "
                + "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                + "where reg_periksa.no_rawat=?")) {
            ps.setString(1, noRawat);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p[0] = teks(rs.getString("no_rkm_medis"));
                    p[1] = teks(rs.getString("nm_pasien"));
                    p[2] = teks(tglID(rs.getString("tgl_lahir")));
                    p[3] = teks(rs.getString("no_ktp"));
                }
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : " + e);
        }
        return p;
    }

    private static String petugas(String nip) {
        String kode = nip == null ? "" : nip.trim();
        if (kode.isEmpty()) {
            return "-";
        }
        try (PreparedStatement ps = koneksiDB.condb().prepareStatement("select nama from petugas where nip=?")) {
            ps.setString(1, kode);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return teks(rs.getString("nama"));
                }
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : " + e);
        }
        return kode;
    }

    /** Token skor di depan opsi: "2 = Tidak ..." -> "2", "UN = ..." -> "UN". */
    private static String token(String opsi) {
        int i = opsi.indexOf(" = ");
        return (i < 0 ? opsi : opsi.substring(0, i)).trim();
    }

    private static void tulis(String judul, String isi, String namaFile) {
        String html = "<!DOCTYPE html>\n<html>\n<head>\n<meta charset='utf-8'>\n<title>" + esc(judul)
                + "</title>\n<style>\n" + CSS + "</style>\n</head>\n<body>\n" + isi + "\n</body>\n</html>\n";
        try {
            File f = new File(namaFile);
            try (BufferedWriter w = new BufferedWriter(
                    new OutputStreamWriter(new FileOutputStream(f), StandardCharsets.UTF_8))) {
                w.write(html);
            }
            new validasi().panggilUrl2(f.toString());
        } catch (Exception e) {
            System.out.println("Notifikasi : " + e);
            JOptionPane.showMessageDialog(null, "Gagal mencetak : " + e.getMessage());
        }
    }

    /** Escape teks bebas supaya aman masuk HTML. */
    private static String esc(String s) {
        if (s == null) {
            return "";
        }
        StringBuilder b = new StringBuilder(s.length() + 16);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '&': b.append("&amp;"); break;
                case '<': b.append("&lt;"); break;
                case '>': b.append("&gt;"); break;
                case '"': b.append("&quot;"); break;
                case '\'': b.append("&#39;"); break;
                default: b.append(c);
            }
        }
        return b.toString();
    }

    /** Tanggal DB "yyyy-MM-dd ..." -> "dd-MM-yyyy"; format lain/kosong dikembalikan apa adanya. */
    private static String tglID(String s) {
        String t = s == null ? "" : s.trim();
        if (t.length() >= 10 && t.charAt(4) == '-' && t.charAt(7) == '-') {
            return t.substring(8, 10) + "-" + t.substring(5, 7) + "-" + t.substring(0, 4);
        }
        return t;
    }

    private static String teks(String s) {
        return s == null || s.trim().isEmpty() ? "-" : s;
    }
}
