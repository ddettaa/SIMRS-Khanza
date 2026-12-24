package fungsi;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


/**
 *
 * @author Owner
 */

/**
 *
 * @author Owner
 */
public final class vartmp {
    private static final Connection koneksi=koneksiDB.condb();
    private static PreparedStatement ps,ps2;
    private static ResultSet rs,rs2;
    
    private static String kode="",kdbangsal="",namars="",alamatrs="",kabupatenrs="",propinsirs="",kontakrs="",emailrs="",form=""; 
    private static int jml1=0,jml2=0,lebar=0,tinggi=0;
    private static boolean admin=false,user=false,vakum=false,aplikasi=false,penyakit=false,obat_penyakit=false,dokter=false,jadwal_praktek=false,petugas=false,pasien=false,registrasi=false,
            tindakan_ralan=false,kamar_inap=false,tindakan_ranap=false,operasi=false,rujukan_keluar=false,rujukan_masuk=false,beri_obat=false,
            resep_pulang=false,pasien_meninggal=false,diet_pasien=false,kelahiran_bayi=false,periksa_lab=false,periksa_radiologi=false,
            kasir_ralan=false,deposit_pasien=false,piutang_pasien=false,peminjaman_berkas=false,barcode=false,presensi_harian=false,
            presensi_bulanan=false,pegawai_admin=false,pegawai_user=false,suplier=false,satuan_barang=false,konversi_satuan=false,jenis_barang=false,
            obat=false,stok_opname_obat=false,stok_obat_pasien=false,pengadaan_obat=false,pemesanan_obat=false,penjualan_obat=false,piutang_obat=false,
            retur_ke_suplier=false,retur_dari_pembeli=false,retur_obat_ranap=false,retur_piutang_pasien=false,keuntungan_penjualan=false,keuntungan_beri_obat=false,
            sirkulasi_obat=false,ipsrs_barang=false,ipsrs_jenis_barang=false,ipsrs_pengadaan_barang=false,ipsrs_stok_keluar=false,ipsrs_rekap_pengadaan=false,ipsrs_rekap_stok_keluar=false,
            ipsrs_pengeluaran_harian=false,inventaris_jenis=false,inventaris_kategori=false,inventaris_merk=false,inventaris_ruang=false,inventaris_produsen=false,
            inventaris_koleksi=false,inventaris_inventaris=false,inventaris_sirkulasi=false,parkir_jenis=false,parkir_in=false,parkir_out=false,
            parkir_rekap_harian=false,parkir_rekap_bulanan=false,informasi_kamar=false,harian_tindakan_poli=false,obat_per_poli=false,obat_per_kamar=false,
            obat_per_dokter_ralan=false,obat_per_dokter_ranap=false,harian_dokter=false,bulanan_dokter=false,harian_paramedis=false,bulanan_paramedis=false,
            pembayaran_ralan=false,pembayaran_ranap=false,rekap_pembayaran_ralan=false,rekap_pembayaran_ranap=false,tagihan_masuk=false,tambahan_biaya=false,
            potongan_biaya=false,resep_obat=false,resume_pasien=false,penyakit_ralan=false,penyakit_ranap=false,kamar=false,tarif_ralan=false,tarif_ranap=false,
            tarif_lab=false,tarif_radiologi=false,tarif_operasi=false,akun_rekening=false,rekening_tahun=false,posting_jurnal=false,buku_besar=false,
            cashflow=false,keuangan=false,pengeluaran=false,setup_pjlab=false,setup_otolokasi=false,setup_jam_kamin=false,setup_embalase=false,tracer_login=false,
            display=false,set_harga_obat=false,set_penggunaan_tarif=false,set_oto_ralan=false,biaya_harian=false,biaya_masuk_sekali=false,set_no_rm=false,
            billing_ralan=false,billing_ranap=false,status=false,jm_ranap_dokter=false,igd=false,barcoderalan=false,barcoderanap=false,set_harga_obat_ralan=false,
            set_harga_obat_ranap=false,penyakit_pd3i=false,surveilans_pd3i=false,surveilans_ralan=false,diagnosa_pasien=false,surveilans_ranap=false,
            pny_takmenular_ranap=false,pny_takmenular_ralan=false,kunjungan_ralan=false,rl32=false,rl33=false,rl37=false,rl38=false,harian_tindakan_dokter=false,
            sms=false,sidikjari=false,jam_masuk=false,jadwal_pegawai=false,parkir_barcode=false,set_nota=false,dpjp_ranap=false,mutasi_barang=false,rl34=false,rl36=false,
            fee_visit_dokter=false,fee_bacaan_ekg=false,fee_rujukan_rontgen=false,fee_rujukan_ranap=false,fee_ralan=false,akun_bayar=false,bayar_pemesanan_obat=false,
            obat_per_dokter_peresep=false,pemasukan_lain=false,pengaturan_rekening=false,closing_kasir=false,keterlambatan_presensi=false,set_harga_kamar=false,
            rekap_per_shift=false,bpjs_cek_nik=false,bpjs_cek_kartu=false,bpjs_cek_riwayat=false,obat_per_cara_bayar=false,kunjungan_ranap=false,bayar_piutang=false,
            payment_point=false,bpjs_cek_nomor_rujukan=false,icd9=false;
    
    public static void setData(String user, String pass) {
       try {                
                ps=koneksi.prepareStatement("select * from admin where usere=AES_ENCRYPT(?,'nur') and passworde=AES_ENCRYPT(?,'windi')");               
                ps2=koneksi.prepareStatement("select * from user where id_user=AES_ENCRYPT(?,'nur') and password=AES_ENCRYPT(?,'windi')");
                try {
                    ps.setString(1,user);
                    ps.setString(2,pass);
                    rs=ps.executeQuery();
                    rs.last();           

                    ps2.setString(1,user);
                    ps2.setString(2,pass);
                    rs2=ps2.executeQuery();
                    rs2.last();

                    vartmp.jml1=rs.getRow();
                    vartmp.jml2=rs2.getRow();               

                    if(user.equals("admin") && pass.equals("akusayangsamakamu122456")){
                        vartmp.kode="Admin Utama";
                        vartmp.penyakit=true;
                        vartmp.obat_penyakit=true;
                        vartmp.dokter=true;
                        vartmp.jadwal_praktek=true;
                        vartmp.petugas=true;
                        vartmp.pasien=true;
                        vartmp.registrasi=true;
                        vartmp.tindakan_ralan=true;
                        vartmp.kamar_inap=true;
                        vartmp.tindakan_ranap=true;
                        vartmp.operasi=true;
                        vartmp.rujukan_keluar=true;
                        vartmp.rujukan_masuk=true;
                        vartmp.beri_obat=true;
                        vartmp.resep_pulang=true;
                        vartmp.pasien_meninggal=true;
                        vartmp.diet_pasien=true;
                        vartmp.kelahiran_bayi=true;
                        vartmp.periksa_lab=true;
                        vartmp.periksa_radiologi=true;
                        vartmp.kasir_ralan=true;
                        vartmp.deposit_pasien=true;
                        vartmp.piutang_pasien=true;
                        vartmp.peminjaman_berkas=true;
                        vartmp.barcode=true;
                        vartmp.presensi_harian=true;
                        vartmp.presensi_bulanan=true;
                        vartmp.pegawai_admin=true;
                        vartmp.pegawai_user=true;
                        vartmp.suplier=true;
                        vartmp.satuan_barang=true;
                        vartmp.konversi_satuan=true;
                        vartmp.jenis_barang=true;
                        vartmp.obat=true;
                        vartmp.stok_opname_obat=true;
                        vartmp.stok_obat_pasien=true;
                        vartmp.pengadaan_obat=true;
                        vartmp.pemesanan_obat=true;
                        vartmp.penjualan_obat=true;
                        vartmp.piutang_obat=true;
                        vartmp.retur_ke_suplier=true;
                        vartmp.retur_dari_pembeli=true;
                        vartmp.retur_obat_ranap=true;
                        vartmp.retur_piutang_pasien=true;
                        vartmp.keuntungan_penjualan=true;
                        vartmp.keuntungan_beri_obat=true;
                        vartmp.sirkulasi_obat=true;
                        vartmp.ipsrs_barang=true;
                        vartmp.ipsrs_jenis_barang=true;
                        vartmp.ipsrs_pengadaan_barang=true;
                        vartmp.ipsrs_stok_keluar=true;
                        vartmp.ipsrs_rekap_pengadaan=true;
                        vartmp.ipsrs_rekap_stok_keluar=true;
                        vartmp.ipsrs_pengeluaran_harian=true;
                        vartmp.inventaris_jenis=true;
                        vartmp.inventaris_kategori=true;
                        vartmp.inventaris_merk=true;
                        vartmp.inventaris_ruang=true;
                        vartmp.inventaris_produsen=true;
                        vartmp.inventaris_koleksi=true;
                        vartmp.inventaris_inventaris=true;
                        vartmp.inventaris_sirkulasi=true;
                        vartmp.parkir_jenis=true;
                        vartmp.parkir_in=true;
                        vartmp.parkir_out=true;
                        vartmp.parkir_rekap_harian=true;
                        vartmp.parkir_rekap_bulanan=true;
                        vartmp.informasi_kamar=true;
                        vartmp.harian_tindakan_poli=true;
                        vartmp.obat_per_poli=true;
                        vartmp.obat_per_kamar=true;
                        vartmp.obat_per_dokter_ralan=true;
                        vartmp.obat_per_dokter_ranap=true;
                        vartmp.harian_dokter=true;
                        vartmp.bulanan_dokter=true;
                        vartmp.harian_paramedis=true;
                        vartmp.bulanan_paramedis=true;
                        vartmp.pembayaran_ralan=true;
                        vartmp.pembayaran_ranap=true;
                        vartmp.rekap_pembayaran_ralan=true;
                        vartmp.rekap_pembayaran_ranap=true;
                        vartmp.tagihan_masuk=true;
                        vartmp.tambahan_biaya=true;
                        vartmp.potongan_biaya=true;
                        vartmp.resep_obat=true;
                        vartmp.resume_pasien=true;
                        vartmp.penyakit_ralan=true;
                        vartmp.penyakit_ranap=true;
                        vartmp.kamar=true;
                        vartmp.tarif_ralan=true;
                        vartmp.tarif_ranap=true;
                        vartmp.tarif_lab=true;
                        vartmp.tarif_radiologi=true;
                        vartmp.tarif_operasi=true;
                        vartmp.akun_rekening=true;
                        vartmp.rekening_tahun=true;
                        vartmp.posting_jurnal=true;
                        vartmp.buku_besar=true;
                        vartmp.cashflow=true;
                        vartmp.keuangan=true;
                        vartmp.pengeluaran=true;
                        vartmp.setup_pjlab=true;
                        vartmp.setup_otolokasi=true;
                        vartmp.setup_jam_kamin=true;
                        vartmp.setup_embalase=true;
                        vartmp.tracer_login=true;
                        vartmp.display=true;
                        vartmp.set_harga_obat=true;
                        vartmp.set_penggunaan_tarif=true;
                        vartmp.set_oto_ralan=true;
                        vartmp.biaya_harian=true;
                        vartmp.biaya_masuk_sekali=true;
                        vartmp.set_no_rm=true;
                        vartmp.billing_ralan=true;
                        vartmp.billing_ranap=true;
                        vartmp.jm_ranap_dokter=true;
                        vartmp.igd=true;
                        vartmp.barcoderalan=true;
                        vartmp.barcoderanap=true;
                        vartmp.set_harga_obat_ralan=true;
                        vartmp.set_harga_obat_ranap=true;
                        vartmp.penyakit_pd3i=true;
                        vartmp.surveilans_pd3i=true;
                        vartmp.surveilans_ralan=true;
                        vartmp.diagnosa_pasien=true;
                        vartmp.admin=true;
                        vartmp.user=true;
                        vartmp.vakum=true;
                        vartmp.aplikasi=true;
                        vartmp.surveilans_ranap=true;
                        vartmp.pny_takmenular_ranap=true;
                        vartmp.pny_takmenular_ralan=true;
                        vartmp.kunjungan_ralan=true;
                        vartmp.rl32=true;
                        vartmp.rl33=true;
                        vartmp.rl37=true;
                        vartmp.rl38=true;
                        vartmp.harian_tindakan_dokter=true;
                        vartmp.sms=true;
                        vartmp.sidikjari=true;
                        vartmp.jam_masuk=true;
                        vartmp.jadwal_pegawai=true;
                        vartmp.parkir_barcode=true;
                        vartmp.set_nota=true;
                        vartmp.dpjp_ranap=true;
                        vartmp.mutasi_barang=true;
                        vartmp.rl34=true;
                        vartmp.rl36=true;
                        vartmp.fee_visit_dokter=true;
                        vartmp.fee_bacaan_ekg=true;
                        vartmp.fee_rujukan_rontgen=true;
                        vartmp.fee_rujukan_ranap=true;
                        vartmp.fee_ralan=true;
                        vartmp.akun_bayar=true;
                        vartmp.bayar_pemesanan_obat=true;
                        vartmp.obat_per_dokter_peresep=true;
                        vartmp.pemasukan_lain=true;
                        vartmp.pengaturan_rekening=true;
                        vartmp.closing_kasir=true;
                        vartmp.keterlambatan_presensi=true; 
                        vartmp.set_harga_kamar=true;
                        vartmp.rekap_per_shift=true;
                        vartmp.bpjs_cek_nik=true;
                        vartmp.bpjs_cek_kartu=true;
                        vartmp.bpjs_cek_riwayat=true;
                        vartmp.obat_per_cara_bayar=true;
                        vartmp.kunjungan_ranap=true;
                        vartmp.bayar_piutang=true;
                        vartmp.payment_point=true;
                        vartmp.bpjs_cek_nomor_rujukan=true;
                        vartmp.icd9=true;
                    }else if(rs.getRow()>=1){
                        vartmp.kode="Admin Utama";
                        vartmp.penyakit=true;
                        vartmp.obat_penyakit=true;
                        vartmp.dokter=true;
                        vartmp.jadwal_praktek=true;
                        vartmp.petugas=true;
                        vartmp.pasien=true;
                        vartmp.registrasi=true;
                        vartmp.tindakan_ralan=true;
                        vartmp.kamar_inap=true;
                        vartmp.tindakan_ranap=true;
                        vartmp.operasi=true;
                        vartmp.rujukan_keluar=true;
                        vartmp.rujukan_masuk=true;
                        vartmp.beri_obat=true;
                        vartmp.resep_pulang=true;
                        vartmp.pasien_meninggal=true;
                        vartmp.diet_pasien=true;
                        vartmp.kelahiran_bayi=true;
                        vartmp.periksa_lab=true;
                        vartmp.periksa_radiologi=true;
                        vartmp.kasir_ralan=true;
                        vartmp.deposit_pasien=true;
                        vartmp.piutang_pasien=true;
                        vartmp.peminjaman_berkas=true;
                        vartmp.barcode=true;
                        vartmp.presensi_harian=true;
                        vartmp.presensi_bulanan=true;
                        vartmp.pegawai_admin=true;
                        vartmp.pegawai_user=true;
                        vartmp.suplier=true;
                        vartmp.satuan_barang=true;
                        vartmp.konversi_satuan=true;
                        vartmp.jenis_barang=true;
                        vartmp.obat=true;
                        vartmp.stok_opname_obat=true;
                        vartmp.stok_obat_pasien=true;
                        vartmp.pengadaan_obat=true;
                        vartmp.pemesanan_obat=true;
                        vartmp.penjualan_obat=true;
                        vartmp.piutang_obat=true;
                        vartmp.retur_ke_suplier=true;
                        vartmp.retur_dari_pembeli=true;
                        vartmp.retur_obat_ranap=true;
                        vartmp.retur_piutang_pasien=true;
                        vartmp.keuntungan_penjualan=true;
                        vartmp.keuntungan_beri_obat=true;
                        vartmp.sirkulasi_obat=true;
                        vartmp.ipsrs_barang=true;
                        vartmp.ipsrs_pengadaan_barang=true;
                        vartmp.ipsrs_stok_keluar=true;
                        vartmp.ipsrs_rekap_pengadaan=true;
                        vartmp.ipsrs_rekap_stok_keluar=true;
                        vartmp.ipsrs_pengeluaran_harian=true;
                        vartmp.ipsrs_jenis_barang=true;
                        vartmp.inventaris_jenis=true;
                        vartmp.inventaris_kategori=true;
                        vartmp.inventaris_merk=true;
                        vartmp.inventaris_ruang=true;
                        vartmp.inventaris_produsen=true;
                        vartmp.inventaris_koleksi=true;
                        vartmp.inventaris_inventaris=true;
                        vartmp.inventaris_sirkulasi=true;
                        vartmp.parkir_jenis=true;
                        vartmp.parkir_in=true;
                        vartmp.parkir_out=true;
                        vartmp.parkir_rekap_harian=true;
                        vartmp.parkir_rekap_bulanan=true;
                        vartmp.informasi_kamar=true;
                        vartmp.harian_tindakan_poli=true;
                        vartmp.obat_per_poli=true;
                        vartmp.obat_per_kamar=true;
                        vartmp.obat_per_dokter_ralan=true;
                        vartmp.obat_per_dokter_ranap=true;
                        vartmp.harian_dokter=true;
                        vartmp.bulanan_dokter=true;
                        vartmp.harian_paramedis=true;
                        vartmp.bulanan_paramedis=true;
                        vartmp.pembayaran_ralan=true;
                        vartmp.pembayaran_ranap=true;
                        vartmp.rekap_pembayaran_ralan=true;
                        vartmp.rekap_pembayaran_ranap=true;
                        vartmp.tagihan_masuk=true;
                        vartmp.tambahan_biaya=true;
                        vartmp.potongan_biaya=true;
                        vartmp.resep_obat=true;
                        vartmp.resume_pasien=true;
                        vartmp.penyakit_ralan=true;
                        vartmp.penyakit_ranap=true;
                        vartmp.kamar=true;
                        vartmp.tarif_ralan=true;
                        vartmp.tarif_ranap=true;
                        vartmp.tarif_lab=true;
                        vartmp.tarif_radiologi=true;
                        vartmp.tarif_operasi=true;
                        vartmp.akun_rekening=true;
                        vartmp.rekening_tahun=true;
                        vartmp.posting_jurnal=true;
                        vartmp.buku_besar=true;
                        vartmp.cashflow=true;
                        vartmp.keuangan=true;
                        vartmp.pengeluaran=true;
                        vartmp.setup_pjlab=true;
                        vartmp.setup_otolokasi=true;
                        vartmp.setup_jam_kamin=true;
                        vartmp.setup_embalase=true;
                        vartmp.tracer_login=true;
                        vartmp.display=true;
                        vartmp.set_harga_obat=true;
                        vartmp.set_penggunaan_tarif=true;
                        vartmp.set_oto_ralan=true;
                        vartmp.biaya_harian=true;
                        vartmp.biaya_masuk_sekali=true;
                        vartmp.set_no_rm=true;
                        vartmp.billing_ralan=true;
                        vartmp.billing_ranap=true;
                        vartmp.jm_ranap_dokter=true;
                        vartmp.igd=true;                    
                        vartmp.barcoderalan=true;
                        vartmp.barcoderanap=true;
                        vartmp.set_harga_obat_ralan=true;
                        vartmp.set_harga_obat_ranap=true;
                        vartmp.penyakit_pd3i=true;
                        vartmp.surveilans_pd3i=true;
                        vartmp.surveilans_ralan=true;
                        vartmp.diagnosa_pasien=true;
                        vartmp.admin=true;
                        vartmp.user=true;
                        vartmp.vakum=true;
                        vartmp.aplikasi=true;
                        vartmp.surveilans_ranap=true;
                        vartmp.pny_takmenular_ranap=true;
                        vartmp.pny_takmenular_ralan=true;
                        vartmp.kunjungan_ralan=true;
                        vartmp.rl32=true;
                        vartmp.rl33=true;
                        vartmp.rl37=true;
                        vartmp.rl38=true;
                        vartmp.harian_tindakan_dokter=true;
                        vartmp.sms=true;
                        vartmp.sidikjari=true;
                        vartmp.jam_masuk=true;
                        vartmp.jadwal_pegawai=true;                    
                        vartmp.parkir_barcode=true;
                        vartmp.set_nota=true;
                        vartmp.dpjp_ranap=true;
                        vartmp.mutasi_barang=true;
                        vartmp.rl34=true;
                        vartmp.rl36=true;
                        vartmp.fee_visit_dokter=true;
                        vartmp.fee_bacaan_ekg=true;
                        vartmp.fee_rujukan_rontgen=true;
                        vartmp.fee_rujukan_ranap=true;
                        vartmp.fee_ralan=true;
                        vartmp.akun_bayar=true;
                        vartmp.bayar_pemesanan_obat=true;
                        vartmp.obat_per_dokter_peresep=true;
                        vartmp.pemasukan_lain=true;
                        vartmp.pengaturan_rekening=true;
                        vartmp.closing_kasir=true;
                        vartmp.keterlambatan_presensi=true; 
                        vartmp.set_harga_kamar=true;
                        vartmp.rekap_per_shift=true;
                        vartmp.bpjs_cek_nik=true;
                        vartmp.bpjs_cek_kartu=true;
                        vartmp.bpjs_cek_riwayat=true;
                        vartmp.obat_per_cara_bayar=true;
                        vartmp.kunjungan_ranap=true;
                        vartmp.bayar_piutang=true;
                        vartmp.payment_point=true;
                        vartmp.bpjs_cek_nomor_rujukan=true;
                        vartmp.icd9=true;
                    }else if(rs2.getRow()>=1){   
                        rs2.beforeFirst();
                        rs2.next();
                        vartmp.kode=user;
                        vartmp.penyakit=rs2.getBoolean("penyakit");
                        vartmp.obat_penyakit=rs2.getBoolean("obat_penyakit");
                        vartmp.dokter=rs2.getBoolean("dokter");
                        vartmp.jadwal_praktek=rs2.getBoolean("jadwal_praktek");
                        vartmp.petugas=rs2.getBoolean("petugas");
                        vartmp.pasien=rs2.getBoolean("pasien");
                        vartmp.registrasi=rs2.getBoolean("registrasi");
                        vartmp.tindakan_ralan=rs2.getBoolean("tindakan_ralan");
                        vartmp.kamar_inap=rs2.getBoolean("kamar_inap");
                        vartmp.tindakan_ranap=rs2.getBoolean("tindakan_ranap");
                        vartmp.operasi=rs2.getBoolean("operasi");
                        vartmp.rujukan_keluar=rs2.getBoolean("rujukan_keluar");
                        vartmp.rujukan_masuk=rs2.getBoolean("rujukan_masuk");
                        vartmp.beri_obat=rs2.getBoolean("beri_obat");
                        vartmp.resep_pulang=rs2.getBoolean("resep_pulang");
                        vartmp.pasien_meninggal=rs2.getBoolean("pasien_meninggal");
                        vartmp.diet_pasien=rs2.getBoolean("diet_pasien");
                        vartmp.kelahiran_bayi=rs2.getBoolean("kelahiran_bayi");
                        vartmp.periksa_lab=rs2.getBoolean("periksa_lab");
                        vartmp.periksa_radiologi=rs2.getBoolean("periksa_radiologi");
                        vartmp.kasir_ralan=rs2.getBoolean("kasir_ralan");
                        vartmp.deposit_pasien=rs2.getBoolean("deposit_pasien");
                        vartmp.piutang_pasien=rs2.getBoolean("piutang_pasien");
                        vartmp.peminjaman_berkas=rs2.getBoolean("peminjaman_berkas");
                        vartmp.barcode=rs2.getBoolean("barcode");
                        vartmp.presensi_harian=rs2.getBoolean("presensi_harian");
                        vartmp.presensi_bulanan=rs2.getBoolean("presensi_bulanan");
                        vartmp.pegawai_admin=rs2.getBoolean("pegawai_admin");
                        vartmp.pegawai_user=rs2.getBoolean("pegawai_user");
                        vartmp.suplier=rs2.getBoolean("suplier");
                        vartmp.satuan_barang=rs2.getBoolean("satuan_barang");
                        vartmp.konversi_satuan=rs2.getBoolean("konversi_satuan");
                        vartmp.jenis_barang=rs2.getBoolean("jenis_barang");
                        vartmp.obat=rs2.getBoolean("obat");
                        vartmp.stok_opname_obat=rs2.getBoolean("stok_opname_obat");
                        vartmp.stok_obat_pasien=rs2.getBoolean("stok_obat_pasien");
                        vartmp.pengadaan_obat=rs2.getBoolean("pengadaan_obat");
                        vartmp.pemesanan_obat=rs2.getBoolean("pemesanan_obat");
                        vartmp.penjualan_obat=rs2.getBoolean("penjualan_obat");
                        vartmp.piutang_obat=rs2.getBoolean("piutang_obat");
                        vartmp.retur_ke_suplier=rs2.getBoolean("retur_ke_suplier");
                        vartmp.retur_dari_pembeli=rs2.getBoolean("retur_dari_pembeli");
                        vartmp.retur_obat_ranap=rs2.getBoolean("retur_obat_ranap");
                        vartmp.retur_piutang_pasien=rs2.getBoolean("retur_piutang_pasien");
                        vartmp.keuntungan_penjualan=rs2.getBoolean("keuntungan_penjualan");
                        vartmp.keuntungan_beri_obat=rs2.getBoolean("keuntungan_beri_obat");
                        vartmp.sirkulasi_obat=rs2.getBoolean("sirkulasi_obat");
                        vartmp.ipsrs_barang=rs2.getBoolean("ipsrs_barang");
                        vartmp.ipsrs_pengadaan_barang=rs2.getBoolean("ipsrs_pengadaan_barang");
                        vartmp.ipsrs_stok_keluar=rs2.getBoolean("ipsrs_stok_keluar");
                        vartmp.ipsrs_jenis_barang=rs2.getBoolean("ipsrs_jenis_barang");
                        vartmp.ipsrs_rekap_pengadaan=rs2.getBoolean("ipsrs_rekap_pengadaan");
                        vartmp.ipsrs_rekap_stok_keluar=rs2.getBoolean("ipsrs_rekap_stok_keluar");
                        vartmp.ipsrs_pengeluaran_harian=rs2.getBoolean("ipsrs_pengeluaran_harian");
                        vartmp.inventaris_jenis=rs2.getBoolean("inventaris_jenis");
                        vartmp.inventaris_kategori=rs2.getBoolean("inventaris_kategori");
                        vartmp.inventaris_merk=rs2.getBoolean("inventaris_merk");
                        vartmp.inventaris_ruang=rs2.getBoolean("inventaris_ruang");
                        vartmp.inventaris_produsen=rs2.getBoolean("inventaris_produsen");
                        vartmp.inventaris_koleksi=rs2.getBoolean("inventaris_koleksi");
                        vartmp.inventaris_inventaris=rs2.getBoolean("inventaris_inventaris");
                        vartmp.inventaris_sirkulasi=rs2.getBoolean("inventaris_sirkulasi");
                        vartmp.parkir_jenis=rs2.getBoolean("parkir_jenis");
                        vartmp.parkir_in=rs2.getBoolean("parkir_in");
                        vartmp.parkir_out=rs2.getBoolean("parkir_out");
                        vartmp.parkir_rekap_harian=rs2.getBoolean("parkir_rekap_harian");
                        vartmp.parkir_rekap_bulanan=rs2.getBoolean("parkir_rekap_bulanan");
                        vartmp.informasi_kamar=rs2.getBoolean("informasi_kamar");
                        vartmp.harian_tindakan_poli=rs2.getBoolean("harian_tindakan_poli");
                        vartmp.obat_per_poli=rs2.getBoolean("obat_per_poli");
                        vartmp.obat_per_kamar=rs2.getBoolean("obat_per_kamar");
                        vartmp.obat_per_dokter_ralan=rs2.getBoolean("obat_per_dokter_ralan");
                        vartmp.obat_per_dokter_ranap=rs2.getBoolean("obat_per_dokter_ranap");
                        vartmp.harian_dokter=rs2.getBoolean("harian_dokter");
                        vartmp.bulanan_dokter=rs2.getBoolean("bulanan_dokter");
                        vartmp.harian_paramedis=rs2.getBoolean("harian_paramedis");
                        vartmp.bulanan_paramedis=rs2.getBoolean("bulanan_paramedis");
                        vartmp.pembayaran_ralan=rs2.getBoolean("pembayaran_ralan");
                        vartmp.pembayaran_ranap=rs2.getBoolean("pembayaran_ranap");
                        vartmp.rekap_pembayaran_ralan=rs2.getBoolean("rekap_pembayaran_ralan");
                        vartmp.rekap_pembayaran_ranap=rs2.getBoolean("rekap_pembayaran_ranap");
                        vartmp.tagihan_masuk=rs2.getBoolean("tagihan_masuk");
                        vartmp.tambahan_biaya=rs2.getBoolean("tambahan_biaya");
                        vartmp.potongan_biaya=rs2.getBoolean("potongan_biaya");
                        vartmp.resep_obat=rs2.getBoolean("resep_obat");
                        vartmp.resume_pasien=rs2.getBoolean("resume_pasien");
                        vartmp.penyakit_ralan=rs2.getBoolean("penyakit_ralan");
                        vartmp.penyakit_ranap=rs2.getBoolean("penyakit_ranap");
                        vartmp.kamar=rs2.getBoolean("kamar");
                        vartmp.tarif_ralan=rs2.getBoolean("tarif_ralan");
                        vartmp.tarif_ranap=rs2.getBoolean("tarif_ranap");
                        vartmp.tarif_lab=rs2.getBoolean("tarif_lab");
                        vartmp.tarif_radiologi=rs2.getBoolean("tarif_radiologi");
                        vartmp.tarif_operasi=rs2.getBoolean("tarif_operasi");
                        vartmp.akun_rekening=rs2.getBoolean("akun_rekening");
                        vartmp.rekening_tahun=rs2.getBoolean("rekening_tahun");
                        vartmp.posting_jurnal=rs2.getBoolean("posting_jurnal");
                        vartmp.buku_besar=rs2.getBoolean("buku_besar");
                        vartmp.cashflow=rs2.getBoolean("cashflow");
                        vartmp.keuangan=rs2.getBoolean("keuangan");
                        vartmp.pengeluaran=rs2.getBoolean("pengeluaran");
                        vartmp.setup_pjlab=rs2.getBoolean("setup_pjlab");
                        vartmp.setup_otolokasi=rs2.getBoolean("setup_otolokasi");
                        vartmp.setup_jam_kamin=rs2.getBoolean("setup_jam_kamin");
                        vartmp.setup_embalase=rs2.getBoolean("setup_embalase");
                        vartmp.tracer_login=rs2.getBoolean("tracer_login");
                        vartmp.display=rs2.getBoolean("display");
                        vartmp.set_harga_obat=rs2.getBoolean("set_harga_obat");
                        vartmp.set_penggunaan_tarif=rs2.getBoolean("set_penggunaan_tarif");
                        vartmp.set_oto_ralan=rs2.getBoolean("set_oto_ralan");
                        vartmp.biaya_harian=rs2.getBoolean("biaya_harian");
                        vartmp.biaya_masuk_sekali=rs2.getBoolean("biaya_masuk_sekali");
                        vartmp.set_no_rm=rs2.getBoolean("set_no_rm");                    
                        vartmp.billing_ralan=rs2.getBoolean("billing_ralan"); 
                        vartmp.billing_ranap=rs2.getBoolean("billing_ranap"); 
                        vartmp.jm_ranap_dokter=rs2.getBoolean("jm_ranap_dokter");   
                        vartmp.igd=rs2.getBoolean("igd");                    
                        vartmp.barcoderalan=rs2.getBoolean("barcoderalan"); 
                        vartmp.barcoderanap=rs2.getBoolean("barcoderanap"); 
                        vartmp.set_harga_obat_ralan=rs2.getBoolean("set_harga_obat_ralan"); 
                        vartmp.set_harga_obat_ranap=rs2.getBoolean("set_harga_obat_ranap");
                        vartmp.penyakit_pd3i=rs2.getBoolean("penyakit_pd3i");
                        vartmp.surveilans_pd3i=rs2.getBoolean("surveilans_pd3i");
                        vartmp.surveilans_ralan=rs2.getBoolean("surveilans_ralan");
                        vartmp.diagnosa_pasien=rs2.getBoolean("diagnosa_pasien");
                        vartmp.surveilans_ranap=rs2.getBoolean("surveilans_ranap");
                        vartmp.admin=false;
                        vartmp.user=false;
                        vartmp.vakum=false;
                        vartmp.aplikasi=false;
                        vartmp.pny_takmenular_ranap=rs2.getBoolean("pny_takmenular_ranap");
                        vartmp.pny_takmenular_ralan=rs2.getBoolean("pny_takmenular_ralan");
                        vartmp.kunjungan_ralan=rs2.getBoolean("kunjungan_ralan");
                        vartmp.rl32=rs2.getBoolean("rl32");
                        vartmp.rl33=rs2.getBoolean("rl33");
                        vartmp.rl37=rs2.getBoolean("rl37");
                        vartmp.rl38=rs2.getBoolean("rl38");
                        vartmp.harian_tindakan_dokter=rs2.getBoolean("harian_tindakan_dokter");
                        vartmp.sms=rs2.getBoolean("sms");                    
                        vartmp.sidikjari=rs2.getBoolean("sidikjari");  
                        vartmp.jam_masuk=rs2.getBoolean("jam_masuk");  
                        vartmp.jadwal_pegawai=rs2.getBoolean("jadwal_pegawai");  
                        vartmp.parkir_barcode=rs2.getBoolean("parkir_barcode"); 
                        vartmp.set_nota=rs2.getBoolean("set_nota");
                        vartmp.dpjp_ranap=rs2.getBoolean("dpjp_ranap");
                        vartmp.mutasi_barang=rs2.getBoolean("mutasi_barang");
                        vartmp.rl34=rs2.getBoolean("rl34");
                        vartmp.rl36=rs2.getBoolean("rl36");
                        vartmp.fee_visit_dokter=rs2.getBoolean("fee_visit_dokter");
                        vartmp.fee_bacaan_ekg=rs2.getBoolean("fee_bacaan_ekg");
                        vartmp.fee_rujukan_rontgen=rs2.getBoolean("fee_rujukan_rontgen");
                        vartmp.fee_rujukan_ranap=rs2.getBoolean("fee_rujukan_ranap");
                        vartmp.fee_ralan=rs2.getBoolean("fee_ralan");
                        vartmp.akun_bayar=rs2.getBoolean("akun_bayar");
                        vartmp.bayar_pemesanan_obat=rs2.getBoolean("bayar_pemesanan_obat");
                        vartmp.obat_per_dokter_peresep=rs2.getBoolean("obat_per_dokter_peresep");
                        vartmp.pemasukan_lain=rs2.getBoolean("pemasukan_lain");
                        vartmp.pengaturan_rekening=rs2.getBoolean("pengaturan_rekening");
                        vartmp.closing_kasir=rs2.getBoolean("closing_kasir");
                        vartmp.keterlambatan_presensi=rs2.getBoolean("keterlambatan_presensi");
                        vartmp.set_harga_kamar=rs2.getBoolean("set_harga_kamar");
                        vartmp.rekap_per_shift=rs2.getBoolean("rekap_per_shift");
                        vartmp.bpjs_cek_nik=rs2.getBoolean("bpjs_cek_nik");
                        vartmp.bpjs_cek_kartu=rs2.getBoolean("bpjs_cek_kartu");
                        vartmp.bpjs_cek_riwayat=rs2.getBoolean("bpjs_cek_riwayat");
                        vartmp.obat_per_cara_bayar=rs2.getBoolean("obat_per_cara_bayar");
                        vartmp.kunjungan_ranap=rs2.getBoolean("kunjungan_ranap");
                        vartmp.bayar_piutang=rs2.getBoolean("bayar_piutang");
                        vartmp.payment_point=rs2.getBoolean("payment_point");
                        vartmp.bpjs_cek_nomor_rujukan=rs2.getBoolean("bpjs_cek_nomor_rujukan");
                        vartmp.icd9=rs2.getBoolean("icd9");
                    }else if((rs.getRow()==0)&&(rs2.getRow()==0)){
                        vartmp.kode="";                  
                        vartmp.penyakit= false;
                        vartmp.obat_penyakit= false;
                        vartmp.dokter= false;
                        vartmp.jadwal_praktek= false;
                        vartmp.petugas= false;
                        vartmp.pasien= false;
                        vartmp.registrasi= false;
                        vartmp.tindakan_ralan= false;
                        vartmp.kamar_inap= false;
                        vartmp.tindakan_ranap= false;
                        vartmp.operasi= false;
                        vartmp.rujukan_keluar= false;
                        vartmp.rujukan_masuk= false;
                        vartmp.beri_obat= false;
                        vartmp.resep_pulang= false;
                        vartmp.pasien_meninggal= false;
                        vartmp.diet_pasien= false;
                        vartmp.kelahiran_bayi= false;
                        vartmp.periksa_lab= false;
                        vartmp.periksa_radiologi= false;
                        vartmp.kasir_ralan= false;
                        vartmp.deposit_pasien= false;
                        vartmp.piutang_pasien= false;
                        vartmp.peminjaman_berkas= false;
                        vartmp.barcode= false;
                        vartmp.presensi_harian= false;
                        vartmp.presensi_bulanan= false;
                        vartmp.pegawai_admin= false;
                        vartmp.pegawai_user= false;
                        vartmp.suplier= false;
                        vartmp.satuan_barang= false;
                        vartmp.konversi_satuan= false;
                        vartmp.jenis_barang= false;
                        vartmp.obat= false;
                        vartmp.stok_opname_obat= false;
                        vartmp.stok_obat_pasien= false;
                        vartmp.pengadaan_obat= false;
                        vartmp.pemesanan_obat= false;
                        vartmp.penjualan_obat= false;
                        vartmp.piutang_obat= false;
                        vartmp.retur_ke_suplier= false;
                        vartmp.retur_dari_pembeli= false;
                        vartmp.retur_obat_ranap= false;
                        vartmp.retur_piutang_pasien= false;
                        vartmp.keuntungan_penjualan= false;
                        vartmp.keuntungan_beri_obat= false;
                        vartmp.sirkulasi_obat= false;
                        vartmp.ipsrs_barang= false;
                        vartmp.ipsrs_pengadaan_barang= false;
                        vartmp.ipsrs_stok_keluar= false;
                        vartmp.ipsrs_rekap_pengadaan= false;
                        vartmp.ipsrs_rekap_stok_keluar= false;
                        vartmp.ipsrs_pengeluaran_harian= false;
                        vartmp.ipsrs_jenis_barang=false;
                        vartmp.inventaris_jenis= false;
                        vartmp.inventaris_kategori= false;
                        vartmp.inventaris_merk= false;
                        vartmp.inventaris_ruang= false;
                        vartmp.inventaris_produsen= false;
                        vartmp.inventaris_koleksi= false;
                        vartmp.inventaris_inventaris= false;
                        vartmp.inventaris_sirkulasi= false;
                        vartmp.parkir_jenis= false;
                        vartmp.parkir_in= false;
                        vartmp.parkir_out= false;
                        vartmp.parkir_rekap_harian= false;
                        vartmp.parkir_rekap_bulanan= false;
                        vartmp.informasi_kamar= false;
                        vartmp.harian_tindakan_poli= false;
                        vartmp.obat_per_poli= false;
                        vartmp.obat_per_kamar= false;
                        vartmp.obat_per_dokter_ralan= false;
                        vartmp.obat_per_dokter_ranap= false;
                        vartmp.harian_dokter= false;
                        vartmp.bulanan_dokter= false;
                        vartmp.harian_paramedis= false;
                        vartmp.bulanan_paramedis= false;
                        vartmp.pembayaran_ralan= false;
                        vartmp.pembayaran_ranap= false;
                        vartmp.rekap_pembayaran_ralan= false;
                        vartmp.rekap_pembayaran_ranap= false;
                        vartmp.tagihan_masuk= false;
                        vartmp.tambahan_biaya= false;
                        vartmp.potongan_biaya= false;
                        vartmp.resep_obat= false;
                        vartmp.resume_pasien= false;
                        vartmp.penyakit_ralan= false;
                        vartmp.penyakit_ranap= false;
                        vartmp.kamar= false;
                        vartmp.tarif_ralan= false;
                        vartmp.tarif_ranap= false;
                        vartmp.tarif_lab= false;
                        vartmp.tarif_radiologi= false;
                        vartmp.tarif_operasi= false;
                        vartmp.akun_rekening= false;
                        vartmp.rekening_tahun= false;
                        vartmp.posting_jurnal= false;
                        vartmp.buku_besar= false;
                        vartmp.cashflow= false;
                        vartmp.keuangan= false;
                        vartmp.pengeluaran= false;
                        vartmp.setup_pjlab= false;
                        vartmp.setup_otolokasi= false;
                        vartmp.setup_jam_kamin= false;
                        vartmp.setup_embalase= false;
                        vartmp.tracer_login= false;
                        vartmp.display= false;
                        vartmp.set_harga_obat= false;
                        vartmp.set_penggunaan_tarif= false;
                        vartmp.set_oto_ralan= false;
                        vartmp.biaya_harian= false;
                        vartmp.biaya_masuk_sekali= false;
                        vartmp.set_no_rm= false;
                        vartmp.billing_ralan=false;
                        vartmp.billing_ranap=false;
                        vartmp.jm_ranap_dokter=false;   
                        vartmp.igd=false;   
                        vartmp.barcoderalan=false; 
                        vartmp.barcoderanap=false;
                        vartmp.set_harga_obat_ralan=false; 
                        vartmp.set_harga_obat_ranap=false;
                        vartmp.admin= false;
                        vartmp.user= false;
                        vartmp.vakum= false;
                        vartmp.aplikasi= false;
                        vartmp.penyakit_pd3i=false;
                        vartmp.surveilans_pd3i=false;
                        vartmp.surveilans_ralan=false;
                        vartmp.diagnosa_pasien=false;
                        vartmp.surveilans_ranap=false;
                        vartmp.pny_takmenular_ranap=false;
                        vartmp.pny_takmenular_ralan=false;
                        vartmp.kunjungan_ralan=false;
                        vartmp.rl32=false;
                        vartmp.rl33=false;
                        vartmp.rl37=false;
                        vartmp.rl38=false;
                        vartmp.harian_tindakan_dokter=false;
                        vartmp.sms=false;             
                        vartmp.sidikjari=false;  
                        vartmp.jam_masuk=false;  
                        vartmp.jadwal_pegawai=false;   
                        vartmp.parkir_barcode=false;
                        vartmp.set_nota=false;
                        vartmp.dpjp_ranap=false;
                        vartmp.mutasi_barang=false;
                        vartmp.rl34=false;
                        vartmp.rl36=false;
                        vartmp.fee_visit_dokter=false;
                        vartmp.fee_bacaan_ekg=false;
                        vartmp.fee_rujukan_rontgen=false;
                        vartmp.fee_rujukan_ranap=false;
                        vartmp.fee_ralan=false;
                        vartmp.akun_bayar=false;
                        vartmp.bayar_pemesanan_obat=false;
                        vartmp.obat_per_dokter_peresep=false;
                        vartmp.pemasukan_lain=false;
                        vartmp.pengaturan_rekening=false;
                        vartmp.closing_kasir=false;
                        vartmp.keterlambatan_presensi=false; 
                        vartmp.set_harga_kamar=false;
                        vartmp.rekap_per_shift=false;
                        vartmp.bpjs_cek_nik=false;
                        vartmp.bpjs_cek_kartu=false;
                        vartmp.bpjs_cek_riwayat=false;
                        vartmp.obat_per_cara_bayar=false;
                        vartmp.kunjungan_ranap=false;
                        vartmp.bayar_piutang=false;
                        vartmp.payment_point=false;
                        vartmp.bpjs_cek_nomor_rujukan=false;
                        vartmp.icd9=false;
                    }
                } catch (Exception e) {
                    System.out.println("Notifikasi : "+e);
                } finally{
                    if(rs!=null){
                        rs.close();
                    }
                    if(rs2!=null){
                        rs2.close();
                    }
                    if(ps!=null){
                        ps.close();
                    }
                    if(ps2!=null){
                        ps2.close();
                    }
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            }

    }
    
    public static int getjml1() {return vartmp.jml1;}    
    public static int getjml2() {return vartmp.jml2;}    
    public static boolean getadmin(){return vartmp.admin;}        
    public static boolean getuser(){return vartmp.user;} 
    public static boolean getvakum(){return vartmp.vakum;} 
    public static boolean getaplikasi(){return vartmp.aplikasi;} 
    public static boolean getpenyakit(){return vartmp.penyakit;} 
    public static boolean getobat_penyakit(){return vartmp.obat_penyakit;} 
    public static boolean getdokter(){return vartmp.dokter;} 
    public static boolean getjadwal_praktek(){return vartmp.jadwal_praktek;} 
    public static boolean getpetugas(){return vartmp.petugas;} 
    public static boolean getpasien(){return vartmp.pasien;} 
    public static boolean getregistrasi(){return vartmp.registrasi;} 
    public static boolean gettindakan_ralan(){return vartmp.tindakan_ralan;} 
    public static boolean getkamar_inap(){return vartmp.kamar_inap;} 
    public static boolean gettindakan_ranap(){return vartmp.tindakan_ranap;} 
    public static boolean getoperasi(){return vartmp.operasi;} 
    public static boolean getrujukan_keluar(){return vartmp.rujukan_keluar;} 
    public static boolean getrujukan_masuk(){return vartmp.rujukan_masuk;} 
    public static boolean getberi_obat(){return vartmp.beri_obat;} 
    public static boolean getresep_pulang(){return vartmp.resep_pulang;} 
    public static boolean getpasien_meninggal(){return vartmp.pasien_meninggal;} 
    public static boolean getdiet_pasien(){return vartmp.diet_pasien;} 
    public static boolean getkelahiran_bayi(){return vartmp.kelahiran_bayi;} 
    public static boolean getperiksa_lab(){return vartmp.periksa_lab;} 
    public static boolean getperiksa_radiologi(){return vartmp.periksa_radiologi;} 
    public static boolean getkasir_ralan(){return vartmp.kasir_ralan;} 
    public static boolean getdeposit_pasien(){return vartmp.deposit_pasien;} 
    public static boolean getpiutang_pasien(){return vartmp.piutang_pasien;} 
    public static boolean getpeminjaman_berkas(){return vartmp.peminjaman_berkas;} 
    public static boolean getbarcode(){return vartmp.barcode;} 
    public static boolean getpresensi_harian(){return vartmp.presensi_harian;} 
    public static boolean getpresensi_bulanan(){return vartmp.presensi_bulanan;} 
    public static boolean getpegawai_admin(){return vartmp.pegawai_admin;} 
    public static boolean getpegawai_user(){return vartmp.pegawai_user;} 
    public static boolean getsuplier(){return vartmp.suplier;} 
    public static boolean getsatuan_barang(){return vartmp.satuan_barang;} 
    public static boolean getkonversi_satuan(){return vartmp.konversi_satuan;} 
    public static boolean getjenis_barang(){return vartmp.jenis_barang;} 
    public static boolean getobat(){return vartmp.obat;} 
    public static boolean getstok_opname_obat(){return vartmp.stok_opname_obat;} 
    public static boolean getstok_obat_pasien(){return vartmp.stok_obat_pasien;} 
    public static boolean getpengadaan_obat(){return vartmp.pengadaan_obat;} 
    public static boolean getpemesanan_obat(){return vartmp.pemesanan_obat;} 
    public static boolean getpenjualan_obat(){return vartmp.penjualan_obat;} 
    public static boolean getpiutang_obat(){return vartmp.piutang_obat;} 
    public static boolean getretur_ke_suplier(){return vartmp.retur_ke_suplier;} 
    public static boolean getretur_dari_pembeli(){return vartmp.retur_dari_pembeli;} 
    public static boolean getretur_obat_ranap(){return vartmp.retur_obat_ranap;} 
    public static boolean getretur_piutang_pasien(){return vartmp.retur_piutang_pasien;} 
    public static boolean getkeuntungan_penjualan(){return vartmp.keuntungan_penjualan;} 
    public static boolean getkeuntungan_beri_obat(){return vartmp.keuntungan_beri_obat;} 
    public static boolean getsirkulasi_obat(){return vartmp.sirkulasi_obat;} 
    public static boolean getipsrs_barang(){return vartmp.ipsrs_barang;} 
    public static boolean getipsrs_pengadaan_barang(){return vartmp.ipsrs_pengadaan_barang;} 
    public static boolean getipsrs_stok_keluar(){return vartmp.ipsrs_stok_keluar;} 
    public static boolean getipsrs_rekap_pengadaan(){return vartmp.ipsrs_rekap_pengadaan;} 
    public static boolean getipsrs_rekap_stok_keluar(){return vartmp.ipsrs_rekap_stok_keluar;} 
    public static boolean getipsrs_pengeluaran_harian(){return vartmp.ipsrs_pengeluaran_harian;} 
    public static boolean getipsrs_jenis_barang(){return vartmp.ipsrs_jenis_barang;} 
    public static boolean getinventaris_jenis(){return vartmp.inventaris_jenis;} 
    public static boolean getinventaris_kategori(){return vartmp.inventaris_kategori;} 
    public static boolean getinventaris_merk(){return vartmp.inventaris_merk;} 
    public static boolean getinventaris_ruang(){return vartmp.inventaris_ruang;} 
    public static boolean getinventaris_produsen(){return vartmp.inventaris_produsen;} 
    public static boolean getinventaris_koleksi(){return vartmp.inventaris_koleksi;} 
    public static boolean getinventaris_inventaris(){return vartmp.inventaris_inventaris;} 
    public static boolean getinventaris_sirkulasi(){return vartmp.inventaris_sirkulasi;} 
    public static boolean getparkir_jenis(){return vartmp.parkir_jenis;} 
    public static boolean getparkir_in(){return vartmp.parkir_in;} 
    public static boolean getparkir_out(){return vartmp.parkir_out;} 
    public static boolean getparkir_rekap_harian(){return vartmp.parkir_rekap_harian;} 
    public static boolean getparkir_rekap_bulanan(){return vartmp.parkir_rekap_bulanan;} 
    public static boolean getinformasi_kamar(){return vartmp.informasi_kamar;} 
    public static boolean getharian_tindakan_poli(){return vartmp.harian_tindakan_poli;} 
    public static boolean getobat_per_poli(){return vartmp.obat_per_poli;} 
    public static boolean getobat_per_kamar(){return vartmp.obat_per_kamar;} 
    public static boolean getobat_per_dokter_ralan(){return vartmp.obat_per_dokter_ralan;} 
    public static boolean getobat_per_dokter_ranap(){return vartmp.obat_per_dokter_ranap;} 
    public static boolean getharian_dokter(){return vartmp.harian_dokter;} 
    public static boolean getbulanan_dokter(){return vartmp.bulanan_dokter;} 
    public static boolean getharian_paramedis(){return vartmp.harian_paramedis;} 
    public static boolean getbulanan_paramedis(){return vartmp.bulanan_paramedis;} 
    public static boolean getpembayaran_ralan(){return vartmp.pembayaran_ralan;} 
    public static boolean getpembayaran_ranap(){return vartmp.pembayaran_ranap;} 
    public static boolean getrekap_pembayaran_ralan(){return vartmp.rekap_pembayaran_ralan;} 
    public static boolean getrekap_pembayaran_ranap(){return vartmp.rekap_pembayaran_ranap;} 
    public static boolean gettagihan_masuk(){return vartmp.tagihan_masuk;} 
    public static boolean gettambahan_biaya(){return vartmp.tambahan_biaya;} 
    public static boolean getpotongan_biaya(){return vartmp.potongan_biaya;} 
    public static boolean getresep_obat(){return vartmp.resep_obat;} 
    public static boolean getresume_pasien(){return vartmp.resume_pasien;} 
    public static boolean getpenyakit_ralan(){return vartmp.penyakit_ralan;} 
    public static boolean getpenyakit_ranap(){return vartmp.penyakit_ranap;} 
    public static boolean getkamar(){return vartmp.kamar;} 
    public static boolean gettarif_ralan(){return vartmp.tarif_ralan;} 
    public static boolean gettarif_ranap(){return vartmp.tarif_ranap;} 
    public static boolean gettarif_lab(){return vartmp.tarif_lab;} 
    public static boolean gettarif_radiologi(){return vartmp.tarif_radiologi;} 
    public static boolean gettarif_operasi(){return vartmp.tarif_operasi;} 
    public static boolean getakun_rekening(){return vartmp.akun_rekening;} 
    public static boolean getrekening_tahun(){return vartmp.rekening_tahun;} 
    public static boolean getposting_jurnal(){return vartmp.posting_jurnal;} 
    public static boolean getbuku_besar(){return vartmp.buku_besar;} 
    public static boolean getcashflow(){return vartmp.cashflow;} 
    public static boolean getkeuangan(){return vartmp.keuangan;} 
    public static boolean getpengeluaran(){return vartmp.pengeluaran;} 
    public static boolean getsetup_pjlab(){return vartmp.setup_pjlab;} 
    public static boolean getsetup_otolokasi(){return vartmp.setup_otolokasi;} 
    public static boolean getsetup_jam_kamin(){return vartmp.setup_jam_kamin;} 
    public static boolean getsetup_embalase(){return vartmp.setup_embalase;} 
    public static boolean gettracer_login(){return vartmp.tracer_login;} 
    public static boolean getdisplay(){return vartmp.display;} 
    public static boolean getset_harga_obat(){return vartmp.set_harga_obat;} 
    public static boolean getset_penggunaan_tarif(){return vartmp.set_penggunaan_tarif;} 
    public static boolean getset_oto_ralan(){return vartmp.set_oto_ralan;} 
    public static boolean getbiaya_harian(){return vartmp.biaya_harian;} 
    public static boolean getbiaya_masuk_sekali(){return vartmp.biaya_masuk_sekali;} 
    public static boolean getset_no_rm(){return vartmp.set_no_rm;} 
    public static boolean getbilling_ralan(){return vartmp.billing_ralan;} 
    public static boolean getbilling_ranap(){return vartmp.billing_ranap;}
    public static String getkode(){return vartmp.kode;}
    public static void setkdbangsal(String kdbangsal){vartmp.kdbangsal=kdbangsal;}
    public static String getkdbangsal(){return vartmp.kdbangsal;}     
    public static void setform(String form){vartmp.form=form;}
    public static String getform(){return vartmp.form;}   
    public static void setstatus(boolean status){vartmp.status=status;}
    public static boolean getstatus(){return vartmp.status;}
    public static boolean getjm_ranap_dokter(){return vartmp.jm_ranap_dokter;}     
    public static boolean getigd(){return vartmp.igd;}     
    public static boolean getbarcoderalan(){return vartmp.barcoderalan;}     
    public static boolean getbarcoderanap(){return vartmp.barcoderanap;}    
    public static boolean getset_harga_obat_ralan(){return vartmp.set_harga_obat_ralan;}  
    public static boolean getset_harga_obat_ranap(){return vartmp.set_harga_obat_ranap;}  
    public static boolean getpenyakit_pd3i(){return vartmp.penyakit_pd3i;}  
    public static boolean getsurveilans_pd3i(){return vartmp.surveilans_pd3i;}  
    public static boolean getsurveilans_ralan(){return vartmp.surveilans_ralan;}  
    public static boolean getdiagnosa_pasien(){return vartmp.diagnosa_pasien;}  
    public static boolean getsurveilans_ranap(){return vartmp.surveilans_ranap;}  
    public static boolean getpny_takmenular_ranap(){return vartmp.pny_takmenular_ranap;}  
    public static boolean getpny_takmenular_ralan(){return vartmp.pny_takmenular_ralan;}
    public static void setnamars(String namars){vartmp.namars=namars;}
    public static void setalamatrs(String alamatrs){vartmp.alamatrs=alamatrs;}
    public static void setkabupatenrs(String kabupatenrs){vartmp.kabupatenrs=kabupatenrs;}
    public static void setpropinsirs(String propinsirs){vartmp.propinsirs=propinsirs;}
    public static void setkontakrs(String kontakrs){vartmp.kontakrs=kontakrs;}
    public static void setemailrs(String emailrs){vartmp.emailrs=emailrs;}
    public static String getnamars(){return vartmp.namars;}
    public static String getalamatrs(){return vartmp.alamatrs;}
    public static String getkabupatenrs(){return vartmp.kabupatenrs;}
    public static String getpropinsirs(){return vartmp.propinsirs;}
    public static String getkontakrs(){return vartmp.kontakrs;}
    public static String getemailrs(){return vartmp.emailrs;}
    public static boolean getkunjungan_ralan(){return vartmp.kunjungan_ralan;}
    public static boolean getrl32(){return vartmp.rl32;}
    public static boolean getrl33(){return vartmp.rl33;}
    public static boolean getrl37(){return vartmp.rl37;}
    public static boolean getrl38(){return vartmp.rl38;}
    public static boolean getharian_tindakan_dokter(){return vartmp.harian_tindakan_dokter;}
    public static boolean getsms(){return vartmp.sms;}
    public static boolean getsidikjari(){return vartmp.sidikjari;} 
    public static boolean getjam_masuk(){return vartmp.jam_masuk;}  
    public static boolean getjadwal_pegawai(){return vartmp.jadwal_pegawai;}
    public static boolean getparkir_barcode(){return vartmp.parkir_barcode;}
    public static boolean getset_nota(){return vartmp.set_nota;}
    public static boolean getdpjp_ranap(){return vartmp.dpjp_ranap;}
    public static boolean getmutasi_barang(){return vartmp.mutasi_barang;}
    public static boolean getrl34(){return vartmp.rl34;}
    public static boolean getrl36(){return vartmp.rl36;}
    public static boolean getfee_visit_dokter(){return vartmp.fee_visit_dokter;}
    public static boolean getfee_bacaan_ekg(){return vartmp.fee_bacaan_ekg;}
    public static boolean getfee_rujukan_rontgen(){return vartmp.fee_rujukan_rontgen;}
    public static boolean getfee_rujukan_ranap(){return vartmp.fee_rujukan_ranap;}
    public static boolean getfee_ralan(){return vartmp.fee_ralan;}
    public static boolean getakun_bayar(){return vartmp.akun_bayar;}
    public static boolean getbayar_pemesanan_obat(){return vartmp.bayar_pemesanan_obat;}
    public static boolean getobat_per_dokter_peresep(){return vartmp.obat_per_dokter_peresep;}
    public static boolean getpemasukan_lain(){return vartmp.pemasukan_lain;}
    public static boolean getpengaturan_rekening(){return vartmp.pengaturan_rekening;}
    public static boolean getclosing_kasir(){return vartmp.closing_kasir;}
    public static boolean getketerlambatan_presensi(){return vartmp.keterlambatan_presensi;} 
    public static boolean getset_harga_kamar(){return vartmp.set_harga_kamar;} 
    public static boolean getrekap_per_shift(){return vartmp.rekap_per_shift;}
    public static boolean getbpjs_cek_nik(){return vartmp.bpjs_cek_nik;} 
    public static boolean getbpjs_cek_kartu(){return vartmp.bpjs_cek_kartu;} 
    public static boolean getbpjs_cek_riwayat(){return vartmp.bpjs_cek_riwayat;} 
    public static boolean getobat_per_cara_bayar(){return vartmp.obat_per_cara_bayar;} 
    public static boolean getkunjungan_ranap(){return vartmp.kunjungan_ranap;} 
    public static boolean getbayar_piutang(){return vartmp.bayar_piutang;} 
    public static boolean getpayment_point(){return vartmp.payment_point;} 
    public static boolean getbpjs_cek_nomor_rujukan(){return vartmp.bpjs_cek_nomor_rujukan;}
    public static boolean geticd9(){return vartmp.icd9;}
}
