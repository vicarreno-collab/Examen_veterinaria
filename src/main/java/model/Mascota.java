/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author vicen
 */
public abstract class Mascota implements Calculable{
    
    private int idMascota;
    private String nombre;
    private String especie;
    private int edad;
    private double peso;
    private int idDueno;
    
    
    public abstract String obtenerDetalle();
}
