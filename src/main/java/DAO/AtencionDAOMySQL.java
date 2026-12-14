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
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import model.Atencion;

/**
 *
 * @author vicen
 */
public class AtencionDAOMySQL implements AtencionDAO  {
    
    @Override
    public void selectAtenciones() {
        String sql = "SELECT id_atenciones, motivo, diagnostico, valor, id_mascota FROM atenciones";

        try (Connection con = conectar();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("--- TODOS LOS REGISTROS DE ATENCIONES ---");
            while (rs.next()) {
                int id = rs.getInt("id_atenciones");
                String motivo = rs.getString("motivo");
                String diagnostico = rs.getString("diagnostico");
                int valor = rs.getInt("valor");

                System.out.println("ID: " + id + " | Motivo: " + motivo + " | Diagnóstico: " + diagnostico + " | Valor: $" + valor);
            }

        } catch (SQLException e) {
            System.err.println("Error en selectAtenciones: " + e.getMessage());
        }
    }
    
    @Override
    public String selectIdAtencion(int idBuscado) {
        String sql = "SELECT id_atenciones, motivo, diagnostico, valor, id_mascota FROM atenciones WHERE id_atenciones = ?";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, idBuscado);

            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("--- RESULTADO DE BÚSQUEDA (ID: " + idBuscado + ") ---");
                if (rs.next()) {
                    int id = rs.getInt("id_atenciones");
                    String motivo = rs.getString("motivo");
                    String diagnostico = rs.getString("diagnostico");
                    int valor = rs.getInt("valor");

                    System.out.println("ID: " + id + " | Motivo: " + motivo + " | Diagnóstico: " + diagnostico + " | Valor: $" + valor);
                    return "ID: " + id + " | Motivo: " + motivo + " | Valor: $" + valor;
                } else {
                    System.out.println("No se encontró ningún registro con el ID " + idBuscado);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error en selectIdAtencion: " + e.getMessage());
        }
        return "No se han encontrado registro con ese ID";
    }
    @Override
    public String insertAtencion(Atencion a) {
        String sql = "INSERT INTO atenciones (motivo, diagnostico, valor, id_mascota) VALUES (?, ?, ?, ?)";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, a.getMotivo());
            pstmt.setString(2, a.getDiagnostico());
            pstmt.setInt(3, a.getValor());
            pstmt.setInt(4, a.getIdMascota());

            int filasAfectadas = pstmt.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Registro insertado correctamente: " + a.getMotivo());
                return "Atención registrada con éxito: " + a.getMotivo() + " ($" + a.getValor() + ")";
            }

        } catch (SQLException e) {
            System.err.println("Error en insertAtencion: " + e.getMessage());
            return "Error al registrar atención: " + e.getMessage();
        }

        return "No se pudo insertar el registro";
    }
    
    @Override
    public String actualizarAtencion(Atencion a) {
        String sql = "UPDATE atenciones SET motivo = ?, diagnostico = ?, valor = ?, id_mascota = ? WHERE id_atenciones = ?";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, a.getMotivo());
            pstmt.setString(2, a.getDiagnostico());
            pstmt.setInt(3, a.getValor());
            pstmt.setInt(4, a.getIdMascota());
            pstmt.setInt(5, a.getIdAtenciones());

            int filasAfectadas = pstmt.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Registro con ID " + a.getIdAtenciones() + " actualizado.");
                return "Registro Actualizado";
            } else {
                System.out.println("No se encontró ningún registro con el ID " + a.getIdAtenciones());
            }

        } catch (SQLException e) {
            System.err.println("Error en actualizarAtencion: " + e.getMessage());
            return "Error al actualizar el registro: " + e.getMessage();
        }

        return "No se han encontrado registros con ese ID";
    }
    @Override
    public String borraPorIdAtencion(int idBuscado) {
        String sql = "DELETE FROM atenciones WHERE id_atenciones = ?";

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
            System.err.println("Error en borraPorIdAtencion: " + e.getMessage());
            return "Error al eliminar el registro: " + e.getMessage();
        }

        return "No se han encontrado registros con ese ID";
    }
    @Override
    public void listarAtenciones(JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);

        String sql = "SELECT id_atenciones, motivo, diagnostico, valor, id_mascota, created_at FROM atenciones";
        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Object[] fila = new Object[6];
                fila[0] = rs.getInt("id_atenciones");
                fila[1] = rs.getString("motivo");
                fila[2] = rs.getString("diagnostico");
                fila[3] = rs.getInt("valor");
                fila[4] = rs.getInt("id_mascota");
                fila[5] = rs.getString("created_at");

                modelo.addRow(fila);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar atenciones: " + e.getMessage());
        }
    }
    @Override
    public int calcularTotalAtendido() {
    String sql = "SELECT SUM(valor) FROM atenciones";
    try (Connection con = conectar();
         Statement stmt = con.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        if (rs.next()) {
            return rs.getInt(1); 
        }

    } catch (SQLException e) {
        System.err.println("Error al calcular total atendido: " + e.getMessage());
    }
    return 0;
}
    
}
