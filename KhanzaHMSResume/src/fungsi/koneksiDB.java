/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fungsi;

import AESsecurity.EnkripsiAES;
import com.mysql.jdbc.jdbc2.optional.MysqlDataSource;
import java.io.FileInputStream;
import java.sql.Connection;
import java.util.Properties;
import javax.swing.JOptionPane;

/**
 *
 * @author khanzasoft
 */
public class koneksiDB {
    private static Connection connection=null;
    private static final Properties prop = new Properties();  
    private static final MysqlDataSource dataSource=new MysqlDataSource();
    private static String vartmp="";
    
    public koneksiDB(){} 
    public static Connection condb(){ 
        if(connection == null){
            try{
                prop.loadFromXML(new FileInputStream("setting/database.xml"));
                dataSource.setURL("jdbc:mysql://"+EnkripsiAES.decrypt(prop.getProperty("HOST"))+":"+EnkripsiAES.decrypt(prop.getProperty("PORT"))+"/"+EnkripsiAES.decrypt(prop.getProperty("DATABASE"))+"?zeroDateTimeBehavior=convertToNull");
                dataSource.setUser(EnkripsiAES.decrypt(prop.getProperty("USER")));
                dataSource.setPassword(EnkripsiAES.decrypt(prop.getProperty("PAS")));
                connection=dataSource.getConnection();       
                System.out.println("  Koneksi Berhasil. Sorry bro loading, silahkan baca dulu.... \n\n"+
                        "	Software ini adalah Software Menejemen Rumah Sakit/Klinik/\n" +
                        "  Puskesmas yang  gratis dan boleh digunakan siapa saja tanpa dikenai \n" +
                        "  biaya apapun. Dilarang keras memperjualbelikan/mengambil \n" +
                        "  keuntungan dari Software ini dalam bentuk apapun tanpa seijin pembuat \n" +
                        "  software (Khanza.Soft Media). Bagi yang sengaja memperjualbelikan/\n" +
                        "  mengambil keuntangan dari softaware ini tanpa ijin, kami sumpahi sial \n" +
                        "  1000 turunan, miskin sampai 500 turunan. Selalu mendapat kecelakaan \n" +
                        "  sampai 400 turunan. Anak pertamanya cacat tidak punya kaki sampai 300 \n" +
                        "  turunan. Susah cari jodoh sampai umur 50 tahun sampai 200 turunan.\n" +
                        "  Ya Alloh maafkan kami karena telah berdoa buruk, semua ini kami lakukan\n" +
                        "  karena kami tidak pernah rela karya kami dibajak tanpa ijin.\n\n"+
                        "                                                                           \n"+
                        "  #    ____  ___  __  __  ____   ____    _  __ _                              \n" +
                        "  #   / ___||_ _||  \\/  ||  _ \\ / ___|  | |/ /| |__    __ _  _ __   ____ __ _ \n" +
                        "  #   \\___ \\ | | | |\\/| || |_) |\\___ \\  | ' / | '_ \\  / _` || '_ \\ |_  // _` |\n" +
                        "  #    ___) || | | |  | ||  _ <  ___) | | . \\ | | | || (_| || | | | / /| (_| |\n" +
                        "  #   |____/|___||_|  |_||_| \\_\\|____/  |_|\\_\\|_| |_| \\__,_||_| |_|/___|\\__,_|\n" +
                        "  #                                                                           \n"+
                        "                                                                           \n"+
                        "  Licensi yang dianut di software ini https://en.wikipedia.org/wiki/Aladdin_Free_Public_License \n"+
                        "  Informasi dan panduan bisa dicek di halaman https://github.com/mas-elkhanza/SIMRS-Khanza/wiki \n"+
                        "                                                                           ");
            }catch(Exception e){
                JOptionPane.showMessageDialog(null,"Koneksi Putus : "+e);
            }
        }
        return connection;        
    }
    
    public static String HOST(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("HOST"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String DATABASE(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("DATABASE"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String PORT(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("PORT"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String USER(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("USER"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String CARICEPAT(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("CARICEPAT");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String HOSTHYBRIDWEB(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("HOSTHYBRIDWEB"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String HYBRIDWEB(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("HYBRIDWEB");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String PORTWEB(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("PORTWEB");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String ANTRIAN(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("ANTRIAN");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String ALARMAPOTEK(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("ALARMAPOTEK");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String FORMALARMAPOTEK(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("FORMALARMAPOTEK");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String ALARMLAB(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("ALARMLAB");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String FORMALARMLAB(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("FORMALARMLAB");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String ALARMRADIOLOGI(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("ALARMRADIOLOGI");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String FORMALARMRADIOLOGI(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("FORMALARMRADIOLOGI");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String ALARMRSISRUTE(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("ALARMRSISRUTE");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String MENUTRANSPARAN(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("MENUTRANSPARAN");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String URLAPIBPJS(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("URLAPIBPJS");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String SECRETKEYAPIBPJS(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("SECRETKEYAPIBPJS"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String CONSIDAPIBPJS(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("CONSIDAPIBPJS"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String URLAPIAPLICARE(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("URLAPIAPLICARE");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String SECRETKEYAPIAPLICARE(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("SECRETKEYAPIAPLICARE"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String CONSIDAPIAPLICARE(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("CONSIDAPIAPLICARE"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String URLAPIPCARE(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("URLAPIPCARE");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String SECRETKEYAPIPCARE(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("SECRETKEYAPIPCARE"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String CONSIDAPIPCARE(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("CONSIDAPIPCARE"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String PASSPCARE(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("PASSPCARE"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String USERPCARE(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("USERPCARE"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String DIVREGPCARE(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("DIVREGPCARE");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String KACABPCARE(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("KACABPCARE");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String URLAPISISRUTE(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("URLAPISISRUTE");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String IDSISRUTE(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("IDSISRUTE"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String PASSSISRUTE(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("PASSSISRUTE"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String URLAPISIRS(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("URLAPISIRS");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String IDSIRS(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("IDSIRS"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String PASSSIRS(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("PASSSIRS"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String URLAPISITT(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("URLAPISITT");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String IDSITT(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("IDSITT"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String PASSSITT(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("PASSSITT"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String KABUPATENSITT(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("KABUPATENSITT");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String KAMARAKTIFRANAP(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("KAMARAKTIFRANAP");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String DOKTERAKTIFKASIRRALAN(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("DOKTERAKTIFKASIRRALAN");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String POLIAKTIFKASIRRALAN(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("POLIAKTIFKASIRRALAN");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String RUANGANAKTIFINVENTARIS(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("RUANGANAKTIFINVENTARIS");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String BASENOREG(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("BASENOREG");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String URUTNOREG(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("URUTNOREG");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String JADWALDOKTERDIREGISTRASI(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("JADWALDOKTERDIREGISTRASI");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String IPPRINTERTRACER(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("IPPRINTERTRACER");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String URLAPIINHEALTH(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("URLAPIINHEALTH");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String TOKENINHEALTH(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("TOKENINHEALTH"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String PEMBULATANHARGAOBAT(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("PEMBULATANHARGAOBAT");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String AKTIFKANBATCHOBAT(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("AKTIFKANBATCHOBAT");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String CETAKRINCIANOBAT(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("CETAKRINCIANOBAT");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String AKTIFKANBILLINGPARSIAL(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("AKTIFKANBILLINGPARSIAL");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String URLDUKCAPILJAKARTA(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("URLDUKCAPILJAKARTA");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String USERDUKCAPILJAKARTA(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("USERDUKCAPILJAKARTA"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String PASSDUKCAPILJAKARTA(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("PASSDUKCAPILJAKARTA"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String VAR1DUKCAPILJAKARTA(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("VAR1DUKCAPILJAKARTA");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String VAR2DUKCAPILJAKARTA(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("VAR2DUKCAPILJAKARTA");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String URLDUKCAPIL(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("URLDUKCAPIL");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String USERDUKCAPIL(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("USERDUKCAPIL"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String PASSDUKCAPIL(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=EnkripsiAES.decrypt(prop.getProperty("PASSDUKCAPIL"));
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String IPUSERDUKCAPIL(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("IPUSERDUKCAPIL");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
    public static String AKTIFKANTRACKSQL(){
        try{
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
            vartmp=prop.getProperty("AKTIFKANTRACKSQL");
        }catch(Exception e){
            vartmp=""; 
        }
        return vartmp;
    }
    
}
