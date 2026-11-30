/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Main;
import Model.ModelMahasiswa;
import Controller.ControllerMahasiswa;
import View.ViewMahasiswa;
/**
 *
 * @author michaelarhdyn
 */
public class Main {

    public static void main(String[] args) {
        ModelMahasiswa michael = new ModelMahasiswa("Michael Aristyo Rahadiyan", "50423767", "4IA01");
        System.out.println("============================");
        System.out.println("Data Mahasiswa");
        System.out.println("============================");
        
        System.out.println("Nama:" + michael.getNama());
        System.out.println("NPM:" + michael.getNpm());
        System.out.println("Kelas:" + michael.getKelas());
        
        java.awt.EventQueue.invokeLater(() -> {
            ViewMahasiswa view = new ViewMahasiswa();
            new ControllerMahasiswa(view);
            view.tampilkan();
        });
    }
}
