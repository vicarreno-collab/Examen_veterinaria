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
    public void selectDuenos() {
        String sql = "SELECT id_duenos, rut, nombre, telefono, correo FROM duenos";

        try (Connection con = conectar();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("--- TODOS LOS REGISTROS DE DUEÑOS ---");
            while (rs.next()) {
                int id = rs.getInt("id_duenos");
                String rut = rs.getString("rut");
                String nombre = rs.getString("nombre");
                String telefono = rs.getString("telefono");
                String correo = rs.getString("correo");

                System.out.println("ID: " + id + " | RUT: " + rut + " | Nombre: " + nombre + " | Tel: " + telefono + " | Correo: " + correo);
            }

        } catch (SQLException e) {
            System.err.println("Error en selectDuenos: " + e.getMessage());
        }
    }
    
    @Override
    public String selectIdDueno(int idBuscado) {
        String sql = "SELECT id_duenos, rut, nombre, telefono, correo FROM duenos WHERE id_duenos = ?";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, idBuscado);

            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("--- RESULTADO DE BÚSQUEDA DUEÑO (ID: " + idBuscado + ") ---");
                if (rs.next()) {
                    int id = rs.getInt("id_duenos");
                    String rut = rs.getString("rut");
                    String nombre = rs.getString("nombre");
                    String telefono = rs.getString("telefono");
                    String correo = rs.getString("correo");

                    System.out.println("ID: " + id + " | RUT: " + rut + " | Nombre: " + nombre + " | Tel: " + telefono + " | Correo: " + correo);
                    return "ID: " + id + " | RUT: " + rut + " | Nombre: " + nombre + " | Tel: " + telefono;
                } else {
                    System.out.println("No se encontró ningún dueño con el ID " + idBuscado);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error en selectIdDueno: " + e.getMessage());
        }
        return "No se han encontrado registro con ese ID";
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
    
    @Override
    public void listarDuenos(JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);

        String sql = "SELECT id_duenos, rut, nombre, telefono, correo FROM duenos";
        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Object[] fila = new Object[5];
                fila[0] = rs.getInt("id_duenos");
                fila[1] = rs.getString("rut");
                fila[2] = rs.getString("nombre");
                fila[3] = rs.getString("telefono");
                fila[4] = rs.getString("correo");

                modelo.addRow(fila);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar dueños: " + e.getMessage());
        }
    }
    
    @Override
    public int obtenerIdDuenoPorNombre(String nombre) {
        String sql = "SELECT id_duenos FROM duenos WHERE nombre = ?";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, nombre);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id_duenos");
                }
            }

        } catch (SQLException e) {
            System.err.println("Error en obtenerIdDuenoPorNombre: " + e.getMessage());
        }

        return 0;
    }
    
    @Override
    public void cargarComboDuenos(JComboBox<String> combo) {
        combo.removeAllItems(); 
        String sql = "SELECT id_duenos, nombre FROM duenos";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                String nombre = rs.getString("nombre");
                combo.addItem(nombre);
            }

        } catch (SQLException e) {
            System.err.println("Error al cargar combo dueños: " + e.getMessage());
        }
    }
}

