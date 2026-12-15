/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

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
    
    public VeterinariaController() {
        this(
                new DuenoRepository(),
                new MascotaRepository(),
                new AtencionRepository()
        );
    }
    
    // dueños
    public void selectDuenos() {
        duenoRepository.selectDuenos();
    }

    public String buscarDuenoPorId(int idBuscado) {
        return duenoRepository.selectIdDueno(idBuscado);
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

    public void listarDuenos(JTable tabla) {
        duenoRepository.listarDuenos(tabla);
    }

    public void cargarComboDuenos(JComboBox<String> combo) {
        duenoRepository.cargarComboDuenos(combo);
    }
    
    public int obtenerIdDuenoPorNombre(String nombre) {
        return duenoRepository.obtenerIdDuenoPorNombre(nombre);
    }

    // mascota
    public void selectMascotas() {
        mascotaRepository.selectMascotas();
    }

    public String buscarMascotaTextoPorId(int idBuscado) {
        return mascotaRepository.selectIdMascota(idBuscado);
    }

    public Mascota buscarMascotaPorId(int idBuscado) {
        return mascotaRepository.buscarObjetoMascota(idBuscado);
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

    public void listarMascotas(JTable tabla) {
        mascotaRepository.listarMascotas(tabla);
    }

    public void cargarComboMascotas(JComboBox<String> combo) {
        mascotaRepository.cargarComboMascotas(combo);
    }
    
    public int obtenerIdMascotaPorNombre(String nombre) {
        return mascotaRepository.obtenerIdMascotaPorNombre(nombre);
    }

    // atenciones
    public void selectAtenciones() {
        atencionRepository.selectAtenciones();
    }

    public String buscarAtencionPorId(int idBuscado) {
        return atencionRepository.selectIdAtencion(idBuscado);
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

    public void listarAtenciones(JTable tabla) {
        atencionRepository.listarAtenciones(tabla);
    }

    public int calcularTotalAtendido() {
        return atencionRepository.calcularTotalAtendido();
    }
}
