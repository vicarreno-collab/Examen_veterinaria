/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import static Controller.Conexion.conectar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import model.Gato;
import model.Mascota;
import model.Perro;

/**
 *
 * @author vicen
 */
public class MascotaDAOMySQL implements MascotaDAO {
    
    @Override
    public ArrayList<Mascota> listarMascotas() {
        ArrayList<Mascota> lista = new ArrayList<>();
        String sql = "SELECT id_mascota, nombre, especie, raza, edad, peso, tamano, interior, id_dueno FROM mascotas";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id_mascota");
                String nombre = rs.getString("nombre");
                String especie = rs.getString("especie");
                int edad = rs.getInt("edad");
                double peso = rs.getDouble("peso");
                int idDueno = rs.getInt("id_dueno");

                
                if ("Perro".equals(especie)) {
                    String raza = rs.getString("raza");
                    String tamano = rs.getString("tamano");
                    lista.add(new Perro(id, nombre, especie, edad, peso, idDueno, raza, tamano));
                } else {
                    boolean interior = rs.getBoolean("interior");
                    lista.add(new Gato(id, nombre, especie, edad, peso, idDueno, interior));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al listar mascotas: " + e.getMessage());
        }
        return lista;
    }
    
    @Override
    public Mascota buscarMascotaPorId(int idBuscado) {
        String sql = "SELECT id_mascota, nombre, especie, raza, edad, peso, tamano, interior, id_dueno FROM mascotas WHERE id_mascota = ?";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, idBuscado);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("id_mascota");
                    String nombre = rs.getString("nombre");
                    String especie = rs.getString("especie");
                    int edad = rs.getInt("edad");
                    double peso = rs.getDouble("peso");
                    int idDueno = rs.getInt("id_dueno");

                    if ("Perro".equals(especie)) {
                        String raza = rs.getString("raza");
                        String tamano = rs.getString("tamano");
                        return new Perro(id, nombre, especie, edad, peso, idDueno, raza, tamano);
                    } else {
                        boolean interior = rs.getBoolean("interior");
                        return new Gato(id, nombre, especie, edad, peso, idDueno, interior);
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("Error en buscarMascotaPorId: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public String insertMascota(Mascota m) {
        String sql = "INSERT INTO mascotas (nombre, especie, raza, edad, peso, tamano, interior, id_dueno) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, m.getNombre());
            pstmt.setString(2, m.getEspecie());


            if (m instanceof Perro p) {
                pstmt.setString(3, p.getRaza());
                pstmt.setInt(4, p.getEdad());
                pstmt.setDouble(5, p.getPeso());
                pstmt.setString(6, p.getTamano());
                pstmt.setNull(7, Types.TINYINT); 

            } else if (m instanceof Gato g) {
                pstmt.setNull(3, Types.VARCHAR);
                pstmt.setInt(4, g.getEdad());
                pstmt.setDouble(5, g.getPeso());
                pstmt.setNull(6, Types.VARCHAR);
                pstmt.setBoolean(7, g.getInterior());
            }

            pstmt.setInt(8, m.getIdDueno());

            int filasAfectadas = pstmt.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Registro insertado correctamente: " + m.getNombre());
                return "Mascota registrada con éxito: " + m.getNombre() + " (" + m.getEspecie() + ")";
            }

        } catch (SQLException e) {
            System.err.println("Error en insertMascota: " + e.getMessage());
            return "Error al registrar mascota: " + e.getMessage();
        }

        return "No se pudo insertar el registro";
    }
    
    @Override
    public String actualizarMascota(Mascota m) {
        String sql = "UPDATE mascotas SET nombre = ?, especie = ?, raza = ?, edad = ?, peso = ?, tamano = ?, interior = ?, id_dueno = ? WHERE id_mascota = ?";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, m.getNombre());
            pstmt.setString(2, m.getEspecie());

            if (m instanceof Perro p) {
                pstmt.setString(3, p.getRaza());
                pstmt.setInt(4, p.getEdad());
                pstmt.setDouble(5, p.getPeso());
                pstmt.setString(6, p.getTamano());
                pstmt.setNull(7, Types.TINYINT);
            } else if (m instanceof Gato g) {
                pstmt.setNull(3, Types.VARCHAR);
                pstmt.setInt(4, g.getEdad());
                pstmt.setDouble(5, g.getPeso());
                pstmt.setNull(6, Types.VARCHAR);
                pstmt.setBoolean(7, g.getInterior());
            }

            pstmt.setInt(8, m.getIdDueno());
            pstmt.setInt(9, m.getIdMascota());

            int filasAfectadas = pstmt.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Registro con ID " + m.getIdMascota() + " actualizado.");
                return "Registro Actualizado";
            } else {
                System.out.println("No se encontró ningún registro con el ID " + m.getIdMascota());
            }

        } catch (SQLException e) {
            System.err.println("Error en actualizarMascota: " + e.getMessage());
            return "Error al actualizar el registro: " + e.getMessage();
        }

        return "No se han encontrado registros con ese ID";
    }
    
    @Override
    public String borraPorIdMascota(int idBuscado) {
        String sql = "DELETE FROM mascotas WHERE id_mascota = ?";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, idBuscado);
            int filasAfectadas = pstmt.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Registro con ID " + idBuscado + " eliminado.");
                return "Registro Eliminado";
            } else {
                System.out.println("No se encontró ningún registro con el ID " + idBuscado);
            }

        } catch (SQLException e) {
            System.err.println("Error en borraPorIdMascota: " + e.getMessage());
            return "Error al eliminar el registro: " + e.getMessage();
        }

        return "No se han encontrado registros con ese ID";
    }
    
}
