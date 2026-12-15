/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DAO;

import javax.swing.JComboBox;
import javax.swing.JTable;
import model.Dueno;

/**
 *
 * @author Gamer
 */
public interface DuenoDAO {
    
    void selectDuenos();
    String selectIdDueno(int idBuscado);
    String insertDueno(Dueno d);
    String actualizarDueno(Dueno d);
    String borraPorIdDueno(int idBuscado);
    void listarDuenos(JTable tabla);
    void cargarComboDuenos(JComboBox<String> combo);
    int obtenerIdDuenoPorNombre(String nombre);
    
}
