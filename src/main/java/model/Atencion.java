/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author vicen
 */
public class Atencion {
    private int idAtenciones;
    private String motivo;
    private String diagnostico;
    private int valor;
    private int idMascota;
    private String createdAt;
    
    private Mascota mascota;

    public Atencion() {
    }

    public Atencion(int idAtenciones, String motivo, String diagnostico, int valor, int idMascota, String createdAt) {
        this.idAtenciones = idAtenciones;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
        this.valor = valor;
        this.idMascota = idMascota;
        this.createdAt = createdAt;
    }
    
    public Atencion(String motivo, String diagnostico, Mascota mascota) {
        this.motivo = motivo;
        this.diagnostico = diagnostico;
        setMascota(mascota);
        this.valor = calcularValor();
    }
    
    public int calcularValor() {
        if (mascota == null) {
            return 0;
        }
        return mascota.calcularCostoConsulta();
    }

    public int getIdAtenciones() {
        return idAtenciones;
    }

    public void setIdAtenciones(int idAtenciones) {
        this.idAtenciones = idAtenciones;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public int getIdMascota() {
        return idMascota;
    }

    public void setIdMascota(int idMascota) {
        this.idMascota = idMascota;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
        if (mascota != null) {
            this.idMascota = mascota.getIdMascota();
        }
    }

    @Override
    public String toString() {
        return "Atencion{" + "idAtenciones=" + idAtenciones + ", motivo=" + motivo + ", diagnostico=" + diagnostico + ", valor=" + valor + ", idMascota=" + idMascota + ", createdAt=" + createdAt + '}';
    }
    
    
    
}
