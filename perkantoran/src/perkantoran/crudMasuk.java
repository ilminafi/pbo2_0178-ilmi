/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perkantoran;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author ilmif
 */
public class crudMasuk {
    private String database = "pbo_2310010178";
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/"+database;
    private Connection koneksiDB;
    
    public boolean validasi = false; 
    
    // Constructor untuk koneksi database
    public crudMasuk (){
        try {
            Driver driverkoneksi = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverkoneksi);
            koneksiDB = DriverManager.getConnection(url,username,password);
            System.out.println("Koneksi 'crudMasuk' ke 'pbo_2310010178' Berhasil!");
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, "Koneksi crudMasuk Gagal:\n"+e.getMessage());
        }
    }
    
    public void loadData(JTable tabel, String sql){
        try {
            Statement perintah = koneksiDB.createStatement();
            ResultSet ds = perintah.executeQuery(sql);
            ResultSetMetaData data = ds.getMetaData();
            int kolom = data.getColumnCount();
            DefaultTableModel model = new DefaultTableModel();

            for(int i = 1; i <= kolom; i++){
                model.addColumn(data.getColumnName(i));
            }
            
            model.getDataVector().clear();
            model.fireTableDataChanged();
            
            while (ds.next()){
                Object[] baris = new Object[kolom];
                for(int j = 1; j <= kolom; j++){
                    baris[j-1] = ds.getObject(j);
                }
                model.addRow(baris);
            }
            tabel.setModel(model);
            for (int c = 0; c < tabel.getColumnCount(); c++) {
                Class<?> col_class = tabel.getColumnClass(c);
                tabel.setDefaultEditor(col_class, null); // remove editor
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Load Data Gagal: " + e.getMessage());
        }
    }
    public void simpanSuratMasukPST(int id, String noAgenda, String noSurat, String tglSurat, String tglTerima, String sumber, String perihal, int idAdmin, int idKlasifikasi){
        try {

            String cekPK = "SELECT * FROM tb_suratmasuk WHERE id_suratmasuk = ?";
            PreparedStatement psCekPK = koneksiDB.prepareStatement(cekPK);
            psCekPK.setInt(1, id);
            ResultSet rsPK = psCekPK.executeQuery();
            
            if (rsPK.next()){
                JOptionPane.showMessageDialog(null, "ID Surat Masuk " + id + " sudah ada.");
                this.validasi = true; // Gagal
                return;
            }
            

            String cekUK = "SELECT * FROM tb_suratmasuk WHERE no_agenda = ?";
            PreparedStatement psCekUK = koneksiDB.prepareStatement(cekUK);
            psCekUK.setString(1, noAgenda);
            ResultSet rsUK = psCekUK.executeQuery();
            
            if (rsUK.next()){
                JOptionPane.showMessageDialog(null, "No. Agenda " + noAgenda + " sudah terdaftar.");
                this.validasi = true; // Gagal
                return;
            }

            String sql = "INSERT INTO tb_suratmasuk (id_suratmasuk, no_agenda, nomor_surat, tanggal_surat, tanggal_terima, sumber_surat, perihal, id_admin, id_klasifikasi) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            
            PreparedStatement perintah = koneksiDB.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.setString(2, noAgenda);
            perintah.setString(3, noSurat);
            perintah.setString(4, tglSurat);
            perintah.setString(5, tglTerima);
            perintah.setString(6, sumber);
            perintah.setString(7, perihal);
            perintah.setInt(8, idAdmin);
            perintah.setInt(9, idKlasifikasi);
            
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Surat Masuk Berhasil Disimpan!");
            this.validasi = false; // Berhasil
            
        } catch(Exception e){
            JOptionPane.showMessageDialog(null, "Simpan Gagal: " + e.getMessage());
            this.validasi = true; // Gagal
        }
    }
    
    /**
     * == UPDATE ==
     * Method ubah (PreparedStatement)
     */
    public void ubahSuratMasukPST(int id, String noAgenda, String noSurat, String tglSurat, String tglTerima, String sumber, String perihal, int idAdmin, int idKlasifikasi){
        try {
            String sqlUbah = "UPDATE tb_suratmasuk SET no_agenda = ?, nomor_surat = ?, tanggal_surat = ?, "
                           + "tanggal_terima = ?, sumber_surat = ?, perihal = ?, id_admin = ?, id_klasifikasi = ? "
                           + "WHERE id_suratmasuk = ?";
            
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, noAgenda);
            ubah.setString(2, noSurat);
            ubah.setString(3, tglSurat);
            ubah.setString(4, tglTerima);
            ubah.setString(5, sumber);
            ubah.setString(6, perihal);
            ubah.setInt(7, idAdmin);
            ubah.setInt(8, idKlasifikasi);
            ubah.setInt(9, id); // WHERE clause
            
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
            this.validasi = false; // Berhasil
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Ubah Gagal: " + e.getMessage());
            this.validasi = true; // Gagal
        }
    }
    
    /**
     * == DELETE ==
     * Method hapus (PreparedStatement)
     */
    public void hapusSuratMasukPST(int id) {
        try {
            String sqlHapus = "DELETE FROM tb_suratmasuk WHERE id_suratmasuk = ?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setInt(1, id);
            
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
            this.validasi = false; // Berhasil
        } catch (Exception e) {
            // Cek jika error karena Foreign Key
            if (e.getMessage().contains("foreign key constraint fails")) {
                 JOptionPane.showMessageDialog(null, "Hapus Gagal: Surat ini terhubung ke data Disposisi.\nHapus data disposisi terkait terlebih dahulu.");
            } else {
                 JOptionPane.showMessageDialog(null, "Hapus Gagal: " + e.getMessage());
            }
            this.validasi = true; // Gagal
        }
    }
}
    

