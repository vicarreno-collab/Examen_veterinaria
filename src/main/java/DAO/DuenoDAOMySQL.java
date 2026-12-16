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
import java.util.ArrayList;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import model.Dueno;

/**
 *
 * @author vicen
 */
public class DuenoDAOMySQL implements DuenoDAO {
    
    
    @Override
    public ArrayList<Dueno> listarDuenos() {
        ArrayList<Dueno> lista = new ArrayList<>();
        String sql = "SELECT id_duenos, rut, nombre, telefono, correo FROM duenos";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id_duenos");
                String rut = rs.getString("rut");
                String nombre = rs.getString("nombre");
                String telefono = rs.getString("telefono");
                String correo = rs.getString("correo");

                Dueno d = new Dueno(id, rut, nombre, telefono, correo);
                lista.add(d);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar dueños: " + e.getMessage());
        }
        return lista;
    }
    
    
    @Override
    public Dueno buscarDuenoPorId(int idBuscado) {
        String sql = "SELECT id_duenos, rut, nombre, telefono, correo FROM duenos WHERE id_duenos = ?";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, idBuscado);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("id_duenos");
                    String rut = rs.getString("rut");
                    String nombre = rs.getString("nombre");
                    String telefono = rs.getString("telefono");
                    String correo = rs.getString("correo");

                    return new Dueno(id, rut, nombre, telefono, correo);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error en buscarDuenoPorId: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public String insertDueno(Dueno d) {
        String sql = "INSERT INTO duenos (rut, nombre, telefono, correo) VALUES (?, ?, ?, ?)";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, d.getRut());
            pstmt.setString(2, d.getNombre());
            pstmt.setString(3, d.getTelefono());
            pstmt.setString(4, d.getCorreo());

            int filasAfectadas = pstmt.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Registro insertado correctamente: " + d.getNombre());
                return "Dueño registrado con éxito: " + d.getNombre() + " (" + d.getRut() + ")";
            }

        } catch (SQLException e) {
            System.err.println("Error en insertDueno: " + e.getMessage());
            return "Error al registrar dueño: " + e.getMessage();
        }

        return "No se pudo insertar el registro";
    }
    
    @Override
    public String actualizarDueno(Dueno d) {
        String sql = "UPDATE duenos SET rut = ?, nombre = ?, telefono = ?, correo = ? WHERE id_duenos = ?";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, d.getRut());
            pstmt.setString(2, d.getNombre());
            pstmt.setString(3, d.getTelefono());
            pstmt.setString(4, d.getCorreo());
            pstmt.setInt(5, d.getIdDueno()); 

            int filasAfectadas = pstmt.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Registro con ID " + d.getIdDueno() + " actualizado.");
                return "Registro Actualizado";
            } else {
                System.out.println("No se encontró ningún registro con el ID " + d.getIdDueno());
            }

        } catch (SQLException e) {
            System.err.println("Error en actualizarDueno: " + e.getMessage());
            return "Error al actualizar el registro: " + e.getMessage();
        }

        return "No se han encontrado registros con ese ID";
    }
    
    @Override
    public String borraPorIdDueno(int idBuscado) {
        String sql = "DELETE FROM duenos WHERE id_duenos = ?";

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
            System.err.println("Error en borraPorIdDueno: " + e.getMessage());
            return "Error al eliminar el registro: " + e.getMessage();
        }

        return "No se han encontrado registros con ese ID";
    }
    
}

