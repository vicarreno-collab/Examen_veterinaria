/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import DAO.MascotaDAO;
import DAO.MascotaDAOMySQL;
import javax.swing.JComboBox;
import javax.swing.JTable;
import model.Mascota;
/**
 *
 * @author vicen
 */
public class MascotaRepository {
    
    private final MascotaDAO mascotaDAO;

    public MascotaRepository(MascotaDAO mascotaDAO) {
        this.mascotaDAO = mascotaDAO;
    }

    public MascotaRepository() {
        this(new MascotaDAOMySQL());
    }

    public void selectMascotas() {
        mascotaDAO.selectMascotas();
    }

    public String selectIdMascota(int idBuscado) {
        return mascotaDAO.selectIdMascota(idBuscado);
    }

    public Mascota buscarObjetoMascota(int idBuscado) {
        return mascotaDAO.buscarObjetoMascota(idBuscado);
    }

    public String insertMascota(Mascota m) {
        return mascotaDAO.insertMascota(m);
    }

    public String actualizarMascota(Mascota m) {
        return mascotaDAO.actualizarMascota(m);
    }

    public String borraPorIdMascota(int idBuscado) {
        return mascotaDAO.borraPorIdMascota(idBuscado);
    }

    public void listarMascotas(JTable tabla) {
        mascotaDAO.listarMascotas(tabla);
    }

    public void cargarComboMascotas(JComboBox<String> combo) {
        mascotaDAO.cargarComboMascotas(combo);
    }
    
    public int obtenerIdMascotaPorNombre(String nombre) {
        return mascotaDAO.obtenerIdMascotaPorNombre(nombre);
    }
}
