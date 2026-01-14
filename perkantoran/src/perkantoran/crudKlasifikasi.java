/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perkantoran;

import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author ilmif
 */
public class crudKlasifikasi {
    private String database = "pbo_2310010178"; //
    private String url = "jdbc:mysql://localhost/" + database;
    private Connection koneksiDB;
    public boolean validasi = false;

    public crudKlasifikasi() {
        try {
            // Membuka koneksi mandiri
            koneksiDB = DriverManager.getConnection(url, "root", "");
            System.out.println("Koneksi 'crudKlasifikasi' Berhasil!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Koneksi Gagal: " + e.getMessage());
        }
    }
    public void loadData(JTable tabel, String sql) {
        try {
            Statement perintah = koneksiDB.createStatement();
            ResultSet ds = perintah.executeQuery(sql);
            ResultSetMetaData data = ds.getMetaData();
            int kolom = data.getColumnCount();
            DefaultTableModel model = new DefaultTableModel();

            for (int i = 1; i <= kolom; i++) {
                model.addColumn(data.getColumnName(i));
            }

            while (ds.next()) {
                Object[] baris = new Object[kolom];
                for (int j = 1; j <= kolom; j++) {
                    baris[j - 1] = ds.getObject(j);
                }
                model.addRow(baris);
            }
            tabel.setModel(model);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Load Data Gagal: " + e.getMessage());
        }
    }
    public void simpanKlasifikasi(String id, String nama) {
        try {
            String sql = "INSERT INTO tb_klasifikasi (id_klasifikasi, nama_klasifikasi) VALUES (?, ?)"; //
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setString(1, id);
            ps.setString(2, nama);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Klasifikasi Berhasil Disimpan!");
            this.validasi = false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Simpan Gagal: " + e.getMessage());
            this.validasi = true;
        }
    }

    public void ubahKlasifikasi(String id, String nama) {
        try {
            String sql = "UPDATE tb_klasifikasi SET nama_klasifikasi=? WHERE id_klasifikasi=?"; //
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setString(1, nama);
            ps.setString(2, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Berhasil Diubah!");
            this.validasi = false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Ubah Gagal: " + e.getMessage());
            this.validasi = true;
        }
    }

    public void hapusKlasifikasi(String id) {
        try {
            String sql = "DELETE FROM tb_klasifikasi WHERE id_klasifikasi=?"; //
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setString(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus!");
            this.validasi = false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Hapus Gagal: " + e.getMessage());
            this.validasi = true;
        }
    }
}
