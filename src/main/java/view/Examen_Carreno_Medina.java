/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import Controller.VeterinariaController;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Atencion;
import model.Dueno;
import model.Gato;
import model.Mascota;
import model.Perro;
/**
 *
 * @author vicen
 */
public class Examen_Carreno_Medina extends javax.swing.JFrame {
    
    private final VeterinariaController controller;
    /**
     * Creates new form Examen_Carreño_Medina
     */
    public Examen_Carreno_Medina(VeterinariaController controller) {
        this.controller = controller;
        initComponents();

        combo_tipo_mascota.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Perro", "Gato"}));
        combo_tamaño_p_mascota.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Pequeño", "Mediano", "Grande"}));

        cargarTablaDuenos();
        cargarTablaMascotas();
        cargarTablaAtenciones();
        cargarComboDuenos();
        cargarComboMascotas();
        actualizarTotalAtendido();
        actualizarCostoConsulta();
    }
    
    
    private void cargarTablaDuenos() {
        DefaultTableModel modelo = (DefaultTableModel) tabla_dueño.getModel();
        modelo.setRowCount(0);
        for (Dueno d : controller.listarDuenos()) {
            Object[] fila = new Object[5];
            fila[0] = d.getIdDueno();
            fila[1] = d.getRut();
            fila[2] = d.getNombre();
            fila[3] = d.getTelefono();
            fila[4] = d.getCorreo();
            modelo.addRow(fila);
        }
    }

    private void cargarTablaMascotas() {
        DefaultTableModel modelo = (DefaultTableModel) tabla_mascota.getModel();
        modelo.setRowCount(0);

        for (Mascota m : controller.listarMascotas()) {
            Object[] fila = new Object[9];
            fila[0] = m.getIdMascota();
            fila[1] = m.getNombre();
            fila[2] = m.getEspecie();
            fila[3] = (m instanceof Perro p) ? p.getRaza() : "-";
            fila[4] = m.getEdad();
            fila[5] = m.getPeso();
            fila[6] = m.obtenerDetalle(); 
            fila[7] = (m instanceof Gato g) ? (g.getInterior() ? "Sí" : "No") : "-";
            fila[8] = m.getIdDueno();
            modelo.addRow(fila);
        }
    }

    private void cargarTablaAtenciones() {
        DefaultTableModel modelo = (DefaultTableModel) tabla_atenciones.getModel();
        modelo.setRowCount(0);
        for (Atencion a : controller.listarAtenciones()) {
            Object[] fila = new Object[6];
            fila[0] = a.getIdAtenciones();
            fila[1] = a.getMotivo();
            fila[2] = a.getDiagnostico();
            fila[3] = a.getValor();
            fila[4] = a.getIdMascota();
            fila[5] = a.getCreatedAt();
            modelo.addRow(fila);
        }
    }
    
     private void cargarComboDuenos() {
        combo_dueño_mascota.removeAllItems();
        for (Dueno d : controller.listarDuenos()) {
            combo_dueño_mascota.addItem(d.getIdDueno() + " - " + d.getNombre());
        }
    }

    private void cargarComboMascotas() {
        combo_mascota_atenciones.removeAllItems();
        for (Mascota m : controller.listarMascotas()) {
            combo_mascota_atenciones.addItem(m.getIdMascota() + " - " + m.getNombre());
        }
    }
    
    private int obtenerIdDelCombo(Object item) {
        if (item == null) {
            return 0;
        }
        String texto = item.toString();
        return Integer.parseInt(texto.substring(0, texto.indexOf(" - ")));
    }

    private void actualizarTotalAtendido() {
        total_atendido.setText("Total Atendido: $" + controller.calcularTotalAtendido());
    }

    private void actualizarCostoConsulta() {
        int idMascota = obtenerIdDelCombo(combo_mascota_atenciones.getSelectedItem());
        Mascota m = controller.buscarMascotaPorId(idMascota);
        if (m == null) {
            costo_consulta.setText("Costo de Consulta: -");
        } else {
            costo_consulta.setText("Costo de Consulta: $" + m.calcularCostoConsulta()
                    + "  |  Total de " + m.getNombre() + ": $" + controller.calcularTotalAtendido(idMascota));
        }
    }
    
    public void cargarMascotaEnFormulario(Mascota m) {
        input_actualizar_por_id_m.setText(String.valueOf(m.getIdMascota()));
        input_nombre_mascota.setText(m.getNombre());
        input_edad_mascota.setText(String.valueOf(m.getEdad()));
        input_peso_mascota.setText(String.valueOf(m.getPeso()));
        combo_tipo_mascota.setSelectedItem(m.getEspecie());

        if (m instanceof Perro p) {
            input_raza_p_mascota.setText(p.getRaza());
            combo_tamaño_p_mascota.setSelectedItem(p.getTamano());
        } else if (m instanceof Gato g) {
            input_raza_p_mascota.setText("");
            bulean_interior_g.setSelected(g.getInterior());
        }
        resultado_operacion_mascota.setText("Resultado Operacion: " + m.getNombre() + " cargada, modifica y presiona Actualizar");
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        rut_dueño = new javax.swing.JLabel();
        nombre_dueño = new javax.swing.JLabel();
        Telefono_dueño = new javax.swing.JLabel();
        correo_dueño = new javax.swing.JLabel();
        input_rut_dueño = new javax.swing.JTextField();
        input_nombre_dueño = new javax.swing.JTextField();
        input_telefono_dueño = new javax.swing.JTextField();
        input_correo_dueño = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla_dueño = new javax.swing.JTable();
        resultado_operacion_dueño = new javax.swing.JLabel();
        agregar_dueño = new javax.swing.JButton();
        borrar_id_d = new javax.swing.JLabel();
        input_borrar_id = new javax.swing.JTextField();
        borrar_dueño = new javax.swing.JButton();
        buscar_id_d = new javax.swing.JLabel();
        input_buscar_id = new javax.swing.JTextField();
        buscar_dueño = new javax.swing.JButton();
        actualizar_dueño = new javax.swing.JButton();
        titulo_dueño = new javax.swing.JLabel();
        actualizar_por_id = new javax.swing.JLabel();
        input_actualizar_id_d = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        titulo_mascota = new javax.swing.JLabel();
        tipo_mascota = new javax.swing.JLabel();
        combo_tipo_mascota = new javax.swing.JComboBox<>();
        nombre_mascota = new javax.swing.JLabel();
        edad_mascota = new javax.swing.JLabel();
        peso_mascota = new javax.swing.JLabel();
        dueño_mascota = new javax.swing.JLabel();
        input_nombre_mascota = new javax.swing.JTextField();
        input_edad_mascota = new javax.swing.JTextField();
        input_peso_mascota = new javax.swing.JTextField();
        combo_dueño_mascota = new javax.swing.JComboBox<>();
        tamaño_p_mascota = new javax.swing.JLabel();
        combo_tamaño_p_mascota = new javax.swing.JComboBox<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabla_mascota = new javax.swing.JTable();
        buscar_id_m = new javax.swing.JLabel();
        raza_p_mascota = new javax.swing.JLabel();
        input_raza_p_mascota = new javax.swing.JTextField();
        input_buscar_id_m = new javax.swing.JTextField();
        buscar_mascota = new javax.swing.JButton();
        agregar_mascota = new javax.swing.JButton();
        actualizar_mascota = new javax.swing.JButton();
        borrar_id_m = new javax.swing.JLabel();
        borrar_mascota = new javax.swing.JButton();
        resultado_operacion_mascota = new javax.swing.JLabel();
        input_borrar_id_m = new javax.swing.JTextField();
        bulean_interior_g = new javax.swing.JRadioButton();
        actualizar_por_id_m = new javax.swing.JLabel();
        input_actualizar_por_id_m = new javax.swing.JTextField();
        ver_detalle_masc = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        titulo_atenciones = new javax.swing.JLabel();
        titulo_tabla = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tabla_atenciones = new javax.swing.JTable();
        jLabel22 = new javax.swing.JLabel();
        mascota_atenciones = new javax.swing.JLabel();
        costo_consulta = new javax.swing.JLabel();
        motivo_atencion = new javax.swing.JLabel();
        diagnostico_atencion = new javax.swing.JLabel();
        resultado_operacion_a = new javax.swing.JLabel();
        total_atendido = new javax.swing.JLabel();
        agregar_atencion = new javax.swing.JButton();
        actualizar_atencion = new javax.swing.JButton();
        borrar_id_a = new javax.swing.JLabel();
        borrar_atencion = new javax.swing.JButton();
        combo_mascota_atenciones = new javax.swing.JComboBox<>();
        input_motivo_atencion = new javax.swing.JTextField();
        input_diagnostico_atencion = new javax.swing.JTextField();
        input_borrar_id_a = new javax.swing.JTextField();
        actualizar_por_id_a = new javax.swing.JLabel();
        input_actualizar_por_id_a = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        rut_dueño.setText("Rut: ");

        nombre_dueño.setText("Nombre: ");

        Telefono_dueño.setText("Telefono: ");

        correo_dueño.setText("Correo: ");

        tabla_dueño.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "RUT", "Nombre", "Telefono", "Correo"
            }
        ));
        jScrollPane1.setViewportView(tabla_dueño);

        resultado_operacion_dueño.setText("Resultado Operacion: ");

        agregar_dueño.setText("Agregar");
        agregar_dueño.addActionListener(this::agregar_dueñoActionPerformed);

        borrar_id_d.setText("Borrar por ID: ");

        borrar_dueño.setText("Borrar");
        borrar_dueño.addActionListener(this::borrar_dueñoActionPerformed);

        buscar_id_d.setText("Buscar por ID:");

        buscar_dueño.setText("Buscar");
        buscar_dueño.addActionListener(this::buscar_dueñoActionPerformed);

        actualizar_dueño.setText("Actualizar");
        actualizar_dueño.addActionListener(this::actualizar_dueñoActionPerformed);

        titulo_dueño.setText("Datos del Dueño");

        actualizar_por_id.setText("Actualizar por ID");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 77, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(rut_dueño, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(nombre_dueño, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(Telefono_dueño, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(input_rut_dueño, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(input_nombre_dueño, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(input_telefono_dueño, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(input_correo_dueño, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(input_borrar_id, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                        .addComponent(actualizar_por_id, javax.swing.GroupLayout.DEFAULT_SIZE, 104, Short.MAX_VALUE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(input_actualizar_id_d, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(77, 77, 77))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(agregar_dueño, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(borrar_id_d, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(correo_dueño, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(actualizar_dueño, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(borrar_dueño, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(titulo_dueño, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(buscar_id_d, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(53, 53, 53)
                        .addComponent(input_buscar_id, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(52, 52, 52)
                        .addComponent(buscar_dueño, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(127, 127, 127))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 614, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(33, 33, 33))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addComponent(resultado_operacion_dueño, javax.swing.GroupLayout.PREFERRED_SIZE, 777, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(titulo_dueño)
                    .addComponent(buscar_id_d)
                    .addComponent(input_buscar_id, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(buscar_dueño, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 453, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(rut_dueño)
                                    .addComponent(input_rut_dueño, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addComponent(nombre_dueño))
                            .addComponent(input_nombre_dueño, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Telefono_dueño)
                            .addComponent(input_telefono_dueño, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(16, 16, 16)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(input_correo_dueño, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(correo_dueño))
                        .addGap(18, 18, 18)
                        .addComponent(agregar_dueño, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(24, 24, 24)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(borrar_id_d)
                            .addComponent(input_borrar_id, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(borrar_dueño, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(49, 49, 49)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(input_actualizar_id_d, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(actualizar_por_id))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(actualizar_dueño, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(resultado_operacion_dueño, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(53, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Dueños", jPanel1);

        titulo_mascota.setText("Datos de Mascota");

        tipo_mascota.setText("Tipo:");

        combo_tipo_mascota.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        nombre_mascota.setText("Nombre: ");

        edad_mascota.setText("Edad:");

        peso_mascota.setText("Peso (kg):");

        dueño_mascota.setText("Dueño: ");

        combo_dueño_mascota.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        tamaño_p_mascota.setText("Tamaño (perro):");

        combo_tamaño_p_mascota.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        tabla_mascota.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Tipo", "Raza", "Edad", "Peso", "Detalle", "Interior", "ID dueño"
            }
        ));
        jScrollPane2.setViewportView(tabla_mascota);

        buscar_id_m.setText("Buscar por ID: ");

        raza_p_mascota.setText("Raza (perro):");

        buscar_mascota.setText("Buscar");
        buscar_mascota.addActionListener(this::buscar_mascotaActionPerformed);

        agregar_mascota.setText("Agregar");
        agregar_mascota.addActionListener(this::agregar_mascotaActionPerformed);

        actualizar_mascota.setText("Actualizar");
        actualizar_mascota.addActionListener(this::actualizar_mascotaActionPerformed);

        borrar_id_m.setText("Borrar por ID: ");

        borrar_mascota.setText("Borrar");
        borrar_mascota.addActionListener(this::borrar_mascotaActionPerformed);

        resultado_operacion_mascota.setText("Resultado Operacion: ");

        bulean_interior_g.setText("Vive solo en interior? (gato)");

        actualizar_por_id_m.setText("Actualizar por ID");

        ver_detalle_masc.setText("Ver Detalle");
        ver_detalle_masc.addActionListener(this::ver_detalle_mascActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(31, 31, 31)
                                .addComponent(titulo_mascota))
                            .addComponent(tipo_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(nombre_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(edad_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(peso_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dueño_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(raza_p_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tamaño_p_mascota)
                            .addComponent(bulean_interior_g, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(21, 21, 21)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(borrar_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(agregar_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(actualizar_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(borrar_id_m, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(actualizar_por_id_m, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(158, 158, 158)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(buscar_id_m, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(input_buscar_id_m, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(buscar_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(28, 28, 28)
                                .addComponent(ver_detalle_masc, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(resultado_operacion_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 448, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 649, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(138, 138, 138)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(input_borrar_id_m, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(input_nombre_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(combo_tipo_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(input_edad_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(input_peso_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(combo_dueño_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(input_raza_p_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(combo_tamaño_p_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(input_actualizar_por_id_m, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(buscar_id_m)
                            .addComponent(input_buscar_id_m, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(buscar_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ver_detalle_masc, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(26, 26, 26)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 455, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(titulo_mascota)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tipo_mascota)
                            .addComponent(combo_tipo_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(nombre_mascota)
                            .addComponent(input_nombre_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(edad_mascota)
                            .addComponent(input_edad_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(peso_mascota)
                            .addComponent(input_peso_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(dueño_mascota)
                            .addComponent(combo_dueño_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(raza_p_mascota)
                            .addComponent(input_raza_p_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tamaño_p_mascota)
                            .addComponent(combo_tamaño_p_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(bulean_interior_g)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(agregar_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(borrar_id_m)
                            .addComponent(input_borrar_id_m, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(borrar_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(actualizar_por_id_m)
                            .addComponent(input_actualizar_por_id_m, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(9, 9, 9)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(resultado_operacion_mascota, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(actualizar_mascota, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24))
        );

        jTabbedPane1.addTab("Mascotas", jPanel2);

        titulo_atenciones.setText("Datos de Atencion");

        titulo_tabla.setText("HISTORIAL DE LA MASCOTA");

        tabla_atenciones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID Atenciones", "Motivo", "Diagnostico", "Valor", "ID Mascota", "Fecha"
            }
        ));
        jScrollPane3.setViewportView(tabla_atenciones);

        mascota_atenciones.setText("Mascota: ");

        costo_consulta.setText("Costo de Consulta: -");

        motivo_atencion.setText("Motivo: ");

        diagnostico_atencion.setText("Diagnostico: ");

        resultado_operacion_a.setText("Resultado Operacion: ");

        total_atendido.setText("Total Atendido: $");

        agregar_atencion.setText("Agregar");
        agregar_atencion.addActionListener(this::agregar_atencionActionPerformed);

        actualizar_atencion.setText("Actualizar");
        actualizar_atencion.addActionListener(this::actualizar_atencionActionPerformed);

        borrar_id_a.setText("Borrar por ID: ");

        borrar_atencion.setText("Borrar");
        borrar_atencion.addActionListener(this::borrar_atencionActionPerformed);

        combo_mascota_atenciones.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        combo_mascota_atenciones.addActionListener(this::combo_mascota_atencionesActionPerformed);

        actualizar_por_id_a.setText("Actualizar por ID");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(titulo_atenciones, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(titulo_tabla, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(316, 316, 316))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap(402, Short.MAX_VALUE)
                .addComponent(total_atendido, javax.swing.GroupLayout.PREFERRED_SIZE, 462, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(228, 228, 228))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(diagnostico_atencion, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 103, Short.MAX_VALUE)
                                        .addComponent(motivo_atencion, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGap(18, 18, 18)
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(input_motivo_atencion)
                                        .addComponent(input_diagnostico_atencion)))
                                .addComponent(borrar_atencion, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                                .addComponent(mascota_atenciones, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addComponent(costo_consulta, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(agregar_atencion, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addComponent(borrar_id_a, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(actualizar_por_id_a, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(combo_mascota_atenciones, 0, 174, Short.MAX_VALUE)
                                        .addComponent(input_borrar_id_a)
                                        .addComponent(input_actualizar_por_id_a))))
                            .addComponent(actualizar_atencion, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 693, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(resultado_operacion_a, javax.swing.GroupLayout.PREFERRED_SIZE, 546, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(titulo_atenciones))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(titulo_tabla)))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel22)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(mascota_atenciones)
                                .addComponent(combo_mascota_atenciones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addComponent(costo_consulta)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(motivo_atencion)
                            .addComponent(input_motivo_atencion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(diagnostico_atencion)
                            .addComponent(input_diagnostico_atencion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(34, 34, 34)
                        .addComponent(agregar_atencion, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(borrar_id_a)
                            .addComponent(input_borrar_id_a, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(borrar_atencion, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(31, 31, 31)
                                .addComponent(actualizar_por_id_a))
                            .addComponent(input_actualizar_por_id_a, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(actualizar_atencion, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 24, Short.MAX_VALUE)
                .addComponent(total_atendido)
                .addGap(26, 26, 26)
                .addComponent(resultado_operacion_a)
                .addGap(43, 43, 43))
        );

        jTabbedPane1.addTab("Atenciones", jPanel3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void buscar_dueñoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscar_dueñoActionPerformed
        // TODO add your handling code here:
        
        String idTexto = input_buscar_id.getText().trim();

        if (idTexto.isBlank()) {
            JOptionPane.showMessageDialog(this, "Ingresa un ID para buscar");
            return;
        }

        try {
            int id = Integer.parseInt(idTexto);
            Dueno d = controller.buscarDuenoPorId(id);

            if (d == null) {
                resultado_operacion_dueño.setText("Resultado Operacion: No se encontró un dueño con ID " + id);
            } else {
                resultado_operacion_dueño.setText("Resultado Operacion: ID: " + d.getIdDueno() + " | RUT: " + d.getRut()
                        + " | Nombre: " + d.getNombre() + " | Tel: " + d.getTelefono());
            }
            input_buscar_id.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El ID a buscar debe ser un número válido");
        }
    }//GEN-LAST:event_buscar_dueñoActionPerformed

    private void agregar_dueñoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agregar_dueñoActionPerformed
        // TODO add your handling code here:
        String rut = input_rut_dueño.getText().trim();
        String nombre = input_nombre_dueño.getText().trim();
        String telefono = input_telefono_dueño.getText().trim();
        String correo = input_correo_dueño.getText().trim();

        if (rut.isBlank() || nombre.isBlank() || telefono.isBlank() || correo.isBlank()) {
            JOptionPane.showMessageDialog(this, "Todos los campos del dueño son obligatorios");
            return;
        }

        Dueno d = new Dueno(0, rut, nombre, telefono, correo);
        String msg = controller.registrarDueno(d);
        resultado_operacion_dueño.setText("Resultado Operacion: " + msg);

        cargarTablaDuenos();
        cargarComboDuenos();

        input_rut_dueño.setText("");
        input_nombre_dueño.setText("");
        input_telefono_dueño.setText("");
        input_correo_dueño.setText("");
    }//GEN-LAST:event_agregar_dueñoActionPerformed

    private void borrar_dueñoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_borrar_dueñoActionPerformed
        // TODO add your handling code here:
        
        String idTexto = input_borrar_id.getText().trim();

        if (idTexto.isBlank()) {
            JOptionPane.showMessageDialog(this, "Ingresa el ID a borrar");
            return;
        }

        try {
            int id = Integer.parseInt(idTexto);
            String msg = controller.eliminarDuenoPorId(id);
            resultado_operacion_dueño.setText("Resultado Operacion: " + msg);

            cargarTablaDuenos();
            cargarComboDuenos();
            input_borrar_id.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El ID a borrar debe ser un número válido");
        }
    }//GEN-LAST:event_borrar_dueñoActionPerformed

    private void actualizar_dueñoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actualizar_dueñoActionPerformed
        // TODO add your handling code here:
        
        String idTexto = input_actualizar_id_d.getText().trim();
        String rut = input_rut_dueño.getText().trim();
        String nombre = input_nombre_dueño.getText().trim();
        String telefono = input_telefono_dueño.getText().trim();
        String correo = input_correo_dueño.getText().trim();

        if (idTexto.isBlank() || rut.isBlank() || nombre.isBlank() || telefono.isBlank() || correo.isBlank()) {
            JOptionPane.showMessageDialog(this, "Completa el ID a actualizar y todos los campos del dueño");
            return;
        }

        try {
            int id = Integer.parseInt(idTexto);

            Dueno d = new Dueno(id, rut, nombre, telefono, correo);
            String msg = controller.actualizarDueno(d);
            resultado_operacion_dueño.setText("Resultado Operacion: " + msg);

            cargarTablaDuenos();
            cargarComboDuenos();

            input_actualizar_id_d.setText("");
            input_rut_dueño.setText("");
            input_nombre_dueño.setText("");
            input_telefono_dueño.setText("");
            input_correo_dueño.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El ID debe ser un número válido");
        }
    }//GEN-LAST:event_actualizar_dueñoActionPerformed

    private void buscar_mascotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscar_mascotaActionPerformed
        // TODO add your handling code here:
        
        String idTexto = input_buscar_id_m.getText().trim();

        if (idTexto.isBlank()) {
            JOptionPane.showMessageDialog(this, "Ingresa un ID para buscar");
            return;
        }

        try {
            int id = Integer.parseInt(idTexto);
            Mascota m = controller.buscarMascotaPorId(id);

            if (m == null) {
                resultado_operacion_mascota.setText("Resultado Operacion: No se encontró una mascota con ID " + id);
            } else {
                resultado_operacion_mascota.setText("Resultado Operacion: ID: " + m.getIdMascota() + " | " + m.getNombre()
                        + " (" + m.getEspecie() + ") | " + m.obtenerDetalle());
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El ID a buscar debe ser un número válido");
        }   
    }//GEN-LAST:event_buscar_mascotaActionPerformed

    private void borrar_mascotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_borrar_mascotaActionPerformed
        // TODO add your handling code here:
        String idTexto = input_borrar_id_m.getText().trim();

        if (idTexto.isBlank()) {
            JOptionPane.showMessageDialog(this, "Ingresa el ID a borrar");
            return;
        }

        try {
            int id = Integer.parseInt(idTexto);
            String msg = controller.eliminarMascotaPorId(id);
            resultado_operacion_mascota.setText("Resultado Operacion: " + msg);

            cargarTablaMascotas();
            cargarComboMascotas();
            input_borrar_id_m.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El ID a borrar debe ser un número válido");
        }
    
    }//GEN-LAST:event_borrar_mascotaActionPerformed

    private void agregar_mascotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agregar_mascotaActionPerformed
        // TODO add your handling code here:
        String nombre = input_nombre_mascota.getText().trim();
        String edadTexto = input_edad_mascota.getText().trim();
        String pesoTexto = input_peso_mascota.getText().trim();
        Object tipoMasc = combo_tipo_mascota.getSelectedItem();
        Object duenoMasc = combo_dueño_mascota.getSelectedItem();

        if (nombre.isBlank() || edadTexto.isBlank() || pesoTexto.isBlank() || tipoMasc == null || duenoMasc == null) {
            JOptionPane.showMessageDialog(this, "Completa nombre, edad, peso, tipo y dueño de la mascota");
            return;
        }

        try {
            int edad = Integer.parseInt(edadTexto);
            double peso = Double.parseDouble(pesoTexto.replace(",", "."));

            if (edad <= 0) {
                JOptionPane.showMessageDialog(this, "La edad debe ser mayor a 0");
                return;
            }
            if (peso <= 0) {
                JOptionPane.showMessageDialog(this, "El peso debe ser mayor a 0");
                return;
            }

            int idDueno = obtenerIdDelCombo(duenoMasc);
            Mascota m;

            if ("Perro".equals(tipoMasc.toString())) {
                String raza = input_raza_p_mascota.getText().trim();
                if (raza.isBlank()) {
                    JOptionPane.showMessageDialog(this, "Para perro debes indicar la raza");
                    return;
                }
                String tamano = combo_tamaño_p_mascota.getSelectedItem().toString();
                m = new Perro(0, nombre, "Perro", edad, peso, idDueno, raza, tamano);
            } else {
                m = new Gato(0, nombre, "Gato", edad, peso, idDueno, bulean_interior_g.isSelected());
            }

            String msg = controller.registrarMascota(m);
            resultado_operacion_mascota.setText("Resultado Operacion: " + msg);

            cargarTablaMascotas();
            cargarComboMascotas();

            input_nombre_mascota.setText("");
            input_edad_mascota.setText("");
            input_peso_mascota.setText("");
            input_raza_p_mascota.setText("");
            bulean_interior_g.setSelected(false);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "La edad debe ser un número entero (ej: 5) y el peso un número (ej: 12.5)");
        }
    }//GEN-LAST:event_agregar_mascotaActionPerformed

    private void actualizar_mascotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actualizar_mascotaActionPerformed
        // TODO add your handling code here:
        String idTexto = input_actualizar_por_id_m.getText().trim();
        String nombre = input_nombre_mascota.getText().trim();
        String edadTexto = input_edad_mascota.getText().trim();
        String pesoTexto = input_peso_mascota.getText().trim();
        Object tipoMasc = combo_tipo_mascota.getSelectedItem();
        Object duenoMasc = combo_dueño_mascota.getSelectedItem();

        if (idTexto.isBlank() || nombre.isBlank() || edadTexto.isBlank() || pesoTexto.isBlank()
                || tipoMasc == null || duenoMasc == null) {
            JOptionPane.showMessageDialog(this, "Completa el ID y todos los campos de la mascota");
            return;
        }

        try {
            int id = Integer.parseInt(idTexto);
            int edad = Integer.parseInt(edadTexto);
            double peso = Double.parseDouble(pesoTexto.replace(",", "."));

            if (edad <= 0) {
                JOptionPane.showMessageDialog(this, "La edad debe ser mayor a 0");
                return;
            }
            if (peso <= 0) {
                JOptionPane.showMessageDialog(this, "El peso debe ser mayor a 0");
                return;
            }

            int idDueno = obtenerIdDelCombo(duenoMasc);
            Mascota m;

            if ("Perro".equals(tipoMasc.toString())) {
                String raza = input_raza_p_mascota.getText().trim();
                if (raza.isBlank()) {
                    JOptionPane.showMessageDialog(this, "Para perro debes indicar la raza");
                    return;
                }
                String tamano = combo_tamaño_p_mascota.getSelectedItem().toString();
                m = new Perro(id, nombre, "Perro", edad, peso, idDueno, raza, tamano);
            } else {
                m = new Gato(id, nombre, "Gato", edad, peso, idDueno, bulean_interior_g.isSelected());
            }

            String msg = controller.actualizarMascota(m);
            resultado_operacion_mascota.setText("Resultado Operacion: " + msg);

            cargarTablaMascotas();
            cargarComboMascotas();

            input_actualizar_por_id_m.setText("");
            input_nombre_mascota.setText("");
            input_edad_mascota.setText("");
            input_peso_mascota.setText("");
            input_raza_p_mascota.setText("");
            bulean_interior_g.setSelected(false);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El ID y la edad deben ser números enteros y el peso un número (ej: 12.5)");
        }
    }//GEN-LAST:event_actualizar_mascotaActionPerformed

    private void agregar_atencionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agregar_atencionActionPerformed
        // TODO add your handling code here:
        Object mascotaItem = combo_mascota_atenciones.getSelectedItem();
        String motivo = input_motivo_atencion.getText().trim();
        String diagnostico = input_diagnostico_atencion.getText().trim();

        if (mascotaItem == null || motivo.isBlank() || diagnostico.isBlank()) {
            JOptionPane.showMessageDialog(this, "Selecciona una mascota y completa motivo y diagnóstico");
            return;
        }

        Mascota mascota = controller.buscarMascotaPorId(obtenerIdDelCombo(mascotaItem));
        if (mascota == null) {
            JOptionPane.showMessageDialog(this, "La mascota seleccionada no existe");
            return;
        }

        Atencion a = new Atencion(motivo, diagnostico, mascota);

        String msg = controller.registrarAtencion(a);
        resultado_operacion_a.setText("Resultado Operacion: " + msg);

        cargarTablaAtenciones();
        actualizarTotalAtendido();
        actualizarCostoConsulta();

        input_motivo_atencion.setText("");
        input_diagnostico_atencion.setText("");
    }//GEN-LAST:event_agregar_atencionActionPerformed

    private void actualizar_atencionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actualizar_atencionActionPerformed
        // TODO add your handling code here:
        String idTexto = input_actualizar_por_id_a.getText().trim();
        Object mascotaItem = combo_mascota_atenciones.getSelectedItem();
        String motivo = input_motivo_atencion.getText().trim();
        String diagnostico = input_diagnostico_atencion.getText().trim();

        if (idTexto.isBlank() || mascotaItem == null || motivo.isBlank() || diagnostico.isBlank()) {
            JOptionPane.showMessageDialog(this, "Ingresa el ID, selecciona una mascota y completa motivo y diagnóstico");
            return;
        }

        try {
            int idAtencion = Integer.parseInt(idTexto);

            Mascota mascota = controller.buscarMascotaPorId(obtenerIdDelCombo(mascotaItem));
            if (mascota == null) {
                JOptionPane.showMessageDialog(this, "La mascota seleccionada no existe");
                return;
            }

            Atencion a = new Atencion(motivo, diagnostico, mascota);
            a.setIdAtenciones(idAtencion);

            String msg = controller.actualizarAtencion(a);
            resultado_operacion_a.setText("Resultado Operacion: " + msg);

            cargarTablaAtenciones();
            actualizarTotalAtendido();
            actualizarCostoConsulta();

            input_actualizar_por_id_a.setText("");
            input_motivo_atencion.setText("");
            input_diagnostico_atencion.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El ID de la atención debe ser un número válido");
        }  
    }//GEN-LAST:event_actualizar_atencionActionPerformed

    private void borrar_atencionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_borrar_atencionActionPerformed
        // TODO add your handling code here:
        String idTexto = input_borrar_id_a.getText().trim();

        if (idTexto.isBlank()) {
            JOptionPane.showMessageDialog(this, "Ingresa el ID de la atención a borrar");
            return;
        }

        try {
            int idAtencion = Integer.parseInt(idTexto);
            String msg = controller.eliminarAtencionPorId(idAtencion);
            resultado_operacion_a.setText("Resultado Operacion: " + msg);

            cargarTablaAtenciones();
            actualizarTotalAtendido();
            actualizarCostoConsulta();
            input_borrar_id_a.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El ID debe ser un número válido");
        }
    }//GEN-LAST:event_borrar_atencionActionPerformed

    private void ver_detalle_mascActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ver_detalle_mascActionPerformed
        // TODO add your handling code here:
        String idTexto = input_buscar_id_m.getText().trim();

        if (idTexto.isBlank()) {
            JOptionPane.showMessageDialog(this, "Escribe el ID de la mascota en 'Buscar por ID'");
            return;
        }

        try {
            int id = Integer.parseInt(idTexto);
            Mascota m = controller.buscarMascotaPorId(id);

            if (m == null) {
                JOptionPane.showMessageDialog(this, "No se encontró una mascota con ID " + id);
                return;
            }

            DetalleMascota detalle = new DetalleMascota(this, m, controller.calcularTotalAtendido(id));
            detalle.setVisible(true);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El ID debe ser un número válido");
        }
    }//GEN-LAST:event_ver_detalle_mascActionPerformed

    private void combo_mascota_atencionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combo_mascota_atencionesActionPerformed
        // TODO add your handling code here:
        actualizarCostoConsulta();
    }//GEN-LAST:event_combo_mascota_atencionesActionPerformed

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Telefono_dueño;
    private javax.swing.JButton actualizar_atencion;
    private javax.swing.JButton actualizar_dueño;
    private javax.swing.JButton actualizar_mascota;
    private javax.swing.JLabel actualizar_por_id;
    private javax.swing.JLabel actualizar_por_id_a;
    private javax.swing.JLabel actualizar_por_id_m;
    private javax.swing.JButton agregar_atencion;
    private javax.swing.JButton agregar_dueño;
    private javax.swing.JButton agregar_mascota;
    private javax.swing.JButton borrar_atencion;
    private javax.swing.JButton borrar_dueño;
    private javax.swing.JLabel borrar_id_a;
    private javax.swing.JLabel borrar_id_d;
    private javax.swing.JLabel borrar_id_m;
    private javax.swing.JButton borrar_mascota;
    private javax.swing.JRadioButton bulean_interior_g;
    private javax.swing.JButton buscar_dueño;
    private javax.swing.JLabel buscar_id_d;
    private javax.swing.JLabel buscar_id_m;
    private javax.swing.JButton buscar_mascota;
    private javax.swing.JComboBox<String> combo_dueño_mascota;
    private javax.swing.JComboBox<String> combo_mascota_atenciones;
    private javax.swing.JComboBox<String> combo_tamaño_p_mascota;
    private javax.swing.JComboBox<String> combo_tipo_mascota;
    private javax.swing.JLabel correo_dueño;
    private javax.swing.JLabel costo_consulta;
    private javax.swing.JLabel diagnostico_atencion;
    private javax.swing.JLabel dueño_mascota;
    private javax.swing.JLabel edad_mascota;
    private javax.swing.JTextField input_actualizar_id_d;
    private javax.swing.JTextField input_actualizar_por_id_a;
    private javax.swing.JTextField input_actualizar_por_id_m;
    private javax.swing.JTextField input_borrar_id;
    private javax.swing.JTextField input_borrar_id_a;
    private javax.swing.JTextField input_borrar_id_m;
    private javax.swing.JTextField input_buscar_id;
    private javax.swing.JTextField input_buscar_id_m;
    private javax.swing.JTextField input_correo_dueño;
    private javax.swing.JTextField input_diagnostico_atencion;
    private javax.swing.JTextField input_edad_mascota;
    private javax.swing.JTextField input_motivo_atencion;
    private javax.swing.JTextField input_nombre_dueño;
    private javax.swing.JTextField input_nombre_mascota;
    private javax.swing.JTextField input_peso_mascota;
    private javax.swing.JTextField input_raza_p_mascota;
    private javax.swing.JTextField input_rut_dueño;
    private javax.swing.JTextField input_telefono_dueño;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel mascota_atenciones;
    private javax.swing.JLabel motivo_atencion;
    private javax.swing.JLabel nombre_dueño;
    private javax.swing.JLabel nombre_mascota;
    private javax.swing.JLabel peso_mascota;
    private javax.swing.JLabel raza_p_mascota;
    private javax.swing.JLabel resultado_operacion_a;
    private javax.swing.JLabel resultado_operacion_dueño;
    private javax.swing.JLabel resultado_operacion_mascota;
    private javax.swing.JLabel rut_dueño;
    private javax.swing.JTable tabla_atenciones;
    private javax.swing.JTable tabla_dueño;
    private javax.swing.JTable tabla_mascota;
    private javax.swing.JLabel tamaño_p_mascota;
    private javax.swing.JLabel tipo_mascota;
    private javax.swing.JLabel titulo_atenciones;
    private javax.swing.JLabel titulo_dueño;
    private javax.swing.JLabel titulo_mascota;
    private javax.swing.JLabel titulo_tabla;
    private javax.swing.JLabel total_atendido;
    private javax.swing.JButton ver_detalle_masc;
    // End of variables declaration//GEN-END:variables
}
