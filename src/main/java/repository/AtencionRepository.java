/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import DAO.AtencionDAO;
import DAO.AtencionDAOMySQL;
import javax.swing.JTable;
import model.Atencion;
/**
 *
 * @author vicen
 */
public class AtencionRepository {
    
    private final AtencionDAO atencionDAO;

    public AtencionRepository(AtencionDAO atencionDAO) {
        this.atencionDAO = atencionDAO;
    }

    public AtencionRepository() {
        this(new AtencionDAOMySQL());
    }

    public void selectAtenciones() {
        atencionDAO.selectAtenciones();
    }

    public String selectIdAtencion(int idBuscado) {
        return atencionDAO.selectIdAtencion(idBuscado);
    }

    public String insertAtencion(Atencion a) {
        return atencionDAO.insertAtencion(a);
    }

    public String actualizarAtencion(Atencion a) {
        return atencionDAO.actualizarAtencion(a);
    }

    public String borraPorIdAtencion(int idBuscado) {
        return atencionDAO.borraPorIdAtencion(idBuscado);
    }

    public void listarAtenciones(JTable tabla) {
        atencionDAO.listarAtenciones(tabla);
    }

    public int calcularTotalAtendido() {
        return atencionDAO.calcularTotalAtendido();
    }
}
