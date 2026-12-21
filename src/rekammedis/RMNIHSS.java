/*
 * Form Penilaian NIHSS (STROKE)
 */
package rekammedis;

import fungsi.WarnaTable;
import fungsi.akses;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import kepegawaian.DlgCariPetugas;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.Desktop;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.WindowConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;


/**
 *
 * @author khanza
 */
public final class RMNIHSS extends javax.swing.JDialog {
    private Timer timerJam;
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private int i=0;
    private DlgCariPetugas petugas;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private String TANGGALMUNDUR="yes";
    private boolean siap=false;
    private final List<widget.ComboBox> cbNilai = new ArrayList<>();

    /** Creates new form RMNIHSS
     * @param parent
     * @param modal */
    public RMNIHSS(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(628,674);

        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.RM","Nama Pasien","Tgl.Lahir","J.K.","Kode Petugas","Nama Petugas","Tanggal",
            "Kesadaran","Menjawab","Perintah","Gaze","Visual","Paresis Wajah","Motorik Lengan Kanan","Motorik Lengan Kiri",
            "Motorik Tungkai Kanan","Motorik Tungkai Kiri","Ataksia","Sensorik","Bahasa","Disartria","Neglect","Total Skor"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 24; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(70);
            }else if(i==2){
                column.setPreferredWidth(150);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(35);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(150);
            }else if(i==7){
                column.setPreferredWidth(115);
            }else if(i==23){
                column.setPreferredWidth(80);
            }else{
                column.setPreferredWidth(95);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));
        KdPetugas.setDocument(new batasInput((byte)20).getKata(KdPetugas));
        TCari.setDocument(new batasInput((int)100).getKata(TCari));

        ChkInput.setSelected(false);
        isForm();

        try {
            TANGGALMUNDUR=koneksiDB.TANGGALMUNDUR();
        } catch (Exception e) {
            TANGGALMUNDUR="yes";
        }

        Tanggal.setDate(new Date());
        DTPCari1.setDate(new Date());
        DTPCari2.setDate(new Date());
        jam();
        siap=true;
        HasilSkor();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jPopupMenu1 = new widget.PopupMenu();
        MnNIHSS = new widget.MenuItem();
        Jk = new widget.TextBox();
        TanggalRegistrasi = new widget.TextBox();
        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        jPanel3 = new javax.swing.JPanel();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnPrint = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        BtnKeluar = new widget.Button();
        panelGlass9 = new widget.panelisi();
        jLabel19 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        PanelInput = new javax.swing.JPanel();
        ChkInput = new widget.CekBox();
        scrollInput = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        jLabel4 = new widget.Label();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        Tanggal = new widget.Tanggal();
        TNoRM = new widget.TextBox();
        jLabel16 = new widget.Label();
        Jam = new widget.ComboBox();
        Menit = new widget.ComboBox();
        Detik = new widget.ComboBox();
        ChkKejadian = new widget.CekBox();
        jLabel18 = new widget.Label();
        KdPetugas = new widget.TextBox();
        NmPetugas = new widget.TextBox();
        btnPetugas = new widget.Button();
        jLabel8 = new widget.Label();
        TglLahir = new widget.TextBox();
        NIK = new widget.TextBox();
        jLabel9 = new widget.Label();
        jLabel5 = new widget.Label();
        TotalSkor = new widget.TextBox();

        jPopupMenu1.setName("jPopupMenu1");

        MnNIHSS.setBackground(new java.awt.Color(255, 255, 254));
        MnNIHSS.setFont(new java.awt.Font("Tahoma", 0, 11));
        MnNIHSS.setForeground(new java.awt.Color(50, 50, 50));
        MnNIHSS.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png")));
        MnNIHSS.setText("NIHSS (STROKE)");
        MnNIHSS.setName("MnNIHSS");
        MnNIHSS.setPreferredSize(new java.awt.Dimension(250, 26));
        MnNIHSS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnNIHSSActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnNIHSS);

        Jk.setEditable(false);
        Jk.setFocusTraversalPolicyProvider(true);
        Jk.setName("Jk");

        TanggalRegistrasi.setHighlighter(null);
        TanggalRegistrasi.setName("TanggalRegistrasi");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Penilaian NIHSS ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50)));
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12));
        internalFrame1.setName("internalFrame1");
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll");
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat.setComponentPopupMenu(jPopupMenu1);
        tbObat.setName("tbObat");
        tbObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObatMouseClicked(evt);
            }
        });
        tbObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbObatKeyPressed(evt);
            }
        });
        Scroll.setViewportView(tbObat);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        jPanel3.setName("jPanel3");
        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(44, 100));
        jPanel3.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8");
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png")));
        BtnSimpan.setMnemonic('S');
        BtnSimpan.setText("Simpan");
        BtnSimpan.setToolTipText("Alt+S");
        BtnSimpan.setName("BtnSimpan");
        BtnSimpan.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanActionPerformed(evt);
            }
        });
        BtnSimpan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSimpanKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnSimpan);

        BtnBatal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Cancel-2-16x16.png")));
        BtnBatal.setMnemonic('B');
        BtnBatal.setText("Baru");
        BtnBatal.setToolTipText("Alt+B");
        BtnBatal.setName("BtnBatal");
        BtnBatal.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBatalActionPerformed(evt);
            }
        });
        BtnBatal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnBatalKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnBatal);

        BtnHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/stop_f2.png")));
        BtnHapus.setMnemonic('H');
        BtnHapus.setText("Hapus");
        BtnHapus.setToolTipText("Alt+H");
        BtnHapus.setName("BtnHapus");
        BtnHapus.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHapusActionPerformed(evt);
            }
        });
        BtnHapus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnHapusKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnHapus);

        BtnEdit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/inventaris.png")));
        BtnEdit.setMnemonic('G');
        BtnEdit.setText("Ganti");
        BtnEdit.setToolTipText("Alt+G");
        BtnEdit.setName("BtnEdit");
        BtnEdit.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEditActionPerformed(evt);
            }
        });
        BtnEdit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnEditKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnEdit);

        BtnPrint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png")));
        BtnPrint.setMnemonic('T');
        BtnPrint.setText("Cetak");
        BtnPrint.setToolTipText("Alt+T");
        BtnPrint.setName("BtnPrint");
        BtnPrint.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPrintActionPerformed(evt);
            }
        });
        BtnPrint.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPrintKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnPrint);

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7");
        jLabel7.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass8.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount");
        LCount.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass8.add(LCount);

        BtnKeluar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png")));
        BtnKeluar.setMnemonic('K');
        BtnKeluar.setText("Keluar");
        BtnKeluar.setToolTipText("Alt+K");
        BtnKeluar.setName("BtnKeluar");
        BtnKeluar.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKeluarActionPerformed(evt);
            }
        });
        BtnKeluar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnKeluarKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnKeluar);

        jPanel3.add(panelGlass8, java.awt.BorderLayout.CENTER);

        panelGlass9.setName("panelGlass9");
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel19.setText("Tanggal :");
        jLabel19.setName("jLabel19");
        jLabel19.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "06-02-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1");
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(DTPCari1);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21");
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel21);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "06-02-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2");
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(DTPCari2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6");
        jLabel6.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari");
        TCari.setPreferredSize(new java.awt.Dimension(310, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass9.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png")));
        BtnCari.setMnemonic('3');
        BtnCari.setToolTipText("Alt+3");
        BtnCari.setName("BtnCari");
        BtnCari.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariActionPerformed(evt);
            }
        });
        BtnCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCariKeyPressed(evt);
            }
        });
        panelGlass9.add(BtnCari);

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png")));
        BtnAll.setMnemonic('M');
        BtnAll.setToolTipText("Alt+M");
        BtnAll.setName("BtnAll");
        BtnAll.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnAll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAllActionPerformed(evt);
            }
        });
        BtnAll.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAllKeyPressed(evt);
            }
        });
        panelGlass9.add(BtnAll);

        jPanel3.add(panelGlass9, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        PanelInput.setName("PanelInput");
        PanelInput.setOpaque(false);
        PanelInput.setPreferredSize(new java.awt.Dimension(192, 355));
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

        ChkInput.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png")));
        ChkInput.setMnemonic('I');
        ChkInput.setText(".: Input Data");
        ChkInput.setToolTipText("Alt+I");
        ChkInput.setBorderPainted(true);
        ChkInput.setBorderPaintedFlat(true);
        ChkInput.setFocusable(false);
        ChkInput.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ChkInput.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ChkInput.setName("ChkInput");
        ChkInput.setPreferredSize(new java.awt.Dimension(192, 20));
        ChkInput.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png")));
        ChkInput.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png")));
        ChkInput.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png")));
        ChkInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkInputActionPerformed(evt);
            }
        });
        PanelInput.add(ChkInput, java.awt.BorderLayout.PAGE_END);

        scrollInput.setName("scrollInput");
        scrollInput.setPreferredSize(new java.awt.Dimension(102, 506));

        FormInput.setBackground(new java.awt.Color(250, 255, 245));
        FormInput.setBorder(null);
        FormInput.setName("FormInput");
        FormInput.setPreferredSize(new java.awt.Dimension(810, 730));
        FormInput.setLayout(null);

        jLabel4.setText("No.Rawat :");
        jLabel4.setName("jLabel4");
        FormInput.add(jLabel4);
        jLabel4.setBounds(0, 10, 75, 23);

        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw");
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(79, 10, 141, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien");
        TPasien.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TPasienKeyPressed(evt);
            }
        });
        FormInput.add(TPasien);
        TPasien.setBounds(336, 10, 285, 23);

        Tanggal.setForeground(new java.awt.Color(50, 70, 50));
        Tanggal.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "06-02-2026" }));
        Tanggal.setDisplayFormat("dd-MM-yyyy");
        Tanggal.setName("Tanggal");
        Tanggal.setOpaque(false);
        Tanggal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalKeyPressed(evt);
            }
        });
        FormInput.add(Tanggal);
        Tanggal.setBounds(79, 40, 90, 23);

        TNoRM.setEditable(false);
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM");
        TNoRM.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRMKeyPressed(evt);
            }
        });
        FormInput.add(TNoRM);
        TNoRM.setBounds(222, 10, 112, 23);

        jLabel16.setText("Tanggal :");
        jLabel16.setName("jLabel16");
        jLabel16.setVerifyInputWhenFocusTarget(false);
        FormInput.add(jLabel16);
        jLabel16.setBounds(0, 40, 75, 23);

        Jam.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        Jam.setName("Jam");
        Jam.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamKeyPressed(evt);
            }
        });
        FormInput.add(Jam);
        Jam.setBounds(173, 40, 62, 23);

        Menit.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Menit.setName("Menit");
        Menit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MenitKeyPressed(evt);
            }
        });
        FormInput.add(Menit);
        Menit.setBounds(238, 40, 62, 23);

        Detik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Detik.setName("Detik");
        Detik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DetikKeyPressed(evt);
            }
        });
        FormInput.add(Detik);
        Detik.setBounds(303, 40, 62, 23);

        ChkKejadian.setBorder(null);
        ChkKejadian.setSelected(true);
        ChkKejadian.setFont(new java.awt.Font("Tahoma", 1, 11));
        ChkKejadian.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkKejadian.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkKejadian.setName("ChkKejadian");
        FormInput.add(ChkKejadian);
        ChkKejadian.setBounds(368, 40, 23, 23);

        jLabel18.setText("Petugas :");
        jLabel18.setName("jLabel18");
        FormInput.add(jLabel18);
        jLabel18.setBounds(400, 40, 70, 23);

        KdPetugas.setEditable(false);
        KdPetugas.setHighlighter(null);
        KdPetugas.setName("KdPetugas");
        FormInput.add(KdPetugas);
        KdPetugas.setBounds(474, 40, 94, 23);

        NmPetugas.setEditable(false);
        NmPetugas.setName("NmPetugas");
        FormInput.add(NmPetugas);
        NmPetugas.setBounds(570, 40, 187, 23);

        btnPetugas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png")));
        btnPetugas.setMnemonic('2');
        btnPetugas.setToolTipText("ALt+2");
        btnPetugas.setName("btnPetugas");
        btnPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPetugasActionPerformed(evt);
            }
        });
        btnPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnPetugasKeyPressed(evt);
            }
        });
        FormInput.add(btnPetugas);
        btnPetugas.setBounds(761, 40, 28, 23);

        jLabel8.setText("Tgl.Lahir :");
        jLabel8.setName("jLabel8");
        FormInput.add(jLabel8);
        jLabel8.setBounds(625, 10, 60, 23);

        TglLahir.setEditable(false);
        TglLahir.setHighlighter(null);
        TglLahir.setName("TglLahir");
        FormInput.add(TglLahir);
        TglLahir.setBounds(689, 10, 100, 23);

        jLabel9.setText("NIK :");
        jLabel9.setName("jLabel9");
        FormInput.add(jLabel9);
        jLabel9.setBounds(0, 70, 75, 23);

        NIK.setEditable(false);
        NIK.setHighlighter(null);
        NIK.setName("NIK");
        FormInput.add(NIK);
        NIK.setBounds(79, 70, 300, 23);

        jLabel5.setText("Total Skor :");
        jLabel5.setName("jLabel5");
        FormInput.add(jLabel5);
        jLabel5.setBounds(0, 648, 75, 23);

        TotalSkor.setEditable(false);
        TotalSkor.setHighlighter(null);
        TotalSkor.setName("TotalSkor");
        FormInput.add(TotalSkor);
        TotalSkor.setBounds(79, 648, 80, 23);


        NilaiKesadaran = comboSkala(cbNilai, new String[]{
            "0 = Sadar Penuh",
            "1 = Tidak sadar penuh : dapat     dibangunkan dengan stimulasi minor (suara)",
            "2 = Tidak sadar penuh : dapat berespon   dengan stimulasi berulang atau stimulasi nyeri",
            " 3 = Koma : tidak sadar dan tidak berespon dengan stimulasi apapun"
        });
        barisSkala(100, "1a. Tingkat Kesadaran", NilaiKesadaran);

        NilaiMenjawab = comboSkala(cbNilai, new String[]{
            "0 = Benar Semua",
            "1 = 1 benar/ETT/disartria",
            "2 = Salah semua/a fasia/stupor/koma"
        });
        barisSkala(138, "1b. Menjawab Pertanyaan", NilaiMenjawab);

        NilaiPerintah = comboSkala(cbNilai, new String[]{
            "0 = Mampu melakukan 2 perintah",
            "1 = Mampu melakukan 1 perintah",
            "2 = Tidak mampu melakukan perintah"
        });
        barisSkala(176, "1c. Mengikuti Perintah", NilaiPerintah);

        NilaiGaze = comboSkala(cbNilai, new String[]{
            "0 = Normal",
            "1 = Paresis gaze parsial pada 1 atau 2 mata, terdapat abnormal gaze namun forced deviation atau paresis gaze total tidak ada",
            "2 = Forced deviation, atau paresis gaze total tidaj dapat diatasi dengan maneuver okulosefalik"
        });
        barisSkala(214, "2. Gaze : Gerakan mata konyugat horinzontal", NilaiGaze);

        NilaiVisual = comboSkala(cbNilai, new String[]{
            "0 = Tidak ada gangguan",
            "1 = Paralisis minor (sulcus nasolabial rata, asimetri saat tersenyum)",
            "2 = Paralisis parsial (paralisis total atau near  total dari wajah bagian bawah)",
            "3 = Paralisis komplit dari satu atau kedua sisi wajah (tidak ada gerakan pada sisi wajah atas maupun bawah)."
        });
        barisSkala(252, "3. Visual : Lapang pandangpada tes konfrontasi", NilaiVisual);

        NilaiParesisWajah = comboSkala(cbNilai, new String[]{
            "0 = Normal",
            "1 = Paralisis minor (sulcus nasolabial rata, asimetri saat tersenyum)",
            "2 = Paralisis parsial (paralisis total atau near  total dari wajah bagian bawah)",
            "3 = Paralisis komplit dari satu atau kedua sisi wajah (tidak ada gerakan pada sisi wajah atas maupun bawah)."
        });
        barisSkala(290, "4. Paresis Wajah", NilaiParesisWajah);

        NilaiMotorikLenganKanan = comboSkala(cbNilai, new String[]{
            "0 = Tidak ada drift : lengan dapat diangkat 90 (45)\u02da, selama minimal 10 detik penuh",
            "1 = Drift, lengan dapat diangkat 90 (45) namun turun sebelum 10 detik, tidak mengenai tempat tidur",
            "2 = Ada upaya melawan gravitasi : lengan tidak dapat diangkat atau dipertahankan dalam posisi 90 (45)\u02da, jatuh mengenai tempat tidur, namun ada upaya melawan gravitasi",
            "3 = Tidak ada upaya melawan gravitasi, tidak mampu mengangkat, hanya bergeser",
            "4 = Tidak ada gerakan",
            "UN = Amputasi atau fusi sendi, jelaskan..."
        });
        barisSkala(328, "5. Motorik Lengan Kanan", NilaiMotorikLenganKanan);

        NilaiMotorikLenganKiri = comboSkala(cbNilai, new String[]{
            "0 = Tidak ada drift : lengan dapat diangkat 90 (45)\u02da, selama minimal 10 detik penuh",
            "1 = Drift, lengan dapat diangkat 90 (45) namun turun sebelum 10 detik, tidak mengenai tempat tidur",
            "2 = Ada upaya melawan gravitasi : lengan tidak dapat diangkat atau dipertahankan dalam posisi 90 (45)\u02da, jatuh mengenai tempat tidur, namun ada upaya melawan gravitasi",
            "3 = Tidak ada upaya melawan gravitasi, tidak mampu mengangkat, hanya bergeser",
            "4 = Tidak ada gerakan",
            "UN = Amputasi atau fusi sendi, jelaskan..."
        });
        barisSkala(366, "5. Motorik Lengan Kiri", NilaiMotorikLenganKiri);

        NilaiMotorikTungkaiKanan = comboSkala(cbNilai, new String[]{
            "0 = Tidak ada drift : tungkai dapat dipertahankan dalam posisi 30\u02da minimal 5 detik",
            "1 = Drift : tungkai jatuh persis 5 detik, namun tidak mengenai tempat tidur",
            "2 = Ada upaya melawan gravitasi : tungkai jatuh mengenai tempat tidur dalam 5 detik, namun ada upaya melawan gravitasi.",
            "3 = Tidak ada upaya melawan gravitasi",
            "4 = Tidak ada gerakan",
            "UN = amputasi atau fusi sendi, jelaskan..."
        });
        barisSkala(404, "6. Motorik Tungkai Kanan", NilaiMotorikTungkaiKanan);

        NilaiMotorikTungkaiKiri = comboSkala(cbNilai, new String[]{
            "0 = Tidak ada drift : tungkai dapat dipertahankan dalam posisi 30\u02da minimal 5 detik",
            "1 = Drift : tungkai jatuh persis 5 detik, namun tidak mengenai tempat tidur",
            "2 = Ada upaya melawan gravitasi : tungkai jatuh mengenai tempat tidur dalam 5 detik, namun ada upaya melawan gravitasi.",
            "3 = Tidak ada upaya melawan gravitasi",
            "4 = Tidak ada gerakan",
            "UN = amputasi atau fusi sendi, jelaskan..."
        });
        barisSkala(442, "6. Motorik Tungkai Kiri", NilaiMotorikTungkaiKiri);

        NilaiAtaksia = comboSkala(cbNilai, new String[]{
            "0 = Tidak ada ataksia",
            "1 = Ataksia pada satu ekstremitas",
            "2 = Ataksia pada 2 atau lebih ekstremitas",
            "UN = Amputasi atau fusi sendi, jelaskan..."
        });
        barisSkala(480, "7. Ataksi anggota gerak", NilaiAtaksia);

        NilaiSensorik = comboSkala(cbNilai, new String[]{
            "0 = Normal : tidak ada gangguan sensorik",
            "1 = Gangguan sensorik ringan-sedang; sensasi disentuh atau nyeri berkurang namun masih terasa disentuh",
            "2 = Gangguan sensorik berat; tidak merasakan sentuhan di wajah, lengan, atau tungkai"
        });
        barisSkala(518, "8. Sensorik", NilaiSensorik);

        NilaiBahasa = comboSkala(cbNilai, new String[]{
            "0 = Normal; tidak ada afasia",
            "1 = Afasia ringan \u2013 sedang ; dapat berkomunikasi namun terbatas. Masih dapat mengenali benda namun kesulitan bicara percakapan dan mengerti percakapan",
            "2 = Afasia berat; seluruh komunikasi melalui ekspresi yang terfragmentasi, dikira-kira dan pemeriksa tidak dapat memahami respons pasien",
            "3 = Mutisme, afasia global; tidak ada kata-kata yang keluar maupun pengertian akan kata-kata"
        });
        barisSkala(556, "9. Bahasa Terbalik", NilaiBahasa);

        NilaiDisartria = comboSkala(cbNilai, new String[]{
            "0 = Normal",
            "1 = Disartria ringan-sedang pasien pelo setidaknya pada beberapa kata namun meski berat dapat dimengerti",
            "2 = Disartria berat; bicara pasien sangat pelo namun tidak afasia",
            "UN = Intubasi atau hambatan fisik lain, jelaskan....."
        });
        barisSkala(594, "10. Disartria", NilaiDisartria);

        NilaiNeglect = comboSkala(cbNilai, new String[]{
            "0 = Tidak ada neglect",
            "1 = Tidak ada atensi pada salah satu modalitas berikut ; visual, tactile, auditory, spatial, or personal inattention.",
            "2 = Tidak ada atensi pada lebih dari satu modalitas"
        });
        barisSkala(632, "11. Pengabaian & Inatensi (Neglect)", NilaiNeglect);

        scrollInput.setViewportView(FormInput);

        PanelInput.add(scrollInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);
    }

    private void barisSkala(int y, String label, widget.ComboBox komponen) {
        widget.Label jl = new widget.Label();
        jl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jl.setText(label);
        FormInput.add(jl);
        jl.setBounds(10, y, 360, 23);
        FormInput.add(komponen);
        komponen.setBounds(375, y, 425, 23);
    }

    private widget.ComboBox comboSkala(List<widget.ComboBox> daftar, String[] pilihan) {
        widget.ComboBox cb = new widget.ComboBox();
        cb.setModel(new javax.swing.DefaultComboBoxModel(pilihan));
        cb.addItemListener(new java.awt.event.ItemListener() {
            @Override
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                HasilSkor();
            }
        });
        daftar.add(cb);
        return cb;
    }

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            isRawat();
        }else{
            Valid.pindah(evt,TCari,Tanggal);
        }
    }

    private void TPasienKeyPressed(java.awt.event.KeyEvent evt) {
        Valid.pindah(evt,TCari,BtnSimpan);
    }

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {
        if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"pasien");
        }else if(KdPetugas.getText().trim().equals("")||NmPetugas.getText().trim().equals("")){
            Valid.textKosong(KdPetugas,"Petugas");
        }else{
            if(akses.getkode().equals("Admin Utama")){
                simpan();
            }else{
                if(TanggalRegistrasi.getText().equals("")){
                    TanggalRegistrasi.setText(Sequel.cariIsi("select concat(reg_periksa.tgl_registrasi,' ',reg_periksa.jam_reg) from reg_periksa where reg_periksa.no_rawat=?",TNoRw.getText()));
                }
                if(Sequel.cekTanggalRegistrasi(TanggalRegistrasi.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem())==true){
                    simpan();
                }
            }
        }
    }

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt, NilaiNeglect, BtnBatal);
        }
    }

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {
        emptTeks();
        ChkInput.setSelected(true);
        isForm();
    }

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            emptTeks();
        }else{Valid.pindah(evt, BtnSimpan, BtnHapus);}
    }

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals("Admin Utama")){
                hapus();
            }else{
                if(KdPetugas.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString())){
                    if(Sequel.cekTanggal48jam(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString(),Sequel.ambiltanggalsekarang())==true){
                        hapus();
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh petugas yang bersangkutan..!!");
                }
            }
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
        }
    }

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnBatal, BtnEdit);
        }
    }

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {
        if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"pasien");
        }else if(KdPetugas.getText().trim().equals("")||NmPetugas.getText().trim().equals("")){
            Valid.textKosong(KdPetugas,"Petugas");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdPetugas.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString())){
                        if(Sequel.cekTanggal48jam(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString(),Sequel.ambiltanggalsekarang())==true){
                            if(TanggalRegistrasi.getText().equals("")){
                                TanggalRegistrasi.setText(Sequel.cariIsi("select concat(reg_periksa.tgl_registrasi,' ',reg_periksa.jam_reg) from reg_periksa where reg_periksa.no_rawat=?",TNoRw.getText()));
                            }
                            if(Sequel.cekTanggalRegistrasi(TanggalRegistrasi.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem())==true){
                                ganti();
                            }
                        }
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh petugas yang bersangkutan..!!");
                    }
                }
            }else{
                JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
            }
        }
    }

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnEditActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnHapus, BtnPrint);
        }
    }

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {
        if(tbObat.getSelectedRow()>-1){
            getData();
            exportHTML();
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
        }
    }

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnEdit, BtnKeluar);
        }
    }

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnKeluarActionPerformed(null);
        }else{Valid.pindah(evt,BtnEdit,TCari);}
    }

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }
    }

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {
        runBackground(() ->tampil());
    }

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, TCari, BtnAll);
        }
    }

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {
        TCari.setText("");
        runBackground(() ->tampil());
    }

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            runBackground(() ->tampil());
            TCari.setText("");
        }else{
            Valid.pindah(evt, BtnCari, TPasien);
        }
    }

    private void TanggalKeyPressed(java.awt.event.KeyEvent evt) {
        Valid.pindah(evt,TCari,Jam);
    }

    private void TNoRMKeyPressed(java.awt.event.KeyEvent evt) {
    }

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {
        if(tabMode.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
    }

    private void tbObatKeyPressed(java.awt.event.KeyEvent evt) {
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
    }

    private void JamKeyPressed(java.awt.event.KeyEvent evt) {
        Valid.pindah(evt,Tanggal,Menit);
    }

    private void MenitKeyPressed(java.awt.event.KeyEvent evt) {
        Valid.pindah(evt,Jam,Detik);
    }

    private void DetikKeyPressed(java.awt.event.KeyEvent evt) {
        Valid.pindah(evt,Menit,btnPetugas);
    }

    private void btnPetugasActionPerformed(java.awt.event.ActionEvent evt) {
        if (petugas == null || !petugas.isDisplayable()) {
            petugas=new DlgCariPetugas(null,false);
            petugas.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            petugas.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(petugas.getTable().getSelectedRow()!= -1){
                        KdPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                        NmPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());
                    }
                    KdPetugas.requestFocus();
                    petugas=null;
                }
            });

            petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            petugas.setLocationRelativeTo(internalFrame1);
        }

        if (petugas == null) return;
        if (!petugas.isVisible()) {
            petugas.isCek();
            petugas.emptTeks();
        }
        if (petugas.isVisible()) {
            petugas.toFront();
            return;
        }
        petugas.setVisible(true);
    }

    private void btnPetugasKeyPressed(java.awt.event.KeyEvent evt) {
        Valid.pindah(evt,Detik,btnPetugas);
    }

    private void ChkInputActionPerformed(java.awt.event.ActionEvent evt) {
        isForm();
    }

    private void MnNIHSSActionPerformed(java.awt.event.ActionEvent evt) {
        if(tbObat.getSelectedRow()>-1){
            getData();
            exportHTML();
        }else{
            JOptionPane.showMessageDialog(null,"Silahkan anda pilih data terlebih dahulu..!!");
        }
    }

    private void formWindowOpened(java.awt.event.WindowEvent evt) {
        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        runBackground(() ->tampil());
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        runBackground(() ->tampil());
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        runBackground(() ->tampil());
                    }
                }
            });
        }
    }

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMNIHSS dialog = new RMNIHSS(new javax.swing.JFrame(), true);
            dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    System.exit(0);
                }
            });
            dialog.setVisible(true);
        });
    }

    // Variables declaration - do not modify
    private widget.Button BtnAll;
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.ComboBox Detik;
    private widget.CekBox ChkInput;
    private widget.CekBox ChkKejadian;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.PanelBiasa FormInput;
    private widget.ComboBox Jam;
    private widget.TextBox Jk;
    private widget.TextBox KdPetugas;
    private widget.Label LCount;
    private widget.ComboBox Menit;
    private widget.MenuItem MnNIHSS;
    private widget.TextBox NIK;
    private widget.TextBox NmPetugas;
    private widget.ComboBox NilaiAtaksia;
    private widget.ComboBox NilaiBahasa;
    private widget.ComboBox NilaiDisartria;
    private widget.ComboBox NilaiGaze;
    private widget.ComboBox NilaiKesadaran;
    private widget.ComboBox NilaiMenjawab;
    private widget.ComboBox NilaiMotorikLenganKanan;
    private widget.ComboBox NilaiMotorikLenganKiri;
    private widget.ComboBox NilaiMotorikTungkaiKanan;
    private widget.ComboBox NilaiMotorikTungkaiKiri;
    private widget.ComboBox NilaiNeglect;
    private widget.ComboBox NilaiParesisWajah;
    private widget.ComboBox NilaiPerintah;
    private widget.ComboBox NilaiSensorik;
    private widget.ComboBox NilaiVisual;
    private javax.swing.JPanel PanelInput;
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.Tanggal Tanggal;
    private widget.TextBox TanggalRegistrasi;
    private widget.TextBox TglLahir;
    private widget.TextBox TotalSkor;
    private widget.Button btnPetugas;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel16;
    private widget.Label jLabel18;
    private widget.Label jLabel19;
    private widget.Label jLabel21;
    private widget.Label jLabel4;
    private widget.Label jLabel5;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel9;
    private javax.swing.JPanel jPanel3;
    private widget.PopupMenu jPopupMenu1;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.ScrollPane scrollInput;
    private widget.Table tbObat;
    // End of variables declaration

    private void tampil() {
        Valid.tabelKosong(tabMode);
        PreparedStatement ps = null;
        ResultSet rs = null;
        try{
            String sql="select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.tgl_lahir,pasien.jk,"+
                    "penilaian_nihss.nip,petugas.nama,penilaian_nihss.tanggal,"+
                    "penilaian_nihss.nilai_kesadaran,penilaian_nihss.nilai_menjawab,penilaian_nihss.nilai_perintah,"+
                    "penilaian_nihss.nilai_gaze,penilaian_nihss.nilai_visual,penilaian_nihss.nilai_paresis_wajah,"+
                    "penilaian_nihss.nilai_motorik_lengan_kanan,penilaian_nihss.nilai_motorik_lengan_kiri,"+
                    "penilaian_nihss.nilai_motorik_tungkai_kanan,penilaian_nihss.nilai_motorik_tungkai_kiri,"+
                    "penilaian_nihss.nilai_ataksia,penilaian_nihss.nilai_sensorik,penilaian_nihss.nilai_bahasa,"+
                    "penilaian_nihss.nilai_disartria,penilaian_nihss.nilai_neglect,penilaian_nihss.total_skor "+
                    "from penilaian_nihss inner join reg_periksa on penilaian_nihss.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join petugas on penilaian_nihss.nip=petugas.nip "+
                    "where penilaian_nihss.tanggal between ? and ? ";
            if(!TCari.getText().trim().equals("")){
                sql=sql+"and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                        "penilaian_nihss.nip like ? or petugas.nama like ?) ";
            }
            sql=sql+"order by penilaian_nihss.tanggal";
            ps=koneksi.prepareStatement(sql);
            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                if(!TCari.getText().trim().equals("")){
                    ps.setString(3,"%"+TCari.getText()+"%");
                    ps.setString(4,"%"+TCari.getText()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                }
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),
                        rs.getDate("tgl_lahir"),rs.getString("jk"),rs.getString("nip"),rs.getString("nama"),
                        rs.getString("tanggal"),
                        rs.getString("nilai_kesadaran"),rs.getString("nilai_menjawab"),rs.getString("nilai_perintah"),
                        rs.getString("nilai_gaze"),rs.getString("nilai_visual"),rs.getString("nilai_paresis_wajah"),
                        rs.getString("nilai_motorik_lengan_kanan"),rs.getString("nilai_motorik_lengan_kiri"),
                        rs.getString("nilai_motorik_tungkai_kanan"),rs.getString("nilai_motorik_tungkai_kiri"),
                        rs.getString("nilai_ataksia"),rs.getString("nilai_sensorik"),rs.getString("nilai_bahasa"),
                        rs.getString("nilai_disartria"),rs.getString("nilai_neglect"),rs.getString("total_skor")
                    });
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        LCount.setText(""+tabMode.getRowCount());
    }

    public void emptTeks() {
        for (widget.ComboBox cb : cbNilai) {
            cb.setSelectedIndex(0);
        }
        Tanggal.setDate(new Date());
        HasilSkor();
    }

    private static String sel(Object o) {
        return o == null ? "" : o.toString();
    }

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            int row=tbObat.getSelectedRow();
            TNoRw.setText(sel(tbObat.getValueAt(row,0)));
            TNoRM.setText(sel(tbObat.getValueAt(row,1)));
            TPasien.setText(sel(tbObat.getValueAt(row,2)));
            TglLahir.setText(sel(tbObat.getValueAt(row,3)));
            Jk.setText(sel(tbObat.getValueAt(row,4)));
            KdPetugas.setText(sel(tbObat.getValueAt(row,5)));
            NmPetugas.setText(sel(tbObat.getValueAt(row,6)));
            String nik=Sequel.cariIsi("select pasien.no_ktp from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis where reg_periksa.no_rawat=?", TNoRw.getText());
            NIK.setText(nik==null ? "" : nik);
            String tgl=sel(tbObat.getValueAt(row,7));
            if(tgl.length()>=19){
                Jam.setSelectedItem(tgl.substring(11,13));
                Menit.setSelectedItem(tgl.substring(14,16));
                Detik.setSelectedItem(tgl.substring(17,19));
            }
            setNilai(NilaiKesadaran,sel(tbObat.getValueAt(row,8)));
            setNilai(NilaiMenjawab,sel(tbObat.getValueAt(row,9)));
            setNilai(NilaiPerintah,sel(tbObat.getValueAt(row,10)));
            setNilai(NilaiGaze,sel(tbObat.getValueAt(row,11)));
            setNilai(NilaiVisual,sel(tbObat.getValueAt(row,12)));
            setNilai(NilaiParesisWajah,sel(tbObat.getValueAt(row,13)));
            setNilai(NilaiMotorikLenganKanan,sel(tbObat.getValueAt(row,14)));
            setNilai(NilaiMotorikLenganKiri,sel(tbObat.getValueAt(row,15)));
            setNilai(NilaiMotorikTungkaiKanan,sel(tbObat.getValueAt(row,16)));
            setNilai(NilaiMotorikTungkaiKiri,sel(tbObat.getValueAt(row,17)));
            setNilai(NilaiAtaksia,sel(tbObat.getValueAt(row,18)));
            setNilai(NilaiSensorik,sel(tbObat.getValueAt(row,19)));
            setNilai(NilaiBahasa,sel(tbObat.getValueAt(row,20)));
            setNilai(NilaiDisartria,sel(tbObat.getValueAt(row,21)));
            setNilai(NilaiNeglect,sel(tbObat.getValueAt(row,22)));
            String total=sel(tbObat.getValueAt(row,23));
            if(total.equals("")){
                HasilSkor();
            }else{
                TotalSkor.setText(total);
            }
            if(tgl.length()>=10){
                Valid.SetTgl(Tanggal,tgl);
            }
        }
    }

    private void isRawat() {
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,pasien.no_ktp,"+
                    "reg_periksa.tgl_registrasi,reg_periksa.jam_reg "+
                    "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "where reg_periksa.no_rawat=?");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    DTPCari1.setDate(rs.getDate("tgl_registrasi"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    Jk.setText(rs.getString("jk"));
                    TglLahir.setText(rs.getString("tgl_lahir"));
                    NIK.setText(rs.getString("no_ktp"));
                    TanggalRegistrasi.setText(rs.getString("tgl_registrasi")+" "+rs.getString("jam_reg"));
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }
    }

    public void setNoRm(String norwt,String norm,String namapasien) {
        emptTeks();
        TNoRw.setText(norwt);
        TNoRM.setText(norm);
        TPasien.setText(namapasien);
        TCari.setText(norwt);
        isRawat();
        ChkInput.setSelected(true);
        isForm();
        runBackground(() ->tampil());
    }

    private void isForm(){
        if(ChkInput.isSelected()==true){
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH,internalFrame1.getHeight()-175));
            FormInput.setVisible(true);
            ChkInput.setVisible(true);
        }else if(ChkInput.isSelected()==false){
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH,20));
            FormInput.setVisible(false);
            ChkInput.setVisible(true);
        }
    }

    public void isCek(){
        BtnSimpan.setEnabled(akses.getpenilaian_nihss());
        BtnHapus.setEnabled(akses.getpenilaian_nihss());
        BtnEdit.setEnabled(akses.getpenilaian_nihss());
        BtnPrint.setEnabled(akses.getpenilaian_nihss());
        if(akses.getjml2()>=1){
            KdPetugas.setEditable(false);
            btnPetugas.setEnabled(false);
            KdPetugas.setText(akses.getkode());
            NmPetugas.setText(Sequel.CariPetugas(KdPetugas.getText()));
            if(NmPetugas.getText().equals("")){
                KdPetugas.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan petugas...!!");
            }
        }

        if(TANGGALMUNDUR.equals("no")){
            if(!akses.getkode().equals("Admin Utama")){
                Tanggal.setEditable(false);
                Tanggal.setEnabled(false);
                ChkKejadian.setEnabled(false);
                Jam.setEnabled(false);
                Menit.setEnabled(false);
                Detik.setEnabled(false);
            }
        }
    }

    private void jam(){
        ActionListener taskPerformer = new ActionListener(){
            private int nilai_jam;
            private int nilai_menit;
            private int nilai_detik;
            public void actionPerformed(ActionEvent e) {
                String nol_jam = "";
                String nol_menit = "";
                String nol_detik = "";

                Date now = Calendar.getInstance().getTime();

                if(ChkKejadian.isSelected()==true){
                    nilai_jam = now.getHours();
                    nilai_menit = now.getMinutes();
                    nilai_detik = now.getSeconds();
                }else if(ChkKejadian.isSelected()==false){
                    nilai_jam =Jam.getSelectedIndex();
                    nilai_menit =Menit.getSelectedIndex();
                    nilai_detik =Detik.getSelectedIndex();
                }

                if (nilai_jam <= 9) {
                    nol_jam = "0";
                }
                if (nilai_menit <= 9) {
                    nol_menit = "0";
                }
                if (nilai_detik <= 9) {
                    nol_detik = "0";
                }
                String jam = nol_jam + Integer.toString(nilai_jam);
                String menit = nol_menit + Integer.toString(nilai_menit);
                String detik = nol_detik + Integer.toString(nilai_detik);
                Jam.setSelectedItem(jam);
                Menit.setSelectedItem(menit);
                Detik.setSelectedItem(detik);
            }
        };
        timerJam = new javax.swing.Timer(1000, taskPerformer);
        timerJam.start();
    }

    private String nilai(widget.ComboBox cb) {
        String s = cb.getSelectedItem()==null ? "0" : cb.getSelectedItem().toString().trim();
        if(s.startsWith("UN")){
            return "UN";
        }
        if(s.equals("")){
            return "0";
        }
        return s.substring(0,1);
    }

    private int nilaiAngka(widget.ComboBox cb) {
        try {
            return Integer.parseInt(nilai(cb));
        } catch (Exception e) {
            return 0;
        }
    }

    private void setNilai(widget.ComboBox cb, String v) {
        String isi = v==null ? "" : v.trim();
        if(isi.equals("UN")){
            cb.setSelectedIndex(cb.getItemCount()-1);
        }else if(isi.equals("")){
            cb.setSelectedIndex(0);
        }else{
            boolean ketemu=false;
            for(int k=0;k<cb.getItemCount();k++){
                String t=cb.getItemAt(k).toString().trim();
                if(t.startsWith(isi+" = ")){
                    cb.setSelectedIndex(k);
                    ketemu=true;
                    break;
                }
            }
            if(!ketemu){
                cb.setSelectedIndex(0);
            }
        }
    }

    private void HasilSkor() {
        if(!siap){
            return;
        }
        int total = nilaiAngka(NilaiKesadaran)+nilaiAngka(NilaiMenjawab)+nilaiAngka(NilaiPerintah)
                +nilaiAngka(NilaiGaze)+nilaiAngka(NilaiVisual)+nilaiAngka(NilaiParesisWajah)
                +nilaiAngka(NilaiMotorikLenganKanan)+nilaiAngka(NilaiMotorikLenganKiri)
                +nilaiAngka(NilaiMotorikTungkaiKanan)+nilaiAngka(NilaiMotorikTungkaiKiri)
                +nilaiAngka(NilaiAtaksia)+nilaiAngka(NilaiSensorik)+nilaiAngka(NilaiBahasa)
                +nilaiAngka(NilaiDisartria)+nilaiAngka(NilaiNeglect);
        TotalSkor.setText(""+total);
    }

    private void simpan() {
        String[] v = new String[20];
        v[0]=TNoRw.getText();
        v[1]=Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem();
        v[2]=KdPetugas.getText();
        for(int k=0;k<cbNilai.size();k++){
            v[3+k]=nilai(cbNilai.get(k));
        }
        v[18]=TotalSkor.getText();
        v[19]=null;
        if(Sequel.menyimpantf("penilaian_nihss","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","Data",20,v)==true){
            tabMode.addRow(new Object[]{
                TNoRw.getText(),TNoRM.getText(),TPasien.getText(),TglLahir.getText(),Jk.getText(),
                KdPetugas.getText(),NmPetugas.getText(),v[1],
                v[3],v[4],v[5],v[6],v[7],v[8],v[9],v[10],v[11],v[12],v[13],v[14],v[15],v[16],v[17],
                TotalSkor.getText()
            });
            LCount.setText(""+tabMode.getRowCount());
            emptTeks();
        }
    }

    private void ganti() {
        String[] v = new String[20];
        v[0]=Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem();
        v[1]=KdPetugas.getText();
        for(int k=0;k<cbNilai.size();k++){
            v[2+k]=nilai(cbNilai.get(k));
        }
        v[17]=TotalSkor.getText();
        v[18]=tbObat.getValueAt(tbObat.getSelectedRow(),0).toString();
        v[19]=tbObat.getValueAt(tbObat.getSelectedRow(),7).toString();
        boolean ok = Sequel.mengedittf("penilaian_nihss","no_rawat=? and tanggal=?","tanggal=?,nip=?,nilai_kesadaran=?,nilai_menjawab=?,nilai_perintah=?,"+
                "nilai_gaze=?,nilai_visual=?,nilai_paresis_wajah=?,nilai_motorik_lengan_kanan=?,nilai_motorik_lengan_kiri=?,"+
                "nilai_motorik_tungkai_kanan=?,nilai_motorik_tungkai_kiri=?,nilai_ataksia=?,nilai_sensorik=?,nilai_bahasa=?,"+
                "nilai_disartria=?,nilai_neglect=?,total_skor=?",20,v);
        if(ok){
            int row=tbObat.getSelectedRow();
            tbObat.setValueAt(TNoRw.getText(),row,0);
            tbObat.setValueAt(TNoRM.getText(),row,1);
            tbObat.setValueAt(TPasien.getText(),row,2);
            tbObat.setValueAt(TglLahir.getText(),row,3);
            tbObat.setValueAt(Jk.getText(),row,4);
            tbObat.setValueAt(KdPetugas.getText(),row,5);
            tbObat.setValueAt(NmPetugas.getText(),row,6);
            tbObat.setValueAt(v[0],row,7);
            for(int k=0;k<cbNilai.size();k++){
                tbObat.setValueAt(v[2+k],row,8+k);
            }
            tbObat.setValueAt(TotalSkor.getText(),row,23);
            emptTeks();
        }
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from penilaian_nihss where no_rawat=? and tanggal=?",2,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),
            tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()
        })==true){
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            emptTeks();
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }

    private static String esc(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }

    private static String kelasFont(String tag) {
        char t = tag == null || tag.isEmpty() ? 'N' : tag.charAt(0);
        if (t == 'B') {
            return "fB";
        } else if (t == 'I') {
            return "fI";
        } else if (t == 'A') {
            return "fA";
        } else if (t == 'M') {
            return "fM";
        } else if (t == 'D') {
            return "fD";
        }
        return "fN";
    }

    private static String teksSvg(float x, float y, float ukuran, String kelas, String isi, boolean tengah, boolean rotasiKiri) {
        String pos = rotasiKiri ? " transform=\"rotate(-90 " + x + " " + y + ")\"" : "";
        return "<text class=\"" + kelas + "\" x=\"" + x + "\" y=\"" + y + "\" font-size=\"" + ukuran + "\""
                + (tengah ? " text-anchor=\"middle\"" : "")
                + pos + " xml:space=\"preserve\">" + esc(isi) + "</text>\n";
    }

    private static void gambarLembar(StringBuilder sb, String[] arrT, String[] arrV, String[] arrH, String[] arrR) {
        for (String s : arrR) {
            if (!s.endsWith("|G") && !s.endsWith("|B")) {
                continue;
            }
            String[] p = s.split("\\|");
            float x0 = Float.parseFloat(p[0]);
            float yt = Float.parseFloat(p[1]);
            float x1 = Float.parseFloat(p[2]);
            float yb = Float.parseFloat(p[3]);
            String warna = s.endsWith("|G") ? "#D9D9D9" : "#000";
            sb.append("<rect x=\"").append(x0).append("\" y=\"").append(yt).append("\" width=\"").append(x1 - x0)
                    .append("\" height=\"").append(yb - yt).append("\" fill=\"").append(warna).append("\"/>\n");
        }
        for (String s : arrV) {
            String[] p = s.split("\\|");
            sb.append("<line x1=\"").append(p[0]).append("\" y1=\"").append(p[1]).append("\" x2=\"").append(p[0])
                    .append("\" y2=\"").append(p[2]).append("\" stroke=\"#000\" stroke-width=\"0.5\"/>\n");
        }
        for (String s : arrH) {
            String[] p = s.split("\\|");
            sb.append("<line x1=\"").append(p[1]).append("\" y1=\"").append(p[0]).append("\" x2=\"").append(p[2])
                    .append("\" y2=\"").append(p[0]).append("\" stroke=\"#000\" stroke-width=\"0.5\"/>\n");
        }
        for (String s : arrR) {
            if (!s.endsWith("|W")) {
                continue;
            }
            String[] p = s.split("\\|");
            float x0 = Float.parseFloat(p[0]);
            float yt = Float.parseFloat(p[1]);
            float x1 = Float.parseFloat(p[2]);
            float yb = Float.parseFloat(p[3]);
            sb.append("<rect x=\"").append(x0).append("\" y=\"").append(yt).append("\" width=\"").append(x1 - x0)
                    .append("\" height=\"").append(yb - yt)
                    .append("\" fill=\"#fff\" stroke=\"#000\" stroke-width=\"0.75\"/>\n");
        }
        for (String s : arrT) {
            String[] p = s.split("\\|", 5);
            sb.append(teksSvg(Float.parseFloat(p[1]), Float.parseFloat(p[0]), Float.parseFloat(p[2]), kelasFont(p[3]), p[4], false, false));
        }
    }

    private static void tulisNilai(StringBuilder sb, List<String[]> data, int idx, float[] kolom, float y, String kelas) {
        for (int i = 0; i < data.size() && i < kolom.length; i++) {
            String v = data.get(i)[idx];
            if (v != null && !v.trim().isEmpty()) {
                sb.append(teksSvg(kolom[i], y, 11f, kelas, v.trim(), true, false));
            }
        }
    }

    private void exportHTML() {
        String norw = TNoRw.getText().trim();
        if (norw.equals("")) {
            System.out.println("Notif : pilih data pasien terlebih dahulu");
            return;
        }
        String norm = TNoRM.getText().trim();
        String nama = TPasien.getText().trim();
        String tgllahir = TglLahir.getText().trim();
        String nik = Sequel.cariIsi("select pasien.no_ktp from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis where reg_periksa.no_rawat=?", norw);
        if (nik == null) {
            nik = "";
        }
        List<String[]> data = new ArrayList<>();
        PreparedStatement p = null;
        ResultSet r = null;
        try {
            p = koneksi.prepareStatement("select tanggal,nilai_kesadaran,nilai_menjawab,nilai_perintah,nilai_gaze,nilai_visual,"+
                    "nilai_paresis_wajah,nilai_motorik_lengan_kanan,nilai_motorik_lengan_kiri,nilai_motorik_tungkai_kanan,"+
                    "nilai_motorik_tungkai_kiri,nilai_ataksia,nilai_sensorik,nilai_bahasa,nilai_disartria,nilai_neglect,"+
                    "total_skor from (select tanggal,nilai_kesadaran,nilai_menjawab,nilai_perintah,nilai_gaze,nilai_visual,"+
                    "nilai_paresis_wajah,nilai_motorik_lengan_kanan,nilai_motorik_lengan_kiri,nilai_motorik_tungkai_kanan,"+
                    "nilai_motorik_tungkai_kiri,nilai_ataksia,nilai_sensorik,nilai_bahasa,nilai_disartria,nilai_neglect,"+
                    "total_skor from penilaian_nihss where no_rawat=? order by tanggal desc limit 5) x order by tanggal asc");
            p.setString(1, norw);
            r = p.executeQuery();
            while (r.next()) {
                String tgl = r.getString("tanggal");
                if (tgl != null && tgl.length() >= 10) {
                    tgl = tgl.substring(0, 10);
                }
                data.add(new String[]{
                    tgl, r.getString("nilai_kesadaran"), r.getString("nilai_menjawab"), r.getString("nilai_perintah"),
                    r.getString("nilai_gaze"), r.getString("nilai_visual"), r.getString("nilai_paresis_wajah"),
                    r.getString("nilai_motorik_lengan_kanan"), r.getString("nilai_motorik_lengan_kiri"),
                    r.getString("nilai_motorik_tungkai_kanan"), r.getString("nilai_motorik_tungkai_kiri"),
                    r.getString("nilai_ataksia"), r.getString("nilai_sensorik"), r.getString("nilai_bahasa"),
                    r.getString("nilai_disartria"), r.getString("nilai_neglect"), r.getString("total_skor")
                });
            }
        } catch (Exception e) {
            System.out.println("Notif data : " + e);
        } finally {
            if (r != null) {
                try {
                    r.close();
                } catch (Exception e) {
                }
            }
            if (p != null) {
                try {
                    p.close();
                } catch (Exception e) {
                }
            }
        }

        float[] kol = new float[]{405.45f, 448.13f, 487.68f, 527.23f, 566.93f};
        float[] kolArm = new float[]{419.40f, 449.63f, 487.68f, 527.23f, 566.93f};
        File f = new File("NIHSS" + norw.replaceAll("/", "") + ".html");
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("<!doctype html>\n<html><head><meta charset=\"utf-8\"><title>NIHSS (STROKE)</title><style>\n")
                    .append("@page{size:612pt 1008pt;margin:0}\n")
                    .append("html,body{margin:0;padding:0}\n")
                    .append("*{-webkit-print-color-adjust:exact !important;print-color-adjust:exact !important;color-adjust:exact !important;}\n")
                    .append("svg.page{display:block;width:612pt;height:1008pt;background:#fff;page-break-after:always}\n")
                    .append("svg.page:last-child{page-break-after:auto}\n")
                    .append(".fN{font-family:Calibri,\"Segoe UI\",sans-serif}\n")
                    .append(".fB{font-family:Calibri,\"Segoe UI\",sans-serif;font-weight:bold}\n")
                    .append(".fI{font-family:Calibri,\"Segoe UI\",sans-serif;font-style:italic}\n")
                    .append(".fA{font-family:\"Arial Black\",Arial,sans-serif}\n")
                    .append(".fM{font-family:Arial,sans-serif}\n")
                    .append(".fD{font-family:Arial,sans-serif;font-weight:bold}\n")
                    .append("text{white-space:pre}\n")
                    .append("</style></head><body>\n");

            sb.append("<svg class=\"page\" viewBox=\"0 0 612 1008\" xmlns=\"http://www.w3.org/2000/svg\">\n");
            gambarLembar(sb, NP1T, NP1V, NP1H, NP1R);

            sb.append("<image href=\"gambar/Logorsud.png\" x=\"26.8\" y=\"30.0\" width=\"53.6\" height=\"55.2\" preserveAspectRatio=\"none\"/>\n");
            sb.append(teksSvg(93.05f, 45.41f, 14f, "fA", "RSUD H. BADARUDDIN KASIM", false, false));
            sb.append(teksSvg(93.05f, 57.25f, 8f, "fD", "JL. Tanjung Baru, Desa Maburai, Murung Pudak", false, false));
            sb.append(teksSvg(93.05f, 66.44f, 8f, "fD", "05262021018", false, false));
            sb.append(teksSvg(93.05f, 75.64f, 8f, "fD", "Email: rsudhb.tanjung@gmail.com", false, false));

            sb.append(teksSvg(486.60f, 48.02f, 11f, "fN", norm, false, false));
            sb.append(teksSvg(486.60f, 61.45f, 11f, "fN", nama, false, false));
            sb.append(teksSvg(486.60f, 74.88f, 11f, "fN", tgllahir, false, false));
            sb.append(teksSvg(486.60f, 88.31f, 11f, "fN", nik, false, false));

            for (int k = 0; k < data.size() && k < kol.length; k++) {
                sb.append(teksSvg(kol[k], 144.61f, 8f, "fN", data.get(k)[0], true, false));
            }
            tulisNilai(sb, data, 1, kol, 212.76f, "fN");
            tulisNilai(sb, data, 2, kol, 287.11f, "fN");
            tulisNilai(sb, data, 3, kol, 341.32f, "fN");
            tulisNilai(sb, data, 4, kol, 415.68f, "fN");
            tulisNilai(sb, data, 5, kol, 523.60f, "fN");
            tulisNilai(sb, data, 6, kol, 644.95f, "fN");
            tulisNilai(sb, data, 7, kolArm, 765.96f, "fN");
            tulisNilai(sb, data, 8, kolArm, 874.71f, "fN");
            sb.append(teksSvg(398.42f, 816.20f, 11f, "fN", "KANAN:", false, true));
            sb.append(teksSvg(398.42f, 913.05f, 11f, "fN", "KIRI:", false, true));
            sb.append("</svg>\n");

            sb.append("<svg class=\"page\" viewBox=\"0 0 612 1008\" xmlns=\"http://www.w3.org/2000/svg\">\n");
            gambarLembar(sb, NP2T, NP2V, NP2H, NP2R);
            tulisNilai(sb, data, 9, kolArm, 102.08f, "fN");
            tulisNilai(sb, data, 10, kolArm, 169.78f, "fN");
            tulisNilai(sb, data, 11, kol, 230.74f, "fN");
            tulisNilai(sb, data, 12, kol, 298.38f, "fN");
            tulisNilai(sb, data, 13, kol, 419.73f, "fN");
            tulisNilai(sb, data, 14, kol, 554.51f, "fN");
            tulisNilai(sb, data, 15, kol, 649.01f, "fN");
            sb.append(teksSvg(398.42f, 125.85f, 11f, "fN", "Kanan:", false, true));
            sb.append(teksSvg(398.42f, 193.55f, 11f, "fN", "Kiri:", false, true));
            tulisNilai(sb, data, 16, kol, 696.08f, "fB");
            sb.append("</svg>\n</body></html>\n");

            try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(f), StandardCharsets.UTF_8))) {
                bw.write(sb.toString());
            }
            System.out.println("HTML : " + f.getAbsolutePath());
            try {
                Desktop.getDesktop().browse(f.toURI());
            } catch (Exception e) {
                System.out.println("Notif buka browser : " + e);
            }
        } catch (Exception e) {
            System.out.println("Notif HTML : " + e);
        }
    }

    private void runBackground(Runnable task) {
        if (ceksukses) return;
        if (executor.isShutdown() || executor.isTerminated()) return;
        if (!isDisplayable()) return;

        ceksukses = true;
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

        try {
            executor.submit(() -> {
                try {
                    task.run();
                } finally {
                    ceksukses = false;
                    SwingUtilities.invokeLater(() -> {
                        if (isDisplayable()) {
                            setCursor(Cursor.getDefaultCursor());
                        }
                    });
                }
            });
        } catch (RejectedExecutionException ex) {
            ceksukses = false;
        }
    }

    @Override
    public void dispose() {
        if (timerJam != null) {
            timerJam.stop();
        }
        executor.shutdownNow();
        super.dispose();
    }

    @Override
    public void addNotify() {
        super.addNotify();
        if (timerJam != null && !timerJam.isRunning()) {
            timerJam.start();
        }
    }

    private static final String[] NP1T={
        "104.32|251.45|11.0|B|NIHSS (STROKE)",
        "130.27|427.55|11.0|B|TANGGAL PEMERIKSAAN",
        "130.27|41.1|11.0|B|No",
        "130.27|75.99|11.0|B|PARAMETER ",
        "143.69|72.97|11.0|B|YANG DINILAI",
        "144.19|250.2|11.0|B|SKALA",
        "158.12|472.28|11.0|B|SKOR",
        "172.05|41.1|11.0|N|1a",
        "172.05|67.7|11.0|N|Tingkat ",
        "185.48|67.7|11.0|N|Kesadaran",
        "172.05|152.45|11.0|N|0 = Sadar Penuh",
        "185.48|152.45|11.0|N|1 = Tidak sadar penuh : dapat     dibangunkan ",
        "198.91|168.3|11.0|N|dengan stimulasi minor (suara)",
        "212.33|152.45|11.0|N|2 = Tidak sadar penuh : dapat berespon   dengan ",
        "225.76|168.3|11.0|N|stimulasi berulang atau stimulasi nyeri",
        "239.19|149.54|11.0|N| 3 = Koma : tidak sadar dan tidak berespon dengan ",
        "252.62|168.3|11.0|N|stimulasi apapun",
        "266.55|41.1|11.0|N|1b",
        "266.55|67.7|11.0|N|Menjawab ",
        "279.97|67.7|11.0|N|Pertanyaan",
        "266.55|152.45|11.0|N|0 = Benar Semua",
        "279.97|152.45|11.0|N|1 = 1 benar/ETT/disartria",
        "293.4|152.45|11.0|N|2 = Salah semua/a fasia/stupor/koma",
        "320.76|41.1|11.0|N|1c",
        "320.76|67.7|11.0|N|Mengikuti ",
        "334.19|67.7|11.0|N|Perintah",
        "320.76|152.45|11.0|N|0 = Mampu melakukan 2 perintah",
        "334.19|152.45|11.0|N|1 = Mampu melakukan 1 perintah",
        "347.61|152.45|11.0|N|2 = Tidak mampu melakukan perintah",
        "374.97|41.1|11.0|N|2",
        "374.97|67.7|11.0|N|Gaze : Gerakan ",
        "388.4|67.7|11.0|N|mata konyugat ",
        "401.83|67.7|11.0|N|horinzontal",
        "374.97|152.45|11.0|N|0 = Normal",
        "388.4|152.45|11.0|N|1 = Paresis ",
        "388.4|202.36|11.0|I|gaze ",
        "388.4|225.75|11.0|N|parsial pada 1 atau 2 mata, ",
        "401.83|168.3|11.0|N|terdapat abnormal ",
        "401.83|255.09|11.0|I|gaze",
        "401.83|276.0|11.0|N| namun ",
        "401.83|312.37|11.0|I|forced ",
        "415.25|168.3|11.0|I|deviation",
        "415.25|209.8|11.0|N| atau paresis ",
        "415.25|268.75|11.0|I|gaze",
        "415.25|289.66|11.0|N| total tidak ada",
        "428.68|152.45|11.0|N|2 = ",
        "428.68|168.48|11.0|I|Forced deviation",
        "428.68|242.42|11.0|N|, atau paresis gaze total tidaj ",
        "442.11|168.3|11.0|N|dapat diatasi dengan maneuver okulosefalik",
        "469.47|41.1|11.0|N|3",
        "469.47|67.7|11.0|N|Visual : Lapang ",
        "482.89|67.7|11.0|N|pandangpada ",
        "496.32|67.7|11.0|N|tes konfrontasi",
        "469.47|152.45|11.0|N|0 = Tidak ada gangguan",
        "482.89|152.45|11.0|N|1 = Paralisis minor (sulcus nasolabial rata, asimetri ",
        "496.32|168.3|11.0|N|saat tersenyum)",
        "509.75|152.45|11.0|N|2 = Paralisis parsial (paralisis total atau near  total ",
        "523.18|168.3|11.0|N|dari wajah bagian bawah)",
        "536.61|152.45|11.0|N|3 = Paralisis komplit dari satu atau kedua sisi ",
        "550.03|168.3|11.0|N|wajah (tidak ada gerakan pada sisi wajah atas ",
        "563.46|168.3|11.0|N|maupun bawah).",
        "590.82|41.1|11.0|N|4",
        "590.82|67.7|11.0|N|Paresis Wajah",
        "590.82|152.45|11.0|N|0 = Normal",
        "604.25|152.45|11.0|N|1 = Paralisis minor (sulcus nasolabial rata, asimetri ",
        "617.67|168.3|11.0|N|saat tersenyum)",
        "631.1|152.45|11.0|N|2 = Paralisis parsial (paralisis total atau near  total ",
        "644.53|168.3|11.0|N|dari wajah bagian bawah)",
        "657.96|152.45|11.0|N|3 = Paralisis komplit dari satu atau kedua sisi ",
        "671.39|168.3|11.0|N|wajah (tidak ada gerakan pada sisi wajah atas ",
        "684.81|168.3|11.0|N|maupun bawah).",
        "712.17|41.1|11.0|N|5 ",
        "712.17|67.7|11.0|N|Motorik Lengan",
        "712.17|152.45|11.0|N|0 = Tidak ada drift : lengan dapat diangkat 90 ",
        "725.6|168.3|11.0|N|(45)˚, selama minimal 10 detik penuh ",
        "739.03|152.45|11.0|N|1 = Drift, lengan dapat diangkat 90 (45) namun ",
        "752.45|168.3|11.0|N|turun sebelum 10 detik, tidak mengenai ",
        "765.88|168.3|11.0|N|tempat tidur",
        "779.31|152.45|11.0|N|2 = Ada upaya melawan gravitasi : lengan tidak ",
        "792.74|168.3|11.0|N|dapat diangkat atau dipertahankan dalam ",
        "806.17|168.3|11.0|N|posisi 90 (45)˚, jatuh mengenai tempat tidur, ",
        "819.59|168.3|11.0|N|namun ada upaya melawan gravitasi",
        "833.02|152.45|11.0|N|3 = Tidak ada upaya melawan gravitasi, tidak ",
        "846.45|168.3|11.0|N|mampu mengangkat, hanya bergeser",
        "859.88|152.45|11.0|N|4 = Tidak ada gerakan",
        "873.31|152.45|11.0|N|UN = Amputasi atau fusi sendi, jelaskan...",
        "48.02|426.95|11.0|N|No. RM",
        "48.02|476.6|11.0|N|:",
        "61.45|426.95|11.0|N|Nama",
        "61.45|476.6|11.0|N|:",
        "74.88|426.95|11.0|N|Tgl Lahir",
        "74.88|476.6|11.0|N|:",
        "88.31|426.95|11.0|N|NIK",
        "88.31|476.6|11.0|N|:"
    };

    private static final String[] NP1V={
        "35.70|119.79|918.70",
        "62.30|119.79|161.08","62.30|161.58|255.57","62.30|256.07|309.78","62.30|310.28|364.00",
        "62.30|364.50|458.49","62.30|458.99|579.84","62.30|580.34|701.20","62.30|701.70|918.70",
        "147.05|119.79|161.08","147.05|161.58|255.57","147.05|256.07|309.78","147.05|310.28|364.00",
        "147.05|364.50|458.49","147.05|458.99|579.84","147.05|580.34|701.20","147.05|701.70|918.70",
        "382.55|119.79|161.08","382.55|161.58|255.57","382.55|256.07|309.78","382.55|310.28|364.00",
        "382.55|364.50|458.49","382.55|458.99|579.84","382.55|580.34|701.20","382.55|701.70|918.70",
        "586.85|119.79|918.70",
        "428.35|133.72|147.15","467.90|133.72|147.15","507.45|133.72|147.15","547.00|133.72|147.15",
        "428.35|161.58|255.57","428.35|256.07|309.78","428.35|310.28|364.00","428.35|364.50|458.49",
        "428.35|458.99|579.84","428.35|580.34|701.20",
        "467.90|161.58|255.57","467.90|256.07|309.78","467.90|310.28|364.00","467.90|364.50|458.49",
        "467.90|458.99|579.84","467.90|580.34|701.20","467.90|701.70|918.70",
        "507.45|161.58|255.57","507.45|256.07|309.78","507.45|310.28|364.00","507.45|364.50|458.49",
        "507.45|458.99|579.84","507.45|580.34|701.20","507.45|701.70|918.70",
        "547.00|161.58|255.57","547.00|256.07|309.78","547.00|310.28|364.00","547.00|364.50|458.49",
        "547.00|458.99|579.84","547.00|580.34|701.20",
        "407.45|701.70|821.85","407.45|822.35|918.70","431.35|701.70|918.70","546.20|701.70|918.70"
    };

    private static final String[] NP1H={
        "119.54|35.45|587.10","133.47|382.80|586.60","147.40|382.80|586.60","161.33|35.95|586.60",
        "255.82|35.95|586.60","310.03|35.95|586.60","364.25|35.95|586.60","458.74|35.95|586.60",
        "580.09|35.95|586.60","701.45|35.95|586.60","822.10|382.80|431.10","918.95|35.45|587.10"
    };

    private static final String[] NP1R={
        "382.80|701.70|407.20|821.85|G","382.80|822.35|407.20|918.70|G","419.40|33.60|588.60|91.80|W"
    };

    private static final String[] NP2T={
        "74.77|41.1|11.0|N|6","74.77|67.7|11.0|N|Motorik Tungkai",
        "74.77|152.45|11.0|N|0 = Tidak ada ","74.77|213.7|11.0|I|drift : ",
        "74.77|240.62|11.0|N|tungkai dapat dipertahankan ","88.2|152.45|11.0|N|dalam posisi 30˚ minimal 5 detik",
        "101.63|152.45|11.0|N|1 = Drift : tungkai jatuh persis 5 detik, namun ",
        "115.06|152.45|11.0|N|tidak mengenai tempat tidur",
        "128.49|152.45|11.0|N|2 = Ada upaya melawan gravitasi : tungkai jatuh ",
        "141.91|152.45|11.0|N|mengenai tempat tidur dalam 5 detik, namun ada ",
        "155.34|152.45|11.0|N|upaya melawan gravitasi.",
        "168.77|152.45|11.0|N|3 = Tidak ada upaya melawan gravitasi",
        "182.2|152.45|11.0|N|4 = Tidak ada gerakan",
        "195.63|152.45|11.0|N|UN = amputasi atau fusi sendi, jelaskan...",
        "210.17|41.1|11.0|N|7","210.17|67.7|11.0|N|Ataksi anggota ","223.6|67.7|11.0|N|gerak",
        "210.17|152.45|11.0|N|0 = Tidak ada ataksia","223.6|152.45|11.0|N|1 = Ataksia pada satu ekstremitas",
        "237.03|152.45|11.0|N|2 = Ataksia pada 2 atau lebih ekstremitas",
        "250.46|152.45|11.0|N|UN = Amputasi atau fusi sendi, jelaskan...",
        "264.39|41.1|11.0|N|8","264.39|67.7|11.0|N|Sensorik",
        "264.39|152.45|11.0|N|0 = Normal : tidak ada gangguan sensorik",
        "277.81|152.45|11.0|N|1 = Gangguan sensorik ringan-sedang; sensasi ",
        "291.24|168.3|11.0|N|disentuh atau nyeri berkurang namun masih ","304.67|168.3|11.0|N|terasa disentuh",
        "318.1|152.45|11.0|N|2 = Gangguan sensorik berat; tidak merasakan ",
        "331.53|168.3|11.0|N|sentuhan di wajah, lengan, atau tungkai",
        "345.45|41.1|11.0|N|9","345.45|67.7|11.0|N|Bahasa Terbalik",
        "345.45|152.45|11.0|N|0 = Normal; tidak ada afasia",
        "358.88|152.45|11.0|N|1 = Afasia ringan – sedang ; dapat berkomunikasi ",
        "372.31|168.3|11.0|N|namun terbatas. Masih dapat mengenali ",
        "385.74|168.3|11.0|N|benda namun kesulitan bicara percakapan dan ","399.17|168.3|11.0|N|mengerti percakapan",
        "412.59|152.45|11.0|N|2 = Afasia berat; seluruh komunikasi melalui ",
        "426.02|168.3|11.0|N|ekspresi yang terfragmentasi, dikira-kira dan ",
        "439.45|168.3|11.0|N|pemeriksa tidak dapat memahami respons ","452.88|168.3|11.0|N|pasien",
        "466.31|152.45|11.0|N|3 = Mutisme, afasia global; tidak ada kata-kata ",
        "479.73|168.3|11.0|N|yang keluar maupun pengertian akan kata-","493.16|168.3|11.0|N|kata ",
        "507.09|41.1|11.0|N|10","507.09|67.7|11.0|N|Disartria","507.09|152.45|11.0|N|0 = Normal",
        "520.52|152.45|11.0|N|1 = Disartria ringan-sedang pasien pelo setidaknya ",
        "533.95|152.45|11.0|N|pada beberapa kata namun meski berat dapat ","547.37|152.45|11.0|N|dimengerti",
        "560.8|152.45|11.0|N|2 = Disartria berat; bicara pasien sangat pelo ","574.23|152.45|11.0|N|namun tidak afasia",
        "587.66|152.45|11.0|N|UN = Intubasi atau hambatan fisik lain, ","601.09|152.45|11.0|N|jelaskan.....",
        "615.01|41.1|11.0|N|11","615.01|67.7|11.0|N|Pengabaian & ","628.44|67.7|11.0|N|Inatensi ","641.87|67.7|11.0|N|(Neglect)",
        "615.01|152.45|11.0|N|0 = Tidak ada neglect",
        "628.44|152.45|11.0|N|1 = Tidak ada atensi pada salah satu modalitas ",
        "641.87|168.3|11.0|N|berikut ; visual, tactile, auditory, spatial, or ",
        "655.3|168.3|11.0|N|personal inattention.",
        "668.73|152.45|11.0|N|2 = Tidak ada atensi pada lebih dari satu ","682.15|152.45|11.0|N|modalitas",
        "696.08|207.6|11.0|B|TOTAL","735.45|35.45|11.0|B|NIHSS",
        "749.38|41.1|11.0|N|Total","762.81|41.1|11.0|N|NIHSS",
        "749.38|96.15|11.0|N|Derajat beratnya","762.81|96.15|11.0|N|Stroke",
        "776.74|41.1|11.0|N|0","776.74|96.15|11.0|N|Tidak ada gejala stroke",
        "790.66|41.1|11.0|N|1-4","790.66|96.15|11.0|N|Stroke ringan",
        "804.59|41.1|11.0|N|5-15","804.59|96.15|11.0|N|Stroke sedang",
        "818.52|41.1|11.0|N|16-20","818.52|96.15|11.0|N|Stroke sedang-berat",
        "832.45|41.1|11.0|N|21-42","832.45|96.15|11.0|N|Stroke berat"
    };

    private static final String[] NP2V={
        "35.70|64.30|699.04",
        "62.30|64.30|199.20","62.30|199.70|253.41","62.30|253.91|334.48","62.30|334.98|496.12",
        "62.30|496.62|604.04","62.30|604.54|685.11","62.30|685.61|699.04",
        "147.05|64.30|199.20","147.05|199.70|253.41","147.05|253.91|334.48","147.05|334.98|496.12",
        "147.05|496.62|604.04","147.05|604.54|685.11",
        "382.55|64.30|199.20","382.55|199.70|253.41","382.55|253.91|334.48","382.55|334.98|496.12",
        "382.55|496.62|604.04","382.55|604.54|685.11","382.55|685.61|699.04",
        "408.45|64.30|131.50","408.45|132.00|199.20",
        "428.35|64.30|199.20","428.35|199.70|253.41","428.35|253.91|334.48","428.35|334.98|496.12",
        "428.35|496.62|604.04","428.35|604.54|685.11",
        "467.90|64.30|199.20","467.90|199.70|253.41","467.90|253.91|334.48","467.90|334.98|496.12",
        "467.90|496.62|604.04","467.90|604.54|685.11",
        "507.45|64.30|199.20","507.45|199.70|253.41","507.45|253.91|334.48","507.45|334.98|496.12",
        "507.45|496.62|604.04","507.45|604.54|685.11",
        "547.00|64.30|199.20","586.85|64.30|699.04",
        "546.20|199.70|253.41","546.20|253.91|334.48","546.20|334.98|496.12","546.20|496.62|604.04","546.20|604.54|685.11",
        "35.70|738.91|835.40",
        "90.75|738.91|765.76","90.75|766.26|779.69","90.75|780.19|793.62","90.75|794.12|807.55",
        "90.75|808.05|821.47","90.75|821.97|835.40",
        "218.30|738.91|835.40"
    };

    private static final String[] NP2H={
        "64.05|35.45|587.10","131.75|382.80|428.10","199.45|35.95|586.60","253.66|35.95|586.60",
        "334.73|35.95|586.60","496.37|35.95|586.60","604.29|35.95|586.60","685.36|35.95|586.60",
        "699.29|35.45|587.10","738.66|35.45|218.55","766.01|35.95|218.05","779.94|35.95|218.05",
        "793.87|35.95|218.05","807.80|35.95|218.05","821.72|35.95|218.05","835.65|35.45|218.55"
    };

    private static final String[] NP2R={
        "382.80|64.30|408.20|131.50|G","382.80|132.00|408.20|199.20|G"
    };
}