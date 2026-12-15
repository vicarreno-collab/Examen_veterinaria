/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DAO;

import javax.swing.JComboBox;
import javax.swing.JTable;
import model.Mascota;

/**
 *
 * @author Gamer
 */
public interface MascotaDAO {
    
    void selectMascotas();
    String selectIdMascota(int idBuscado);
    Mascota buscarObjetoMascota(int idBuscado);
    String insertMascota(Mascota m);
    String actualizarMascota(Mascota m);
    String borraPorIdMascota(int idBuscado);
    void listarMascotas(JTable tabla);
    void cargarComboMascotas(JComboBox<String> combo);
    int obtenerIdMascotaPorNombre(String nombre);
}
