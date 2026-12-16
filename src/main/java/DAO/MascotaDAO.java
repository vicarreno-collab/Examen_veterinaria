/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DAO;

import java.util.ArrayList;
import javax.swing.JComboBox;
import javax.swing.JTable;
import model.Mascota;

/**
 *
 * @author Gamer
 */
public interface MascotaDAO {
    
    ArrayList<Mascota> listarMascotas();
    Mascota buscarMascotaPorId(int idBuscado);
    String insertMascota(Mascota m);
    String actualizarMascota(Mascota m);
    String borraPorIdMascota(int idBuscado);
}
