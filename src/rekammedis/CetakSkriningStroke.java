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

    /** {kolom skrining_nihss (pisah '|' = dua sisi), no item, parameter, rubrik PDF verbatim
     *  ('\n' = baris persis PDF, awalan '\t' = baris lanjutan yang menjorok di PDF)}. */
    private static final String[][] NIHSS = {
        {"skor_1a", "1a", "Tingkat Kesadaran",
            "0 = Sadar Penuh\n1 = Tidak sadar penuh : dapat dibangunkan\n\tdengan stimulasi minor (suara)\n2 = Tidak sadar penuh : dapat berespon dengan\n\tstimulasi berulang atau stimulasi nyeri\n3 = Koma : tidak sadar dan tidak berespon dengan\n\tstimulasi apapun"},
        {"skor_1b", "1b", "Menjawab Pertanyaan",
            "0 = Benar Semua\n1 = 1 benar/ETT/disartria\n2 = Salah semua/a fasia/stupor/koma"},
        {"skor_1c", "1c", "Mengikuti Perintah",
            "0 = Mampu melakukan 2 perintah\n1 = Mampu melakukan 1 perintah\n2 = Tidak mampu melakukan perintah"},
        {"skor_2", "2", "Gaze : Gerakan mata konyugat horinzontal",
            "0 = Normal\n1 = Paresis gaze parsial pada 1 atau 2 mata,\n\tterdapat abnormal gaze namun forced\n\tdeviation atau paresis gaze total tidak ada\n2 = Forced deviation, atau paresis gaze total tidaj\n\tdapat diatasi dengan maneuver okulosefalik"},
        {"skor_3", "3", "Visual : Lapang pandangpada tes konfrontasi",
            "0 = Tidak ada gangguan\n1 = Paralisis minor (sulcus nasolabial rata, asimetri\n\tsaat tersenyum)\n2 = Paralisis parsial (paralisis total atau near total\n\tdari wajah bagian bawah)\n3 = Paralisis komplit dari satu atau kedua sisi\n\twajah (tidak ada gerakan pada sisi wajah atas\n\tmaupun bawah)."},
        {"skor_4", "4", "Paresis Wajah",
            "0 = Normal\n1 = Paralisis minor (sulcus nasolabial rata, asimetri\n\tsaat tersenyum)\n2 = Paralisis parsial (paralisis total atau near total\n\tdari wajah bagian bawah)\n3 = Paralisis komplit dari satu atau kedua sisi\n\twajah (tidak ada gerakan pada sisi wajah atas\n\tmaupun bawah)."},
        {"skor_5a|skor_5b", "5", "Motorik Lengan",
            "0 = Tidak ada drift : lengan dapat diangkat 90\n\t(45)˚, selama minimal 10 detik penuh\n1 = Drift, lengan dapat diangkat 90 (45) namun\n\tturun sebelum 10 detik, tidak mengenai\n\ttempat tidur\n2 = Ada upaya melawan gravitasi : lengan tidak\n\tdapat diangkat atau dipertahankan dalam\n\tposisi 90 (45)˚, jatuh mengenai tempat tidur,\n\tnamun ada upaya melawan gravitasi\n3 = Tidak ada upaya melawan gravitasi, tidak\n\tmampu mengangkat, hanya bergeser\n4 = Tidak ada gerakan\nUN = Amputasi atau fusi sendi, jelaskan..."},
        {"skor_6a|skor_6b", "6", "Motorik Tungkai",
            "0 = Tidak ada drift : tungkai dapat dipertahankan\ndalam posisi 30˚ minimal 5 detik\n1 = Drift : tungkai jatuh persis 5 detik, namun\ntidak mengenai tempat tidur\n2 = Ada upaya melawan gravitasi : tungkai jatuh\nmengenai tempat tidur dalam 5 detik, namun ada\nupaya melawan gravitasi.\n3 = Tidak ada upaya melawan gravitasi\n4 = Tidak ada gerakan\nUN = amputasi atau fusi sendi, jelaskan..."},
        {"skor_7", "7", "Ataksi anggota gerak",
            "0 = Tidak ada ataksia\n1 = Ataksia pada satu ekstremitas\n2 = Ataksia pada 2 atau lebih ekstremitas\nUN = Amputasi atau fusi sendi, jelaskan..."},
        {"skor_8", "8", "Sensorik",
            "0 = Normal : tidak ada gangguan sensorik\n1 = Gangguan sensorik ringan-sedang; sensasi\n\tdisentuh atau nyeri berkurang namun masih\n\tterasa disentuh\n2 = Gangguan sensorik berat; tidak merasakan\n\tsentuhan di wajah, lengan, atau tungkai"},
        {"skor_9", "9", "Bahasa Terbalik",
            "0 = Normal; tidak ada afasia\n1 = Afasia ringan – sedang ; dapat berkomunikasi\n\tnamun terbatas. Masih dapat mengenali\n\tbenda namun kesulitan bicara percakapan dan\n\tmengerti percakapan\n2 = Afasia berat; seluruh komunikasi melalui\n\tekspresi yang terfragmentasi, dikira-kira dan\n\tpemeriksa tidak dapat memahami respons\n\tpasien\n3 = Mutisme, afasia global; tidak ada kata-kata\n\tyang keluar maupun pengertian akan kata-\n\tkata"},
        {"skor_10", "10", "Disartria",
            "0 = Normal\n1 = Disartria ringan-sedang pasien pelo setidaknya\npada beberapa kata namun meski berat dapat\ndimengerti\n2 = Disartria berat; bicara pasien sangat pelo\nnamun tidak afasia\nUN = Intubasi atau hambatan fisik lain,\njelaskan....."},
        {"skor_11", "11", "Pengabaian & Inatensi (Neglect)",
            "0 = Tidak ada neglect\n1 = Tidak ada atensi pada salah satu modalitas\n\tberikut ; visual, tactile, auditory, spatial, or\n\tpersonal inattention.\n2 = Tidak ada atensi pada lebih dari satu\nmodalitas"},
    };

    /** Label identitas versi PDF NIHSS (tanpa titik dua, "Tgl Lahir" tanpa titik). */
    private static final String[] ID_NIHSS = {"No. RM", "Nama", "Tgl Lahir", "NIK"};

    /** Tinggi baris tabel NIHSS (pt, dari garis PDF): {baris atas, baris bawah (0 = tidak dipecah)}. */
    private static final double[][] TINGGI = {
        {94.5, 0}, {54.2, 0}, {54.2, 0}, {94.5, 0}, {121.4, 0}, {121.3, 0},
        {120.8, 96.7}, {67.5, 67.6}, {54.3, 0}, {81.0, 0}, {161.7, 0}, {107.9, 0}, {81.1, 0}
    };

    /** Tinggi baris tabel derajat (pt) per baris DERAJAT, hasil kalibrasi tinggi PDF. */
    private static final double[] DZ_TINGGI = {13.5, 14.3, 14.3, 13.5, 13.5};

    /** Grid kolom tabel NIHSS (pt): No | Parameter | Skala | 6 sub-kolom SKOR. */
    private static final String KOL_NIHSS =
            "<colgroup><col style='width:26.6pt'><col style='width:84.8pt'><col style='width:235.5pt'>"
            + "<col style='width:24.9pt'><col style='width:23.9pt'><col style='width:36.5pt'>"
            + "<col style='width:39.6pt'><col style='width:38.7pt'><col style='width:40.7pt'></colgroup>";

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

    /** CSS cetak NIHSS: halaman 612x1008pt (8,5x14 in) tanpa margin, posisi absolut persis PDF. */
    private static final String CSS_NIHSS =
            "@page { size: 612pt 1008pt; margin: 0; }\n"
            + "body { margin: 0; font-family: Calibri, 'Segoe UI', Arial, sans-serif; font-size: 11pt; "
            + "color: #000; -webkit-print-color-adjust: exact; print-color-adjust: exact; }\n"
            + ".hal { position: relative; width: 612pt; height: 1008pt; overflow: hidden; "
            + "page-break-after: always; }\n"
            + ".hal:last-child { page-break-after: auto; }\n"
            + ".a { position: absolute; white-space: nowrap; }\n"
            + ".tb { position: absolute; border-collapse: collapse; table-layout: fixed; width: 551.2pt; }\n"
            + ".tb td, .tb th { border: 0.5pt solid #000; padding: 0 5.4pt 0 4.65pt; vertical-align: top; "
            + "text-align: left; font-size: 11pt; line-height: 13.4pt; font-weight: normal; }\n"
            + ".tb th { font-weight: bold; }\n"
            + ".tb .c { text-align: center; }\n"
            + ".tb .vm { vertical-align: middle; }\n"
            + ".tb .r { white-space: nowrap; }\n"
            + ".tb .i { margin-left: 15.9pt; }\n"
            + ".tb .v { position: relative; padding: 0; }\n"
            + ".tb .lbl { position: absolute; left: 5.4pt; bottom: 5.7pt; white-space: nowrap; "
            + "writing-mode: vertical-rl; transform: rotate(180deg); }\n"
            + ".idb { position: absolute; border: 0.75pt solid #000; padding: 4pt 0 0 6.75pt; "
            + "box-sizing: border-box; }\n"
            + ".idr { line-height: 13.4pt; white-space: nowrap; }\n"
            + ".idl { display: inline-block; width: 49.7pt; }\n"
            + ".tb.dz td { line-height: 12.7pt; }\n"
            + ".kena { background: #d9d9d9; }\n";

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
    /** Cetak Skrining NIHSS (baris terakhir skrining_nihss) - layout 2 halaman persis PDF NIHSS. */
    public static void nihss(String noRawat) {
        String nr = noRawat == null ? "" : noRawat.trim();
        if (nr.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No. Rawat belum dipilih..!!");
            return;
        }
        String[] nilai = new String[NIHSS.length];
        String[] nilai2 = new String[NIHSS.length];
        String nip = "", tanggal = "", total = "", kesimpulan = "";
        boolean ada = false;
        try (PreparedStatement ps = koneksiDB.condb().prepareStatement(
                "select * from skrining_nihss where no_rawat=? order by tanggal desc limit 1")) {
            ps.setString(1, nr);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    ada = true;
                    for (int i = 0; i < NIHSS.length; i++) {
                        String[] kol = NIHSS[i][0].split("\\|");
                        nilai[i] = rs.getString(kol[0]);
                        if (kol.length > 1) {
                            nilai2[i] = rs.getString(kol[1]);
                        }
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

        StringBuilder h = new StringBuilder(32768);
        h.append("<div class='hal'>");
        h.append(kopNihss(pasien(nr), tglTeks));
        h.append("<table class='tb' style='left:35.7pt;top:119.5pt'>").append(KOL_NIHSS);
        h.append("<tr style='height:14pt'><th rowspan='3'>No</th>"
                + "<th rowspan='3' class='c'>PARAMETER<br>YANG DINILAI</th>"
                + "<th rowspan='3' class='c vm'>SKALA</th>"
                + "<td colspan='6' class='c'><b>TANGGAL PEMERIKSAAN</b>");
        if (!tglTeks.isEmpty()) {
            h.append(" : ").append(esc(tglTeks));
        }
        h.append("</td></tr>");
        h.append("<tr style='height:13.5pt'><td></td><td></td><td></td><td></td><td></td><td></td></tr>");
        h.append("<tr style='height:13.9pt'><td colspan='6' class='c'><b>SKOR</b></td></tr>");
        for (int i = 0; i < NIHSS.length; i++) {
            if (i == 7) {
                h.append("</table></div><div class='hal'>");
                h.append("<table class='tb' style='left:35.7pt;top:64.1pt'>").append(KOL_NIHSS);
            }
            h.append(barisNihss(i, nilai[i], nilai2[i]));
        }
        h.append("<tr style='height:13.9pt'><td></td><td colspan='2' class='c'><b>TOTAL</b></td>"
                + "<td colspan='6' class='c'><b>").append(esc(totalTeks)).append("</b></td></tr>");
        h.append("</table>");
        h.append("<div class='a' style='left:35.5pt;top:725pt;font-weight:bold'>NIHSS</div>");
        h.append("<table class='tb dz' style='left:35.7pt;top:738.7pt;width:182.6pt'>"
                + "<colgroup><col style='width:55.1pt'><col style='width:127.5pt'></colgroup>");
        h.append("<tr style='height:27.3pt'><td>Total<br>NIHSS</td><td>Derajat beratnya<br>Stroke</td></tr>");
        for (int i = 0; i < DERAJAT.length; i++) {
            String[] d = DERAJAT[i];
            boolean kena = cocok(d, totalTeks, kesimpulan);
            h.append("<tr style='height:").append(DZ_TINGGI[i]).append("pt'><td>")
                    .append(kena ? "<b>" + esc(d[0]) + "</b>" : esc(d[0])).append("</td><td>")
                    .append(kena ? "<b>" + esc(d[1]) + "</b>" : esc(d[1])).append("</td></tr>");
        }
        h.append("</table>");
        h.append(kakiNihss(kesimpulan, tglTeks, petugas(nip)));
        h.append("</div>");

        tulis("NIHSS (Stroke)", h.toString(), "DataSkriningNihss" + nr.replace("/", "") + ".html", CSS_NIHSS);
    }

    /** Satu baris item NIHSS (baris 5 & 6 dipecah dua sisi: kanan/kiri, kolom lainnya rowspan). */
    private static String barisNihss(int i, String kiri, String kanan) {
        String no = NIHSS[i][1];
        boolean dua = NIHSS[i][0].indexOf('|') >= 0;
        String a = kiri == null ? "" : kiri.trim();
        String b = kanan == null ? "" : kanan.trim();
        String rs = dua ? " rowspan='2'" : "";
        StringBuilder h = new StringBuilder(4096);
        h.append("<tr style='height:").append(TINGGI[i][0]).append("pt'>")
                .append("<td").append(rs).append(">").append(esc(no)).append("</td>")
                .append("<td").append(rs).append(">").append(esc(NIHSS[i][2])).append("</td>")
                .append("<td").append(rs).append(">")
                .append(rubrikNihss(NIHSS[i][3], dua ? pilihGabung(a, b) : a)).append("</td>");
        if (dua) {
            h.append("<td class='v kena'><div class='lbl'>").append(labelSkor(no + "a")).append("</div></td>")
                    .append("<td class='c'>").append(a.isEmpty() ? "" : "<b>" + esc(a) + "</b>").append("</td>");
        } else {
            h.append("<td class='c' colspan='2'>")
                    .append(a.isEmpty() ? "" : "<b>" + esc(a) + "</b>").append("</td>");
        }
        for (int k = 0; k < 4; k++) {
            h.append("<td").append(rs).append("></td>");
        }
        h.append("</tr>");
        if (dua) {
            h.append("<tr style='height:").append(TINGGI[i][1]).append("pt'>")
                    .append("<td class='v kena'><div class='lbl'>").append(labelSkor(no + "b")).append("</div></td>")
                    .append("<td class='c'>").append(b.isEmpty() ? "" : "<b>" + esc(b) + "</b>").append("</td></tr>");
        }
        return h.toString();
    }

    /** Skor yang ditandai tebal di skala: hanya kalau kanan & kiri sama (kalau beda, tidak ditandai). */
    private static String pilihGabung(String a, String b) {
        return a.equals(b) ? a : "";
    }

    /** Rubrik verbatim PDF: satu baris = satu div; baris lanjutan yang menjorok = class 'i'. */
    private static String rubrikNihss(String rubrik, String pilih) {
        String[] ln = rubrik.split("\n", -1);
        StringBuilder h = new StringBuilder(2048);
        boolean ini = false;
        for (String baris : ln) {
            boolean jorok = baris.startsWith("\t");
            String t = jorok ? baris.substring(1) : baris;
            String tok = token(t);
            if (tok != null) {
                ini = !pilih.isEmpty() && tok.equals(pilih);
            }
            h.append("<div class='r").append(jorok ? " i" : "").append("'>");
            h.append(ini ? "<b>" + esc(t) + "</b>" : esc(t));
            h.append("</div>");
        }
        return h.toString();
    }

    /** Kop persis PDF NIHSS: logo + nama RS + alamat (kiri), kotak identitas (kanan), judul. */
    private static String kopNihss(String[] p, String tgl) {
        String logo = logo();
        StringBuilder h = new StringBuilder(1024);
        if (!logo.isEmpty()) {
            h.append("<div class='a' style='left:26.8pt;top:30pt'><img src='").append(logo)
                    .append("' style='width:53.6pt;height:55.2pt' alt=''></div>");
        }
        h.append("<div class='a' style='left:93.1pt;top:30pt;font-family:\"Arial Black\",Arial,sans-serif;"
                + "font-size:14pt;line-height:19.7pt'>").append(esc(KOP_NIHSS[0])).append("</div>");
        h.append("<div class='a' style='left:93.1pt;top:50pt;font-family:Arial,sans-serif;font-weight:bold;"
                + "font-size:8pt;line-height:9.2pt'>");
        for (int i = 1; i < KOP_NIHSS.length; i++) {
            if (i > 1) {
                h.append("<br>");
            }
            h.append(esc(KOP_NIHSS[i]));
        }
        h.append("</div>");
        h.append("<div class='idb' style='left:419.4pt;top:33.6pt;width:169.2pt;height:58.2pt'>");
        for (int i = 0; i < ID_NIHSS.length; i++) {
            h.append("<div class='idr'><span class='idl'>").append(esc(ID_NIHSS[i])).append("</span>:")
                    .append(esc(p[i])).append("</div>");
        }
        h.append("</div>");
        h.append("<div class='a' style='left:251.4pt;top:93.9pt;font-weight:bold'>NIHSS (STROKE)</div>");
        return h.toString();
    }

    /** Kesimpulan / Tanggal / Petugas di bawah tabel derajat (area PDF masih kosong). */
    private static String kakiNihss(String kesimpulan, String tanggal, String petugas) {
        return "<div class='a' style='left:35.7pt;top:851pt'>Kesimpulan : " + esc(teks(kesimpulan))
                + "<br>Tanggal : " + esc(tanggal) + "&nbsp;&nbsp;&nbsp;Petugas : " + esc(petugas) + "</div>";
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

    /** Token opsi di awal baris rubrik ("2 = ..." -> "2", "UN = ..." -> "UN"); null = baris lanjutan. */
    private static String token(String baris) {
        int i = baris.indexOf(" = ");
        if (i < 0) {
            return null;
        }
        String t = baris.substring(0, i).trim();
        return t.equals("UN") || t.matches("\\d{1,2}") ? t : null;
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

    /** Versi tulis dengan CSS pilihan (NIHSS: halaman 8,5x14 in tanpa margin). */
    private static void tulis(String judul, String isi, String namaFile, String css) {
        String html = "<!DOCTYPE html>\n<html>\n<head>\n<meta charset='utf-8'>\n<title>" + esc(judul)
                + "</title>\n<style>\n" + css + "</style>\n</head>\n<body>\n" + isi + "\n</body>\n</html>\n";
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
