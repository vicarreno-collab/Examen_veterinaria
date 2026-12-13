/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author vicen
 */
public class Gato extends Mascota {
    private boolean interior;

    public Gato() {
    }

    public Gato(int idMascota, String nombre, String especie, int edad, double peso, int idDueno,boolean interior) {
        super(idMascota, nombre, especie, edad, peso, idDueno);
        this.interior = interior;
    }

    public boolean getInterior() {
        return interior;
    }

    public void setInterior(boolean interior) {
        this.interior = interior;
    }

    @Override
    public String toString() {
        return super.toString () + "Gato{" + "interior=" + interior + '}';
    }
    
    @Override
    public int calcularCostoConsulta() {
        if (interior) {
            return 12000;
        } else {
            return 18000;
        }
    }
     
    @Override
    public String obtenerDetalle() {
        return "Solo interior: " + (interior ? "Sí" : "No");
    }
    
    
}
