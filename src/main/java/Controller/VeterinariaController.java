/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.util.ArrayList;
import javax.swing.JComboBox;
import javax.swing.JTable;
import model.Atencion;
import model.Dueno;
import model.Mascota;
import repository.AtencionRepository;
import repository.DuenoRepository;
import repository.MascotaRepository;
/**
 *
 * @author vicen
 */
public class VeterinariaController {
    
    private final DuenoRepository duenoRepository;
    private final MascotaRepository mascotaRepository;
    private final AtencionRepository atencionRepository;
    
    public VeterinariaController(
            DuenoRepository duenoRepository,
            MascotaRepository mascotaRepository,
            AtencionRepository atencionRepository) {
        this.duenoRepository = duenoRepository;
        this.mascotaRepository = mascotaRepository;
        this.atencionRepository = atencionRepository;
    }
    
    // dueños
    public ArrayList<Dueno> listarDuenos() {
        return duenoRepository.listarDuenos();
    }

    public Dueno buscarDuenoPorId(int idBuscado) {
        return duenoRepository.buscarDuenoPorId(idBuscado);
    }

    public String registrarDueno(Dueno d) {
        return duenoRepository.insertDueno(d);
    }

    public String actualizarDueno(Dueno d) {
        return duenoRepository.actualizarDueno(d);
    }

    public String eliminarDuenoPorId(int idBuscado) {
        return duenoRepository.borraPorIdDueno(idBuscado);
    }

    // mascota
    public ArrayList<Mascota> listarMascotas() {
        return mascotaRepository.listarMascotas();
    }

    public Mascota buscarMascotaPorId(int idBuscado) {
        return mascotaRepository.buscarMascotaPorId(idBuscado);
    }

    public String registrarMascota(Mascota m) {
        return mascotaRepository.insertMascota(m);
    }

    public String actualizarMascota(Mascota m) {
        return mascotaRepository.actualizarMascota(m);
    }

    public String eliminarMascotaPorId(int idBuscado) {
        return mascotaRepository.borraPorIdMascota(idBuscado);
    }

    // atenciones
    public ArrayList<Atencion> listarAtenciones() {
        return atencionRepository.listarAtenciones();
    }

    public Atencion buscarAtencionPorId(int idBuscado) {
        return atencionRepository.buscarAtencionPorId(idBuscado);
    }

    public String registrarAtencion(Atencion a) {
        return atencionRepository.insertAtencion(a);
    }

    public String actualizarAtencion(Atencion a) {
        return atencionRepository.actualizarAtencion(a);
    }

    public String eliminarAtencionPorId(int idBuscado) {
        return atencionRepository.borraPorIdAtencion(idBuscado);
    }
    
     public int calcularTotalAtendido() {
        return atencionRepository.calcularTotalAtendido();
    }

    public int calcularTotalAtendido(int idMascota) {
        return atencionRepository.calcularTotalAtendido(idMascota);
    }
}
