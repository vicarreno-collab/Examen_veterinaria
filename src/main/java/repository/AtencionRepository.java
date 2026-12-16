/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import DAO.AtencionDAO;
import DAO.AtencionDAOMySQL;
import java.util.ArrayList;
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

    public ArrayList<Atencion> listarAtenciones() {
        return atencionDAO.listarAtenciones();
    }

    
    public ArrayList<Atencion> listarAtencionesDeMascota(int idMascota) {
        ArrayList<Atencion> lista = new ArrayList<>();
        for (Atencion a : atencionDAO.listarAtenciones()) {
            if (a.getIdMascota() == idMascota) {
                lista.add(a);
            }
        }
        return lista;
    }

    public Atencion buscarAtencionPorId(int idBuscado) {
        return atencionDAO.buscarAtencionPorId(idBuscado);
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

    public int calcularTotalAtendido() {
        return sumarValores(listarAtenciones());
    }

    public int calcularTotalAtendido(int idMascota) {
        return sumarValores(listarAtencionesDeMascota(idMascota));
    }

    private int sumarValores(ArrayList<Atencion> atenciones) {
        int total = 0;
        for (Atencion a : atenciones) {
            total += a.getValor();
        }
        return total;
    }

}
