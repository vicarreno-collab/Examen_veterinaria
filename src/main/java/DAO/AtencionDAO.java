/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DAO;

import javax.swing.JTable;
import model.Atencion;

/**
 *
 * @author Gamer
 */
public interface AtencionDAO {
    
    void selectAtenciones();
    String selectIdAtencion(int idBuscado);
    String insertAtencion(Atencion a);
    String actualizarAtencion(Atencion a);
    String borraPorIdAtencion(int idBuscado);
    void listarAtenciones(JTable tabla);
    int calcularTotalAtendido();
    
}
