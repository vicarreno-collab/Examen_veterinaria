/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DAO;

import java.util.ArrayList;
import javax.swing.JComboBox;
import javax.swing.JTable;
import model.Dueno;

/**
 *
 * @author Gamer
 */
public interface DuenoDAO {
    
    ArrayList<Dueno> listarDuenos();
    Dueno buscarDuenoPorId(int idBuscado);
    String insertDueno(Dueno d);
    String actualizarDueno(Dueno d);
    String borraPorIdDueno(int idBuscado);
    
}
