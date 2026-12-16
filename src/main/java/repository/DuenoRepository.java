/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import DAO.DuenoDAO;
import DAO.DuenoDAOMySQL;
import java.util.ArrayList;
import javax.swing.JComboBox;
import javax.swing.JTable;
import model.Dueno;
/**
 *
 * @author vicen
 */
public class DuenoRepository {
    
    private final DuenoDAO duenoDAO;

    public DuenoRepository(DuenoDAO duenoDAO) {
        this.duenoDAO = duenoDAO;
    }

    public ArrayList<Dueno> listarDuenos() {
        return duenoDAO.listarDuenos();
    }

    public Dueno buscarDuenoPorId(int idBuscado) {
        return duenoDAO.buscarDuenoPorId(idBuscado);
    }

    public String insertDueno(Dueno d) {
        return duenoDAO.insertDueno(d);
    }

    public String actualizarDueno(Dueno d) {
        return duenoDAO.actualizarDueno(d);
    }

    public String borraPorIdDueno(int idBuscado) {
        return duenoDAO.borraPorIdDueno(idBuscado);
    }
}

