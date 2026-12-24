/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fungsi;

import AESsecurity.EnkripsiAES;
import java.io.FileInputStream;
import java.util.Properties;

/**
 *
 * @author windiartonugroho
 */
public class getxml {
    private static final Properties prop = new Properties();
    private static String vartmp="";
    
    public getxml(){
        try {
            prop.loadFromXML(new FileInputStream("setting/database.xml"));
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }
    }
    
    public static String cariCepat(){
        try{
            vartmp=prop.getProperty("CARICEPAT");
        }catch(Exception e){
            vartmp="tidak aktif"; 
        }
        return vartmp;
    }
    
    public static String HOST(){
        try{
            vartmp=EnkripsiAES.decrypt(prop.getProperty("HOSTHYBRIDWEB"));
        }catch(Exception e){
            vartmp="localhost"; 
        }
        return vartmp;
    }
    
    public static String PORT(){
        try{
            vartmp=EnkripsiAES.decrypt(prop.getProperty("PORT"));
        }catch(Exception e){
            vartmp="3306"; 
        }
        return vartmp;
    }
    
    public static String DATABASE(){
        try{
            vartmp=EnkripsiAES.decrypt(prop.getProperty("DATABASE"));
        }catch(Exception e){
            vartmp="sik"; 
        }
        return vartmp;
    }
}
