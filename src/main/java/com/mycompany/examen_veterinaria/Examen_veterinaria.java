/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.examen_veterinaria;


import Controller.VeterinariaController;
import DAO.AtencionDAOMySQL;
import DAO.DuenoDAOMySQL;
import DAO.MascotaDAOMySQL;
import repository.AtencionRepository;
import repository.DuenoRepository;
import repository.MascotaRepository;
import view.Examen_Carreno_Medina;
/**
 *
 * @author vicen
 */
public class Examen_veterinaria {

    public static void main(String[] args) {
        DuenoRepository duenoRepository = new DuenoRepository(new DuenoDAOMySQL());
        MascotaRepository mascotaRepository = new MascotaRepository(new MascotaDAOMySQL());
        AtencionRepository atencionRepository = new AtencionRepository(new AtencionDAOMySQL());
        
        VeterinariaController controller = new VeterinariaController(duenoRepository, mascotaRepository, atencionRepository);
        
        Examen_Carreno_Medina ventana = new Examen_Carreno_Medina(controller);
        ventana.setVisible(true);
    }
}
