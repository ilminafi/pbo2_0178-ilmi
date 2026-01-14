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
public class crudKeluar {
    private String database = "pbo_2310010178";
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/"+database;
    private Connection koneksiDB;
    
    // Variabel untuk validasi
    public boolean validasi = false; 
    
    // Constructor untuk koneksi database
    public crudKeluar (){
        try {
            Driver driverkoneksi = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverkoneksi);
            koneksiDB = DriverManager.getConnection(url,username,password);
            System.out.println("Koneksi 'crudKeluar' ke 'pbo_2310010178' Berhasil!");
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, "Koneksi crudKeluar Gagal:\n"+e.getMessage());
        }
    }
    public void loadData(JTable tabel, String sql){
        try {
            Statement perintah = koneksiDB.createStatement();
            ResultSet ds = perintah.executeQuery(sql);
            ResultSetMetaData data = ds.getMetaData();
            int kolom = data.getColumnCount();
            DefaultTableModel model = new DefaultTableModel();
            
            // Membuat header kolom dinamis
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
                tabel.setDefaultEditor(col_class, null); 
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Load Data Gagal: " + e.getMessage());
        }
    }
    public void simpanSuratKeluarPST(int id, String tglSurat, String pengolah, String tujuan, String perihal, String noSurat, int idAdmin, int idKlas){
        try {
            // 1. Cek Primary Key (id_suratkeluar)
            String cekPK = "SELECT * FROM tb_suratkeluar WHERE id_suratkeluar = ?";
            PreparedStatement psCekPK = koneksiDB.prepareStatement(cekPK);
            psCekPK.setInt(1, id);
            ResultSet rsPK = psCekPK.executeQuery();
            
            if (rsPK.next()){
                JOptionPane.showMessageDialog(null, "ID Surat Keluar " + id + " sudah ada.");
                this.validasi = true; // Gagal
                return;
            }
            
            // 2. Cek Unique Key (nomor_surat)
            String cekUK = "SELECT * FROM tb_suratkeluar WHERE nomor_surat = ?";
            PreparedStatement psCekUK = koneksiDB.prepareStatement(cekUK);
            psCekUK.setString(1, noSurat);
            ResultSet rsUK = psCekUK.executeQuery();
            
            if (rsUK.next()){
                JOptionPane.showMessageDialog(null, "No. Surat " + noSurat + " sudah terdaftar.");
                this.validasi = true; // Gagal
                return;
            }

            // 3. Jika aman, lakukan INSERT
            String sql = "INSERT INTO tb_suratkeluar (id_suratkeluar, tanggal_surat, pengolah, tujuan_surat, perihal, nomor_surat, id_admin, id_klasifikasi) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            
            PreparedStatement perintah = koneksiDB.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.setString(2, tglSurat);
            perintah.setString(3, pengolah);
            perintah.setString(4, tujuan);
            perintah.setString(5, perihal);
            perintah.setString(6, noSurat);
            perintah.setInt(7, idAdmin);
            perintah.setInt(8, idKlas);
            
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Surat Keluar Berhasil Disimpan!");
            this.validasi = false; // Berhasil
            
        } catch(Exception e){
            JOptionPane.showMessageDialog(null, "Simpan Gagal: " + e.getMessage());
            this.validasi = true; // Gagal
        }
    }
    public void ubahSuratKeluarPST(int id, String tglSurat, String pengolah, String tujuan, String perihal, String noSurat, int idAdmin, int idKlas){
        try {
            String sqlUbah = "UPDATE tb_suratkeluar SET tanggal_surat = ?, pengolah = ?, tujuan_surat = ?, "
                           + "perihal = ?, nomor_surat = ?, id_admin = ?, id_klasifikasi = ? "
                           + "WHERE id_suratkeluar = ?";
            
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, tglSurat); 
            ubah.setString(2, pengolah);
            ubah.setString(3, tujuan);
            ubah.setString(4, perihal);
            ubah.setString(5, noSurat);
            ubah.setInt(6, idAdmin);
            ubah.setInt(7, idKlas);
            ubah.setInt(8, id); // WHERE clause
            
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
            this.validasi = false; // Berhasil
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Ubah Gagal: " + e.getMessage());
            this.validasi = true; // Gagal
        }
    }
    public void hapusSuratKeluarPST(int id) {
        try {
            String sqlHapus = "DELETE FROM tb_suratkeluar WHERE id_suratkeluar = ?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setInt(1, id);
            
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
            this.validasi = false; // Berhasil
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Hapus Gagal: " + e.getMessage());
            this.validasi = true; // Gagal
        }
    }
}
    

