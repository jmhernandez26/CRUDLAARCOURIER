package com.laarcourier;


import com.laarcourier.PaqueteDAO;

import com.laarcourier.entities.Paquete;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaPaquetes extends JFrame {

    // =========================
    // CAMPOS
    // =========================

    private JTextField txtId;
    private JTextField txtNumeroGuia;
    private JTextField txtRemitente;
    private JTextField txtDestinatario;
    private JTextField txtDireccion;
    private JTextField txtEstado;
    private JTextField txtBuscar;

    private JTable tabla;
    private DefaultTableModel modelo;

    private JButton btnGuardar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnLimpiar;
    private JButton btnBuscar;
    private JButton btnMostrarTodos;

    private final PaqueteDAO paqueteDAO;


    // =========================
    // CONSTRUCTOR
    // =========================

    public VentanaPaquetes() {

        paqueteDAO = new PaqueteDAO();

        configurarVentana();
        crearInterfaz();
        cargarTabla();
    }


    // =========================
    // CONFIGURAR VENTANA
    // =========================

    private void configurarVentana() {

        setTitle("LAAR COURIER - Gestión de Paquetes");

        setSize(1100, 700);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));
    }


    // =========================
    // CREAR INTERFAZ
    // =========================

    private void crearInterfaz() {

        // PANEL SUPERIOR
        JPanel panelSuperior = new JPanel();

        panelSuperior.setLayout(
                new BoxLayout(panelSuperior, BoxLayout.Y_AXIS)
        );


        // =========================
        // TÍTULO
        // =========================

        JLabel titulo =
                new JLabel("SISTEMA DE GESTIÓN DE PAQUETES");

        titulo.setFont(
                new Font("Arial", Font.BOLD, 26)
        );

        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        titulo.setBorder(
                BorderFactory.createEmptyBorder(15, 0, 15, 0)
        );

        panelSuperior.add(titulo);


        // =========================
        // FORMULARIO
        // =========================

        JPanel panelFormulario = crearPanelFormulario();

        panelSuperior.add(panelFormulario);


        // =========================
        // BUSCADOR
        // =========================

        JPanel panelBuscar = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 8, 10)
        );

        JLabel lblBuscar = new JLabel("Buscar:");

        lblBuscar.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        txtBuscar = new JTextField(25);

        btnBuscar = new JButton("Buscar");

        btnMostrarTodos = new JButton("Mostrar todos");

        panelBuscar.add(lblBuscar);
        panelBuscar.add(txtBuscar);
        panelBuscar.add(btnBuscar);
        panelBuscar.add(btnMostrarTodos);

        panelSuperior.add(panelBuscar);


        // =========================
        // BOTONES CRUD
        // =========================

        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 5)
        );

        btnGuardar = new JButton("Guardar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        panelBotones.add(btnGuardar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);

        panelSuperior.add(panelBotones);


        // Agregar parte superior
        add(panelSuperior, BorderLayout.NORTH);


        // =========================
        // TABLA
        // =========================

        modelo = new DefaultTableModel(

                new Object[]{
                    "ID",
                    "Número Guía",
                    "Remitente",
                    "Destinatario",
                    "Dirección",
                    "Estado"
                },

                0

        ) {

            @Override
            public boolean isCellEditable(
                    int row,
                    int column
            ) {
                return false;
            }
        };


        tabla = new JTable(modelo);

        tabla.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tabla.setRowHeight(25);


        JScrollPane scroll =
                new JScrollPane(tabla);


        JPanel panelTabla =
                new JPanel(new BorderLayout());

        panelTabla.setBorder(
                BorderFactory.createTitledBorder(
                        "Paquetes registrados"
                )
        );

        panelTabla.add(
                scroll,
                BorderLayout.CENTER
        );


        add(
                panelTabla,
                BorderLayout.CENTER
        );


        // =========================
        // EVENTOS
        // =========================

        btnGuardar.addActionListener(
                e -> guardar()
        );

        btnActualizar.addActionListener(
                e -> actualizar()
        );

        btnEliminar.addActionListener(
                e -> eliminar()
        );

        btnLimpiar.addActionListener(
                e -> limpiar()
        );

        btnBuscar.addActionListener(
                e -> buscar()
        );

        btnMostrarTodos.addActionListener(
                e -> {
                    txtBuscar.setText("");
                    cargarTabla();
                }
        );


        // Cuando seleccionamos una fila
        tabla.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {

                        cargarDatosSeleccionados();

                    }

                });
    }


    // =========================
    // FORMULARIO
    // =========================

    private JPanel crearPanelFormulario() {

        JPanel panel =
                new JPanel(new GridBagLayout());

        panel.setBorder(
                BorderFactory.createTitledBorder(
                        "Datos del paquete"
                )
        );


        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(6, 8, 6, 8);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        // =========================
        // ID
        // =========================

        gbc.gridx = 0;
        gbc.gridy = 0;

        panel.add(
                new JLabel("ID:"),
                gbc
        );


        txtId = new JTextField(18);

        txtId.setEditable(false);


        gbc.gridx = 1;

        panel.add(
                txtId,
                gbc
        );


        // =========================
        // DESTINATARIO
        // =========================

        gbc.gridx = 2;
        gbc.gridy = 0;

        panel.add(
                new JLabel("Destinatario:"),
                gbc
        );


        txtDestinatario =
                new JTextField(22);


        gbc.gridx = 3;

        panel.add(
                txtDestinatario,
                gbc
        );


        // =========================
        // NÚMERO GUÍA
        // =========================

        gbc.gridx = 0;
        gbc.gridy = 1;

        panel.add(
                new JLabel("Número de guía:"),
                gbc
        );


        txtNumeroGuia =
                new JTextField(18);


        gbc.gridx = 1;

        panel.add(
                txtNumeroGuia,
                gbc
        );


        // =========================
        // DIRECCIÓN
        // =========================

        gbc.gridx = 2;
        gbc.gridy = 1;

        panel.add(
                new JLabel("Dirección:"),
                gbc
        );


        txtDireccion =
                new JTextField(22);


        gbc.gridx = 3;

        panel.add(
                txtDireccion,
                gbc
        );


        // =========================
        // REMITENTE
        // =========================

        gbc.gridx = 0;
        gbc.gridy = 2;

        panel.add(
                new JLabel("Remitente:"),
                gbc
        );


        txtRemitente =
                new JTextField(18);


        gbc.gridx = 1;

        panel.add(
                txtRemitente,
                gbc
        );


        // =========================
        // ESTADO
        // =========================

        gbc.gridx = 2;
        gbc.gridy = 2;

        panel.add(
                new JLabel("Estado:"),
                gbc
        );


        txtEstado =
                new JTextField(22);


        gbc.gridx = 3;

        panel.add(
                txtEstado,
                gbc
        );


        return panel;
    }


    // =========================
    // GUARDAR
    // CREATE
    // =========================

    private void guardar() {

        if (!validarCampos()) {
            return;
        }


        try {

            Paquete paquete = new Paquete();

            paquete.setNumeroGuia(
                    txtNumeroGuia.getText().trim()
            );

            paquete.setRemitente(
                    txtRemitente.getText().trim()
            );

            paquete.setDestinatario(
                    txtDestinatario.getText().trim()
            );

            paquete.setDireccion(
                    txtDireccion.getText().trim()
            );

            paquete.setEstado(
                    txtEstado.getText().trim()
            );


            paqueteDAO.guardar(paquete);


            JOptionPane.showMessageDialog(
                    this,
                    "Paquete guardado correctamente."
            );


            cargarTabla();

            limpiar();


        } catch (Exception e) {

            mostrarError(
                    "No se pudo guardar el paquete.",
                    e
            );
        }
    }


    // =========================
    // ACTUALIZAR
    // UPDATE
    // =========================

    private void actualizar() {

        if (txtId.getText().isBlank()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un paquete de la tabla."
            );

            return;
        }


        if (!validarCampos()) {
            return;
        }


        try {

            Paquete paquete = new Paquete();


            paquete.setId(
                    Long.valueOf(
                            txtId.getText()
                    )
            );


            paquete.setNumeroGuia(
                    txtNumeroGuia.getText().trim()
            );

            paquete.setRemitente(
                    txtRemitente.getText().trim()
            );

            paquete.setDestinatario(
                    txtDestinatario.getText().trim()
            );

            paquete.setDireccion(
                    txtDireccion.getText().trim()
            );

            paquete.setEstado(
                    txtEstado.getText().trim()
            );


            paqueteDAO.actualizar(paquete);


            JOptionPane.showMessageDialog(
                    this,
                    "Paquete actualizado correctamente."
            );


            cargarTabla();

            limpiar();


        } catch (Exception e) {

            mostrarError(
                    "No se pudo actualizar el paquete.",
                    e
            );
        }
    }


    // =========================
    // ELIMINAR
    // DELETE
    // =========================

    private void eliminar() {

        if (txtId.getText().isBlank()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione el paquete que desea eliminar."
            );

            return;
        }


        int respuesta =
                JOptionPane.showConfirmDialog(

                        this,

                        "¿Está seguro de eliminar este paquete?",

                        "Confirmar eliminación",

                        JOptionPane.YES_NO_OPTION

                );


        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }


        try {

            Long id =
                    Long.valueOf(
                            txtId.getText()
                    );


            paqueteDAO.eliminar(id);


            JOptionPane.showMessageDialog(
                    this,
                    "Paquete eliminado correctamente."
            );


            cargarTabla();

            limpiar();


        } catch (Exception e) {

            mostrarError(
                    "No se pudo eliminar el paquete.",
                    e
            );
        }
    }


    // =========================
    // READ
    // MOSTRAR TODOS
    // =========================

    private void cargarTabla() {

        try {

            List<Paquete> paquetes =
                    paqueteDAO.listarTodos();


            llenarTabla(paquetes);


        } catch (Exception e) {

            mostrarError(
                    "No se pudieron cargar los paquetes.",
                    e
            );
        }
    }


    // =========================
    // BUSCAR
    // =========================

    private void buscar() {

        String texto =
                txtBuscar.getText().trim();


        if (texto.isEmpty()) {

            cargarTabla();

            return;
        }


        try {

            List<Paquete> resultados =
                    paqueteDAO.buscar(texto);


            llenarTabla(resultados);


            if (resultados.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "No se encontraron paquetes."
                );
            }


        } catch (Exception e) {

            mostrarError(
                    "No se pudo realizar la búsqueda.",
                    e
            );
        }
    }


    // =========================
    // LLENAR TABLA
    // =========================

    private void llenarTabla(
            List<Paquete> paquetes
    ) {

        modelo.setRowCount(0);


        for (Paquete p : paquetes) {

            modelo.addRow(

                    new Object[]{

                        p.getId(),

                        p.getNumeroGuia(),

                        p.getRemitente(),

                        p.getDestinatario(),

                        p.getDireccion(),

                        p.getEstado()
                    }

            );
        }
    }


    // =========================
    // SELECCIONAR FILA
    // =========================

    private void cargarDatosSeleccionados() {

        int fila =
                tabla.getSelectedRow();


        if (fila == -1) {
            return;
        }


        txtId.setText(
                String.valueOf(
                        modelo.getValueAt(
                                fila,
                                0
                        )
                )
        );


        txtNumeroGuia.setText(
                String.valueOf(
                        modelo.getValueAt(
                                fila,
                                1
                        )
                )
        );


        txtRemitente.setText(
                String.valueOf(
                        modelo.getValueAt(
                                fila,
                                2
                        )
                )
        );


        txtDestinatario.setText(
                String.valueOf(
                        modelo.getValueAt(
                                fila,
                                3
                        )
                )
        );


        txtDireccion.setText(
                String.valueOf(
                        modelo.getValueAt(
                                fila,
                                4
                        )
                )
        );


        txtEstado.setText(
                String.valueOf(
                        modelo.getValueAt(
                                fila,
                                5
                        )
                )
        );
    }


    // =========================
    // VALIDAR CAMPOS
    // =========================

    private boolean validarCampos() {

        if (txtNumeroGuia.getText().trim().isEmpty()
                || txtRemitente.getText().trim().isEmpty()
                || txtDestinatario.getText().trim().isEmpty()
                || txtDireccion.getText().trim().isEmpty()
                || txtEstado.getText().trim().isEmpty()) {


            JOptionPane.showMessageDialog(

                    this,

                    "Debe completar todos los campos.",

                    "Campos incompletos",

                    JOptionPane.WARNING_MESSAGE

            );


            return false;
        }


        return true;
    }


    // =========================
    // LIMPIAR
    // =========================

    private void limpiar() {

        txtId.setText("");

        txtNumeroGuia.setText("");

        txtRemitente.setText("");

        txtDestinatario.setText("");

        txtDireccion.setText("");

        txtEstado.setText("");

        tabla.clearSelection();

        txtNumeroGuia.requestFocus();
    }


    // =========================
    // MOSTRAR ERROR
    // =========================

    private void mostrarError(
            String mensaje,
            Exception e
    ) {

        e.printStackTrace();


        JOptionPane.showMessageDialog(

                this,

                mensaje
                + "\n\nDetalle: "
                + e.getMessage(),

                "Error",

                JOptionPane.ERROR_MESSAGE

        );
    }
}