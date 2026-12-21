/*
 * Form Checklist Trombolisis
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
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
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
import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

/**
 *
 * @author khanza
 */
public final class RMChecklistTrombolisis extends javax.swing.JDialog {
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
    private int yBaris=100;
    private final List<widget.ComboBox> cbStatus = new ArrayList<>();
    private final List<widget.TextBox> tbKet = new ArrayList<>();
    private static final String[] KODE = new String[]{"inklusi1","inklusi2","inklusi3","inklusi4","inklusi5",
        "eksklusi_anamnesis1","eksklusi_anamnesis2","eksklusi_anamnesis3","eksklusi_anamnesis4",
        "eksklusi_anamnesis5","eksklusi_anamnesis6","eksklusi_anamnesis7","eksklusi_anamnesis8",
        "eksklusi_fisik1","eksklusi_fisik2","eksklusi_fisik3","eksklusi_fisik4","eksklusi_fisik5",
        "eksklusi_lab1","eksklusi_lab2","eksklusi_lab3","eksklusi_lab4"};

    /** Creates new form RMChecklistTrombolisis
     * @param parent
     * @param modal */
    public RMChecklistTrombolisis(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(628,674);

        Object[] hdr=new Object[52];
        hdr[5]="Kode Petugas";hdr[6]="Nama Petugas";hdr[7]="Tanggal";
        for (int k=0;k<22;k++) {
            hdr[8+2*k]=KODE[k];
            hdr[9+2*k]="Keterangan "+KODE[k];
        }

        tabMode=new DefaultTableModel(null,hdr){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 52; i++) {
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
            }else if(i%2==0){
                column.setPreferredWidth(95);
            }else{
                column.setPreferredWidth(152);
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
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jPopupMenu1 = new widget.PopupMenu();
        MnTrombolisis = new widget.MenuItem();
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

        jPopupMenu1.setName("jPopupMenu1");

        MnTrombolisis.setBackground(new java.awt.Color(255, 255, 254));
        MnTrombolisis.setFont(new java.awt.Font("Tahoma", 0, 11));
        MnTrombolisis.setForeground(new java.awt.Color(50, 50, 50));
        MnTrombolisis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png")));
        MnTrombolisis.setText("CHECKLIST TROMBOLISIS");
        MnTrombolisis.setName("MnTrombolisis");
        MnTrombolisis.setPreferredSize(new java.awt.Dimension(250, 26));
        MnTrombolisis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnTrombolisisActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnTrombolisis);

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Checklist Trombolisis ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50)));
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
        jLabel9.setBounds(0, 72, 75, 23);

        NIK.setEditable(false);
        NIK.setHighlighter(null);
        NIK.setName("NIK");
        FormInput.add(NIK);
        NIK.setBounds(79, 72, 300, 23);

        Inklusi1 = barisStatus("Inklusi 1. Usia 18 Tahun");
        Inklusi2 = barisStatus("Inklusi 2. Diagnosis Klinis stroke dengan defisit neurologi yang jelas");
        Inklusi3 = barisStatus("Inklusi 3. Onset dapat ditentukan dengan jelas, < 4,5 jam (AHA Guideline 2013 & ESO 2009) a.b atau < 6 jam (zhang, dkk)");
        Inklusi4 = barisStatus("Inklusi 4. Tidak ada bukti pendarahan intracranial dari CT Scan/MRI (lebih dianjurkan CT Scan)");
        Inklusi5 = barisStatus("Inklusi 5. Pasien atau keluarga setuju dan telah menandatangani informed consent");
        EksklusiAnamnesis1 = barisStatus("Eksklusi Anamnesis 1. Pendarahan intracranial");
        EksklusiAnamnesis2 = barisStatus("Eksklusi Anamnesis 2. Diagnosis arteriovenous malformation (AVM) atau aneurisma");
        EksklusiAnamnesis3 = barisStatus("Eksklusi Anamnesis 3. Operasi bedah saraf, cedera kepala berat, riwayat stroke berat dalam 3 bulan");
        EksklusiAnamnesis4 = barisStatus("Eksklusi Anamnesis 4. Pendarahan saluran cerna atau pendarahan saluran kemih dalam 21 hari");
        EksklusiAnamnesis5 = barisStatus("Eksklusi Anamnesis 5. Operasi besar atau trauma berat dalam 14 hari");
        EksklusiAnamnesis6 = barisStatus("Eksklusi Anamnesis 6. Fungsi arteri pada tempat yang tidak dapat dikompresi atau fungsi lumbal dalam 7 hari sebelumnya");
        EksklusiAnamnesis7 = barisStatus("Eksklusi Anamnesis 7. Gelaja pendarahan subarachnoid");
        EksklusiAnamnesis8 = barisStatus("Eksklusi Anamnesis 8. Wanita hamil");
        EksklusiFisik1 = barisStatus("Eksklusi Fisik 1. Klinis mengalami perbaikan singkat atau gejala minor (NIHSS < 5)");
        EksklusiFisik2 = barisStatus("Eksklusi Fisik 2. TD sistolik > 185; atau Diastolik > 110");
        EksklusiFisik3 = barisStatus("Eksklusi Fisik 3. Pendarahan akut atau trauma akut (Contoh : Fraktur)");
        EksklusiFisik4 = barisStatus("Eksklusi Fisik 4. Kejang saat onset");
        EksklusiFisik5 = barisStatus("Eksklusi Fisik 5. Koma atau penurunan kesadaran berat");
        EksklusiLab1 = barisStatus("Eksklusi Lab 1. Pasien dengan riwayat minum obat antikoagulan memiliki INR > 1,7");
        EksklusiLab2 = barisStatus("Eksklusi Lab 2. Pasien mendapatkan heparin dalam 48 jam atau NOAC yang memiliki peningkatan APTT");
        EksklusiLab3 = barisStatus("Eksklusi Lab 3. Trombosit > 100.000");
        EksklusiLab4 = barisStatus("Eksklusi Lab 4. GDS > 50 mg/dL atau >400 mg/dL");


        scrollInput.setViewportView(FormInput);

        PanelInput.add(scrollInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);
    }

    private widget.ComboBox barisStatus(String label) {
        widget.Label jl = new widget.Label();
        jl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jl.setText(label);
        FormInput.add(jl);
        jl.setBounds(10, yBaris, 425, 23);

        widget.ComboBox cb = new widget.ComboBox();
        cb.setModel(new javax.swing.DefaultComboBoxModel(new String[]{"Tidak","Ya"}));
        FormInput.add(cb);
        cb.setBounds(440, yBaris, 80, 23);

        widget.TextBox tk = new widget.TextBox();
        tk.setDocument(new batasInput((int)50).getKata(tk));
        FormInput.add(tk);
        tk.setBounds(525, yBaris, 275, 23);

        cbStatus.add(cb);
        tbKet.add(tk);
        yBaris += 25;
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
            Valid.pindah(evt, EksklusiLab4, BtnBatal);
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

    private void MnTrombolisisActionPerformed(java.awt.event.ActionEvent evt) {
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
            RMChecklistTrombolisis dialog = new RMChecklistTrombolisis(new javax.swing.JFrame(), true);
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
    private widget.ComboBox EksklusiAnamnesis1;
    private widget.ComboBox EksklusiAnamnesis2;
    private widget.ComboBox EksklusiAnamnesis3;
    private widget.ComboBox EksklusiAnamnesis4;
    private widget.ComboBox EksklusiAnamnesis5;
    private widget.ComboBox EksklusiAnamnesis6;
    private widget.ComboBox EksklusiAnamnesis7;
    private widget.ComboBox EksklusiAnamnesis8;
    private widget.ComboBox EksklusiFisik1;
    private widget.ComboBox EksklusiFisik2;
    private widget.ComboBox EksklusiFisik3;
    private widget.ComboBox EksklusiFisik4;
    private widget.PanelBiasa FormInput;
    private widget.ComboBox EksklusiFisik5;
    private widget.ComboBox EksklusiLab1;
    private widget.ComboBox EksklusiLab2;
    private widget.ComboBox EksklusiLab3;
    private widget.ComboBox EksklusiLab4;
    private widget.ComboBox Inklusi1;
    private widget.ComboBox Inklusi2;
    private widget.ComboBox Inklusi3;
    private widget.ComboBox Inklusi4;
    private widget.ComboBox Inklusi5;
    private widget.ComboBox Jam;
    private widget.TextBox Jk;
    private widget.TextBox KdPetugas;
    private widget.Label LCount;
    private widget.ComboBox Menit;
    private widget.MenuItem MnTrombolisis;
    private widget.TextBox NIK;
    private widget.TextBox NmPetugas;
    private javax.swing.JPanel PanelInput;
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.Tanggal Tanggal;
    private widget.TextBox TanggalRegistrasi;
    private widget.TextBox TglLahir;
    private widget.Button btnPetugas;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel16;
    private widget.Label jLabel18;
    private widget.Label jLabel19;
    private widget.Label jLabel21;
    private widget.Label jLabel4;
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
                    "checklist_trombolisis.nip,petugas.nama,checklist_trombolisis.tanggal,"+
                    "checklist_trombolisis.inklusi1,checklist_trombolisis.keterangan_inklusi1,"+
                    "checklist_trombolisis.inklusi2,checklist_trombolisis.keterangan_inklusi2,"+
                    "checklist_trombolisis.inklusi3,checklist_trombolisis.keterangan_inklusi3,"+
                    "checklist_trombolisis.inklusi4,checklist_trombolisis.keterangan_inklusi4,"+
                    "checklist_trombolisis.inklusi5,checklist_trombolisis.keterangan_inklusi5,"+
                    "checklist_trombolisis.eksklusi_anamnesis1,checklist_trombolisis.keterangan_eksklusi_anamnesis1,"+
                    "checklist_trombolisis.eksklusi_anamnesis2,checklist_trombolisis.keterangan_eksklusi_anamnesis2,"+
                    "checklist_trombolisis.eksklusi_anamnesis3,checklist_trombolisis.keterangan_eksklusi_anamnesis3,"+
                    "checklist_trombolisis.eksklusi_anamnesis4,checklist_trombolisis.keterangan_eksklusi_anamnesis4,"+
                    "checklist_trombolisis.eksklusi_anamnesis5,checklist_trombolisis.keterangan_eksklusi_anamnesis5,"+
                    "checklist_trombolisis.eksklusi_anamnesis6,checklist_trombolisis.keterangan_eksklusi_anamnesis6,"+
                    "checklist_trombolisis.eksklusi_anamnesis7,checklist_trombolisis.keterangan_eksklusi_anamnesis7,"+
                    "checklist_trombolisis.eksklusi_anamnesis8,checklist_trombolisis.keterangan_eksklusi_anamnesis8,"+
                    "checklist_trombolisis.eksklusi_fisik1,checklist_trombolisis.keterangan_eksklusi_fisik1,"+
                    "checklist_trombolisis.eksklusi_fisik2,checklist_trombolisis.keterangan_eksklusi_fisik2,"+
                    "checklist_trombolisis.eksklusi_fisik3,checklist_trombolisis.keterangan_eksklusi_fisik3,"+
                    "checklist_trombolisis.eksklusi_fisik4,checklist_trombolisis.keterangan_eksklusi_fisik4,"+
                    "checklist_trombolisis.eksklusi_fisik5,checklist_trombolisis.keterangan_eksklusi_fisik5,"+
                    "checklist_trombolisis.eksklusi_lab1,checklist_trombolisis.keterangan_eksklusi_lab1,"+
                    "checklist_trombolisis.eksklusi_lab2,checklist_trombolisis.keterangan_eksklusi_lab2,"+
                    "checklist_trombolisis.eksklusi_lab3,checklist_trombolisis.keterangan_eksklusi_lab3,"+
                    "checklist_trombolisis.eksklusi_lab4,checklist_trombolisis.keterangan_eksklusi_lab4 "+
                    "from checklist_trombolisis inner join reg_periksa on checklist_trombolisis.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join petugas on checklist_trombolisis.nip=petugas.nip "+
                    "where checklist_trombolisis.tanggal between ? and ? ";
            if(!TCari.getText().trim().equals("")){
                sql=sql+"and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                        "checklist_trombolisis.nip like ? or petugas.nama like ?) ";
            }
            sql=sql+"order by checklist_trombolisis.tanggal";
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
                    Object[] row=new Object[52];
                    row[0]=rs.getString("no_rawat");
                    row[1]=rs.getString("no_rkm_medis");
                    row[2]=rs.getString("nm_pasien");
                    row[3]=rs.getDate("tgl_lahir");
                    row[4]=rs.getString("jk");
                    row[5]=rs.getString("nip");
                    row[6]=rs.getString("nama");
                    row[7]=rs.getString("tanggal");
                    for(int k=0;k<22;k++){
                        row[8+2*k]=rs.getString(KODE[k]);
                        row[9+2*k]=rs.getString("keterangan_"+KODE[k]);
                    }
                    tabMode.addRow(row);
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
        for(int k=0;k<cbStatus.size();k++){
            cbStatus.get(k).setSelectedIndex(0);
            tbKet.get(k).setText("");
        }
        Tanggal.setDate(new Date());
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
            for(int k=0;k<22;k++){
                Object st=tbObat.getValueAt(row,8+2*k);
                cbStatus.get(k).setSelectedItem(st==null || st.toString().trim().isEmpty() ? "Tidak" : st.toString());
                Object ket=tbObat.getValueAt(row,9+2*k);
                tbKet.get(k).setText(ket==null ? "" : ket.toString());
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
        BtnSimpan.setEnabled(akses.getchecklist_trombolisis());
        BtnHapus.setEnabled(akses.getchecklist_trombolisis());
        BtnEdit.setEnabled(akses.getchecklist_trombolisis());
        BtnPrint.setEnabled(akses.getchecklist_trombolisis());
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

    private String status(widget.ComboBox cb) {
        return cb.getSelectedItem()==null ? "Tidak" : cb.getSelectedItem().toString().trim();
    }

    private void simpan() {
        String[] v = new String[48];
        v[0]=TNoRw.getText();
        v[1]=Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem();
        v[2]=KdPetugas.getText();
        for(int k=0;k<22;k++){
            v[3+2*k]=status(cbStatus.get(k));
            v[4+2*k]=tbKet.get(k).getText();
        }
        v[47]=null;
        StringBuilder q=new StringBuilder();
        for(int k=0;k<48;k++){
            q.append(k==0 ? "?" : ",?");
        }
        if(Sequel.menyimpantf("checklist_trombolisis",q.toString(),"Data",48,v)==true){
            Object[] row=new Object[52];
            row[0]=TNoRw.getText();
            row[1]=TNoRM.getText();
            row[2]=TPasien.getText();
            row[3]=TglLahir.getText();
            row[4]=Jk.getText();
            row[5]=KdPetugas.getText();
            row[6]=NmPetugas.getText();
            row[7]=v[1];
            for(int k=0;k<22;k++){
                row[8+2*k]=v[3+2*k];
                row[9+2*k]=v[4+2*k];
            }
            tabMode.addRow(row);
            LCount.setText(""+tabMode.getRowCount());
            emptTeks();
        }
    }

    private void ganti() {
        int baris=tbObat.getSelectedRow();
        if(baris<0){
            return;
        }
        String[] v = new String[47];
        v[0]=Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem();
        v[1]=KdPetugas.getText();
        for(int k=0;k<22;k++){
            v[2+2*k]=status(cbStatus.get(k));
            v[3+2*k]=tbKet.get(k).getText();
        }
        v[46]=tbObat.getValueAt(baris,0).toString();
        boolean ok = Sequel.mengedittf("checklist_trombolisis","no_rawat=?","tanggal=?,nip=?,"+
                "inklusi1=?,keterangan_inklusi1=?,inklusi2=?,keterangan_inklusi2=?,inklusi3=?,keterangan_inklusi3=?,inklusi4=?,keterangan_inklusi4=?,inklusi5=?,keterangan_inklusi5=?,"+
                "eksklusi_anamnesis1=?,keterangan_eksklusi_anamnesis1=?,eksklusi_anamnesis2=?,keterangan_eksklusi_anamnesis2=?,eksklusi_anamnesis3=?,keterangan_eksklusi_anamnesis3=?,eksklusi_anamnesis4=?,keterangan_eksklusi_anamnesis4=?,"+
                "eksklusi_anamnesis5=?,keterangan_eksklusi_anamnesis5=?,eksklusi_anamnesis6=?,keterangan_eksklusi_anamnesis6=?,eksklusi_anamnesis7=?,keterangan_eksklusi_anamnesis7=?,eksklusi_anamnesis8=?,keterangan_eksklusi_anamnesis8=?,"+
                "eksklusi_fisik1=?,keterangan_eksklusi_fisik1=?,eksklusi_fisik2=?,keterangan_eksklusi_fisik2=?,eksklusi_fisik3=?,keterangan_eksklusi_fisik3=?,eksklusi_fisik4=?,keterangan_eksklusi_fisik4=?,eksklusi_fisik5=?,keterangan_eksklusi_fisik5=?,"+
                "eksklusi_lab1=?,keterangan_eksklusi_lab1=?,eksklusi_lab2=?,keterangan_eksklusi_lab2=?,eksklusi_lab3=?,keterangan_eksklusi_lab3=?,eksklusi_lab4=?,keterangan_eksklusi_lab4=?",47,v);
        if(ok){
            tbObat.setValueAt(TNoRw.getText(),baris,0);
            tbObat.setValueAt(TNoRM.getText(),baris,1);
            tbObat.setValueAt(TPasien.getText(),baris,2);
            tbObat.setValueAt(TglLahir.getText(),baris,3);
            tbObat.setValueAt(Jk.getText(),baris,4);
            tbObat.setValueAt(KdPetugas.getText(),baris,5);
            tbObat.setValueAt(NmPetugas.getText(),baris,6);
            tbObat.setValueAt(v[0],baris,7);
            for(int k=0;k<22;k++){
                tbObat.setValueAt(v[2+2*k],baris,8+2*k);
                tbObat.setValueAt(v[3+2*k],baris,9+2*k);
            }
            emptTeks();
        }
    }

    private void hapus() {
        int baris=tbObat.getSelectedRow();
        if(baris<0){
            return;
        }
        if(Sequel.queryu2tf("delete from checklist_trombolisis where no_rawat=?",1,new String[]{
            tbObat.getValueAt(baris,0).toString()
        })==true){
            tabMode.removeRow(baris);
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
        String tanggal = Valid.SetTgl(Tanggal.getSelectedItem() + "");
        File f = new File("TROMBOLISIS" + norw.replaceAll("/", "") + ".html");
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("<!doctype html>\n<html><head><meta charset=\"utf-8\"><title>CHECKLIST TROMBOLISIS</title><style>\n")
                    .append("@page{size:612pt 936pt;margin:0}\n")
                    .append("html,body{margin:0;padding:0}\n")
                    .append("*{-webkit-print-color-adjust:exact !important;print-color-adjust:exact !important;color-adjust:exact !important;}\n")
                    .append("svg.page{display:block;width:612pt;height:936pt;background:#fff;page-break-after:auto}\n")
                    .append(".fN{font-family:Calibri,\"Segoe UI\",sans-serif}\n")
                    .append(".fB{font-family:Calibri,\"Segoe UI\",sans-serif;font-weight:bold}\n")
                    .append(".fI{font-family:Calibri,\"Segoe UI\",sans-serif;font-style:italic}\n")
                    .append(".fA{font-family:\"Arial Black\",Arial,sans-serif}\n")
                    .append(".fM{font-family:Arial,sans-serif}\n")
                    .append(".fD{font-family:Arial,sans-serif;font-weight:bold}\n")
                    .append("text{white-space:pre}\n")
                    .append("</style></head><body>\n")
                    .append("<svg class=\"page\" viewBox=\"0 0 612 936\" xmlns=\"http://www.w3.org/2000/svg\">\n");

            gambarLembar(sb, TP1T, TP1V, TP1H, TP1R);

            sb.append("<image href=\"gambar/Logorsud.png\" x=\"28.9\" y=\"107.95\" width=\"38.45\" height=\"45.0\" preserveAspectRatio=\"none\"/>\n");
            sb.append(teksSvg(89.85f, 119.21f, 12f, "fD", "RSUD H. BADARUDDIN KASIM", false, false));
            sb.append(teksSvg(89.85f, 131.32f, 8f, "fM", "JL. Tanjung Baru, Desa Maburai, Murung Pudak", false, false));
            sb.append(teksSvg(89.85f, 141.90f, 8f, "fM", "05262021018", false, false));
            sb.append(teksSvg(89.85f, 152.48f, 8f, "fM", "Email: rsudhb.tanjung@gmail.com", false, false));

            sb.append(teksSvg(478.13f, 119.27f, 11f, "fN", norm, false, false));
            sb.append(teksSvg(478.13f, 134.72f, 11f, "fN", nama, false, false));
            sb.append(teksSvg(478.13f, 150.16f, 11f, "fN", tgllahir, false, false));
            sb.append(teksSvg(478.13f, 165.60f, 11f, "fN", nik, false, false));
            sb.append(teksSvg(478.13f, 184.24f, 11f, "fN", tanggal, false, false));

            float[][] posisi = new float[][]{
                {227.57f, 240.99f}, {241.49f, 254.92f}, {255.42f, 282.28f}, {282.78f, 309.63f}, {310.13f, 336.99f},
                {365.35f, 378.77f}, {379.27f, 392.70f}, {393.20f, 420.06f}, {420.56f, 447.41f}, {447.91f, 461.34f},
                {461.84f, 488.70f}, {489.20f, 502.63f}, {503.13f, 516.55f},
                {530.98f, 544.41f}, {544.91f, 558.34f}, {558.84f, 572.27f}, {572.77f, 586.19f}, {586.69f, 600.12f},
                {614.55f, 627.98f}, {628.48f, 655.33f}, {655.83f, 669.26f}, {669.76f, 683.19f}
            };
            for (int k = 0; k < 22; k++) {
                float b = posisi[k][0] + (posisi[k][1] - posisi[k][0]) / 2f + 4.18f;
                sb.append(teksSvg(408.675f, b, 11f, "fN", status(cbStatus.get(k)), true, false));
                String ket = tbKet.get(k).getText() == null ? "" : tbKet.get(k).getText();
                if (ket.length() > 55) {
                    ket = ket.substring(0, 55);
                }
                sb.append(teksSvg(437.0f, b, 9f, "fN", ket, false, false));
            }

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

    private static final String[] TP1T={
        "184.24|249.05|11.0|B|CHECKLIST TROMBOLISIS  ",
        "210.18|20.7|11.0|N|Checklist Trombolisis",
        "210.18|485.72|11.0|N|Keterangan",
        "224.11|20.7|11.0|N|Kriteria Inklusi",
        "238.04|38.7|11.0|N|1.","238.04|56.7|11.0|N|Usia 18 Tahun",
        "251.97|38.7|11.0|N|2.","251.97|56.7|11.0|N|Diagnosis Klinis stroke dengan defisit neurologi yang jelas",
        "265.9|38.7|11.0|N|3.","265.9|56.7|11.0|N|Onset dapat ditentukan dengan jelas, < 4,5 jam (AHA Guideline 2013 & ",
        "279.32|56.7|11.0|N|ESO 2009)","275.99|102.53|7.0|N|a.b ","279.32|112.91|11.0|N|atau < 6 jam (zhang, dkk)","275.99|224.64|7.0|N|c",
        "293.25|38.7|11.0|N|4.","293.25|56.7|11.0|N|Tidak ada bukti pendarahan intracranial dari CT Scan/MRI (lebih ",
        "306.68|56.7|11.0|N|dianjurkan CT Scan)",
        "320.61|38.7|11.0|N|5.","320.61|56.7|11.0|N|Pasien atau keluarga setuju dan telah menandatangani informed ",
        "334.04|56.7|11.0|N|consent",
        "347.96|20.7|11.0|N|Kriteria Ekslusi","361.89|20.7|11.0|N|Anamnesis",
        "375.82|38.7|11.0|N|1.","375.82|56.7|11.0|N|Pendarahan intracranial",
        "389.75|38.7|11.0|N|2.","389.75|56.7|11.0|N|Diagnosis arteriovenous malformation (AVM) atau aneurisma",
        "403.68|38.7|11.0|N|3.","403.68|56.7|11.0|N|Operasi bedah saraf, cedera kepala berat, riwayat stroke berat dalam 3 ",
        "417.1|56.7|11.0|N|bulan",
        "431.03|38.7|11.0|N|4.","431.03|56.7|11.0|N|Pendarahan saluran cerna atau pendarahan saluran kemih dalam 21 ",
        "444.46|56.7|11.0|N|hari",
        "458.39|38.7|11.0|N|5.","458.39|56.7|11.0|N|Operasi besar atau trauma berat dalam 14 hari",
        "472.32|38.7|11.0|N|6.","472.32|56.7|11.0|N|Fungsi arteri pada tempat yang tidak dapat dikompresi atau fungsi ",
        "485.74|56.7|11.0|N|lumbal dalam 7 hari sebelumnya",
        "499.67|38.7|11.0|N|7.","499.67|56.7|11.0|N|Gelaja pendarahan subarachnoid",
        "513.6|38.7|11.0|N|8.","513.6|56.7|11.0|N|Wanita hamil",
        "527.53|20.7|11.0|N|Pemeriksaan Fisik",
        "541.46|38.7|11.0|N|1.","541.46|56.7|11.0|N|Klinis mengalami perbaikan singkat atau gejala minor (NIHSS < 5)",
        "555.38|38.7|11.0|N|2.","555.38|56.7|11.0|N|TD sistolik > 185; atau Diastolik > 110",
        "569.31|38.7|11.0|N|3.","569.31|56.7|11.0|N|Pendarahan akut atau trauma akut (Contoh : Fraktur)",
        "583.24|38.7|11.0|N|4.","583.24|56.7|11.0|N|Kejang saat onset",
        "597.17|38.7|11.0|N|5.","597.17|56.7|11.0|N|Koma atau penurunan kesadaran berat",
        "611.1|20.7|11.0|N|Laboratorium",
        "625.02|38.7|11.0|N|1.","625.02|56.7|11.0|N|Pasien dengan riwayat minum obat antikoagulan memiliki INR > 1,7",
        "638.95|38.7|11.0|N|2.","638.95|56.7|11.0|N|Pasien mendapatkan heparin dalam 48 jam atau NOAC yang memiliki ",
        "652.38|56.7|11.0|N|peningkatan APTT",
        "666.31|38.7|11.0|N|3.","666.31|56.7|11.0|N|Trombosit > 100.000",
        "680.24|38.7|11.0|N|4.","680.24|56.7|11.0|N|GDS > 50 mg/dL atau >400 mg/dL",
        "719.61|15.3|11.0|N|NOTE : Seluruh kriteria inklusi harus positif dan seluruh kriteria eksklusi harus negatif",
        "119.27|373.5|11.0|N|No. RM ","119.27|463.13|11.0|N|:",
        "134.72|373.5|11.0|N|Nama","134.72|463.13|11.0|N|:",
        "150.16|373.5|11.0|N|Tgl. Lahir","150.16|463.13|11.0|N|:",
        "165.6|373.5|11.0|N|NIK","165.6|463.13|11.0|N|:"
    };

    private static final String[] TP1V={
        "15.30|199.71|683.19",
        "383.85|199.71|213.14","383.85|213.64|227.07","383.85|227.57|240.99","383.85|241.49|254.92",
        "383.85|255.42|282.28","383.85|282.78|309.63","383.85|310.13|336.99",
        "433.50|199.71|213.14","433.50|213.64|227.07","433.50|227.57|240.99","433.50|241.49|254.92",
        "433.50|255.42|282.28","433.50|282.78|309.63","433.50|310.13|336.99",
        "589.40|199.71|683.19",
        "383.85|351.42|364.85","383.85|365.35|378.77","383.85|379.27|392.70","383.85|393.20|420.06",
        "383.85|420.56|447.41","383.85|447.91|461.34","383.85|461.84|488.70","383.85|489.20|502.63",
        "383.85|503.13|516.55","383.85|517.05|530.48","383.85|530.98|544.41","383.85|544.91|558.34",
        "383.85|558.84|572.27","383.85|572.77|586.19","383.85|586.69|600.12","383.85|600.62|614.05",
        "383.85|614.55|627.98","383.85|628.48|655.33","383.85|655.83|669.26","383.85|669.76|683.19",
        "433.50|351.42|364.85","433.50|365.35|378.77","433.50|379.27|392.70","433.50|393.20|420.06",
        "433.50|420.56|447.41","433.50|447.91|461.34","433.50|461.84|488.70","433.50|489.20|502.63",
        "433.50|503.13|516.55","433.50|517.05|530.48","433.50|530.98|544.41","433.50|544.91|558.34",
        "433.50|558.84|572.27","433.50|572.77|586.19","433.50|586.69|600.12","433.50|600.62|614.05",
        "433.50|614.55|627.98","433.50|628.48|655.33","433.50|655.83|669.26","433.50|669.76|683.19"
    };

    private static final String[] TP1H={
        "199.46|15.05|589.65","213.39|15.55|589.15","227.32|15.55|589.15","241.24|15.55|589.15",
        "255.17|15.55|589.15","282.53|15.55|589.15","309.88|15.55|589.15","337.24|15.55|589.15",
        "351.17|15.55|589.15","365.10|15.55|589.15","379.02|15.55|589.15","392.95|15.55|589.15",
        "420.31|15.55|589.15","447.66|15.55|589.15","461.59|15.55|589.15","488.95|15.55|589.15",
        "502.88|15.55|589.15","516.80|15.55|589.15","530.73|15.55|589.15","544.66|15.55|589.15",
        "558.59|15.55|589.15","572.52|15.55|589.15","586.44|15.55|589.15","600.37|15.55|589.15",
        "614.30|15.55|589.15","628.23|15.55|589.15","655.58|15.55|589.15","669.51|15.55|589.15",
        "683.44|15.05|589.65"
    };

    private static final String[] TP1R={
        "384.10|351.42|433.25|364.85|B","433.75|351.42|589.15|364.85|B",
        "384.10|517.05|433.25|530.48|B","433.75|517.05|589.15|530.48|B",
        "384.10|600.62|433.25|614.05|B","433.75|600.62|589.15|614.05|B"
    };
}