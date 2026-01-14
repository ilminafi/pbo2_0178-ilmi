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


public class crudDisposisi {
    private String database = "pbo_2310010178"; //
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/"+database;
    private Connection koneksiDB;
    
    public boolean validasi = false; 
    
    public crudDisposisi (){
        try {
            Driver driverkoneksi = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverkoneksi);
            koneksiDB = DriverManager.getConnection(url,username,password);
            System.out.println("Koneksi 'crudDisposisi' Berhasil!");
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, "Koneksi Gagal:\n"+e.getMessage());
        }
    }

    // Mengikuti logika loadData dinamis Anda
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
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Load Data Gagal: " + e.getMessage());
        }
    }

    // Method Simpan khusus tb_disposisi
    public void simpanDisposisiPST(int idSurat, int idBagian, String catatan, String tgl, String baca){
        try {
            // Karena tb_disposisi menggunakan Auto Increment, 
            // kita tidak perlu cek PK manual seperti di crudKeluar kecuali Anda ingin input ID manual.
            
            String sql = "INSERT INTO tb_disposisi (id_suratmasuk, id_bagian, catatan, tgl_disposisi, baca) "
                       + "VALUES (?, ?, ?, ?, ?)"; //
            
            PreparedStatement perintah = koneksiDB.prepareStatement(sql);
            perintah.setInt(1, idSurat);
            perintah.setInt(2, idBagian);
            perintah.setString(3, catatan);
            perintah.setString(4, tgl);
            perintah.setString(5, baca);
            
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Disposisi Berhasil Disimpan!");
            this.validasi = false; 
            
        } catch(Exception e){
            JOptionPane.showMessageDialog(null, "Simpan Gagal: " + e.getMessage());
            this.validasi = true; 
        }
    }

    public void ubahDisposisiPST(int idDisposisi, int idSurat, int idBagian, String catatan, String tgl, String baca){
        try {
            String sqlUbah = "UPDATE tb_disposisi SET id_suratmasuk = ?, id_bagian = ?, catatan = ?, "
                           + "tgl_disposisi = ?, baca = ? WHERE id_disposisi = ?";
            
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setInt(1, idSurat);
            ubah.setInt(2, idBagian);
            ubah.setString(3, catatan);
            ubah.setString(4, tgl);
            ubah.setString(5, baca);
            ubah.setInt(6, idDisposisi); 
            
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
            this.validasi = false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Ubah Gagal: " + e.getMessage());
            this.validasi = true;
        }
    }

    public void hapusDisposisiPST(int idDisposisi) {
        try {
            String sqlHapus = "DELETE FROM tb_disposisi WHERE id_disposisi = ?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setInt(1, idDisposisi);
            
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
            this.validasi = false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Hapus Gagal: " + e.getMessage());
            this.validasi = true;
        }
    }
}