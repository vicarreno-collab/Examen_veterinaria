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
    public void selectMascotas() {
        String sql = "SELECT id_mascota, nombre, especie, edad, peso, id_dueno FROM mascotas";

        try (Connection con = conectar();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("--- TODOS LOS REGISTROS DE MASCOTAS ---");
            while (rs.next()) {
                int id = rs.getInt("id_mascota");
                String nombre = rs.getString("nombre");
                String especie = rs.getString("especie");
                int edad = rs.getInt("edad");
                double peso = rs.getDouble("peso");

                System.out.println("ID: " + id + " | Nombre: " + nombre + " | Especie: " + especie + " | Edad: " + edad + " | Peso: " + peso);
            }

        } catch (SQLException e) {
            System.err.println("Error en selectMascotas: " + e.getMessage());
        }
    }
    
    
    @Override
    public String selectIdMascota(int idBuscado) {
        String sql = "SELECT id_mascota, nombre, especie, raza, edad, peso, tamano, interior, id_dueno FROM mascotas WHERE id_mascota = ?";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, idBuscado);

            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("--- RESULTADO DE BÚSQUEDA (ID: " + idBuscado + ") ---");
                if (rs.next()) {
                    int id = rs.getInt("id_mascota");
                    String nombre = rs.getString("nombre");
                    String especie = rs.getString("especie");
                    int edad = rs.getInt("edad");
                    double peso = rs.getDouble("peso");

                    System.out.println("ID: " + id + " | Nombre: " + nombre + " | Especie: " + especie + " | Edad: " + edad + " | Peso: " + peso);
                    return "ID: " + id + " | Nombre: " + nombre + " | Especie: " + especie + " | Edad: " + edad;
                } else {
                    System.out.println("No se encontró ningún registro con el ID " + idBuscado);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error en selectIdMascota: " + e.getMessage());
        }
        return "No se han encontrado registro con ese ID";
    }
    
   
    @Override
    public Mascota buscarObjetoMascota(int idBuscado) {
        String sql = "SELECT id_mascota, nombre, especie, raza, edad, peso, tamano, interior, id_dueno FROM mascotas WHERE id_mascota = ?";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, idBuscado);

            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("--- RESULTADO DE BÚSQUEDA (ID: " + idBuscado + ") ---");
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
                        
                        System.out.println("ID: " + id + " | Nombre: " + nombre + " | Especie: " + especie + " | Raza: " + raza);
                        return new Perro(id, nombre, especie, edad, peso, idDueno, raza, tamano);
                    } else {
                        boolean interior = rs.getBoolean("interior");
                        
                        System.out.println("ID: " + id + " | Nombre: " + nombre + " | Especie: " + especie + " | Interior: " + interior);
                        return new Gato(id, nombre, especie, edad, peso, idDueno, interior);
                    }
                } else {
                    System.out.println("No se encontró ningún registro con el ID " + idBuscado);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error en buscarObjetoMascota: " + e.getMessage());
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
    
    @Override
    public void listarMascotas(JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);

        String sql = "SELECT id_mascota, nombre, especie, raza, edad, peso, tamano, interior, id_dueno FROM mascotas";
        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Object[] fila = new Object[9];
                fila[0] = rs.getInt("id_mascota");
                fila[1] = rs.getString("nombre");
                fila[2] = rs.getString("especie");
                fila[3] = rs.getString("raza") != null ? rs.getString("raza") : "-";
                fila[4] = rs.getInt("edad");
                fila[5] = rs.getDouble("peso");
                fila[6] = rs.getString("tamano") != null ? rs.getString("tamano") : "-";
                fila[7] = rs.getObject("interior") != null ? (rs.getBoolean("interior") ? "Sí" : "No") : "-";
                fila[8] = rs.getInt("id_dueno");

                modelo.addRow(fila);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar mascotas: " + e.getMessage());
        }
    }
    
    @Override
    public void cargarComboMascotas(JComboBox<String> combo) {
        combo.removeAllItems();
        String sql = "SELECT nombre FROM mascotas";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                combo.addItem(rs.getString("nombre"));
            }

        } catch (SQLException e) {
            System.err.println("Error al cargar combo mascotas: " + e.getMessage());
        }
    }
    
    @Override
    public int obtenerIdMascotaPorNombre(String nombre) {
        String sql = "SELECT id_mascota FROM mascotas WHERE nombre = ?";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, nombre);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id_mascota");
                }
            }

        } catch (SQLException e) {
            System.err.println("Error en obtenerIdMascotaPorNombre: " + e.getMessage());
        }
        return 0;
    }
}
