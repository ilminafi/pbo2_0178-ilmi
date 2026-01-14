/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package perkantoran;
import form.formMenu;
/**
 *
 * @author ilmif
 */
public class Perkantoran {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                
                // Membuat objek dan menampilkan form Menu Utama Anda
                // Pastikan FormAdmin di sini adalah form yang berisi tombol menu
                new formMenu().setVisible(true);
            }
        });
    }    
}
