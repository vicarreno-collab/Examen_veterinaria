/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DAO;

import java.util.ArrayList;
import javax.swing.JTable;
import model.Atencion;

/**
 *
 * @author Gamer
 */
public interface AtencionDAO {
    
    ArrayList<Atencion> listarAtenciones();
    Atencion buscarAtencionPorId(int idBuscado);
    String insertAtencion(Atencion a);
    String actualizarAtencion(Atencion a);
    String borraPorIdAtencion(int idBuscado);
    
}
