/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author vicen
 */
public class Perro extends Mascota {
    private String raza;
    private String tamano;

    public Perro() {
    }

    public Perro(int idMascota, String nombre, String especie, int edad, double peso, int idDueno, String raza, String tamano) {
        super(idMascota, nombre, especie, edad, peso, idDueno);
        this.raza = raza;
        this.tamano = tamano;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    @Override
    public String toString() {
        return super.toString() + "Perro{" + "raza=" + raza + ", tamano=" + tamano + '}';
    }
    
    @Override
    public int calcularCostoConsulta() {
        if ("Grande".equalsIgnoreCase(tamano)) {
            return 25000;
        } else if ("Mediano".equalsIgnoreCase(tamano)) {
            return 20000;
        } else {
            return 15000;
        }
    }

    @Override
    public String obtenerDetalle() {
        return "Raza: " + raza + " | Tamaño: " + tamano;
    }
}
