package Lab03.vista;

import Lab03.modelo.Estudiante;
import javax.swing.*;
import java.awt.*;

public class VentanaRegistro extends JFrame {

    // Cajas de texto
    private JTextField txtCarnet;
    private JTextField txtNombre;
    private JTextField txtCarrera;

    // Botones
    private JButton btnGuardar;
    private JButton btnLimpiar;

    // Constructor
    public VentanaRegistro() {

        // Configuración de la ventana
        setTitle("Sistema de Gestión de Estudiantes — UNA");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // Título
        JLabel lblTitulo = new JLabel(
                "Inscripción de Estudiantes",
                SwingConstants.CENTER
        );

        lblTitulo.setFont(new Font("Nunito", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(200, 16, 46));

        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        // Panel del formulario
        JPanel panelFormulario = new JPanel(
                new GridLayout(3, 2, 8, 8)
        );

        // Carnet
        panelFormulario.add(new JLabel("Carnet:"));
        txtCarnet = new JTextField();
        panelFormulario.add(txtCarnet);

        // Nombre
        panelFormulario.add(new JLabel("Nombre Completo:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        // Carrera
        panelFormulario.add(new JLabel("Carrera:"));
        txtCarrera = new JTextField();
        panelFormulario.add(txtCarrera);

        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);

        // Panel de botones
        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );

        btnLimpiar = new JButton("Limpiar");
        btnGuardar = new JButton("Guardar Estudiante");

        panelBotones.add(btnLimpiar);
        panelBotones.add(btnGuardar);

        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        // Evento del botón Guardar
        btnGuardar.addActionListener(e -> {

            String carnet = txtCarnet.getText();
            String nombre = txtNombre.getText();
            String carrera = txtCarrera.getText();

            // Verificar que no haya campos vacíos
            if (carnet.isEmpty() ||
                    nombre.isEmpty() ||
                    carrera.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Por favor complete todos los campos.",
                        "Campos Incompletos",
                        JOptionPane.WARNING_MESSAGE
                );

            } else {

                // Crear estudiante
                Estudiante nuevo =
                        new Estudiante(carnet, nombre, carrera);

                JOptionPane.showMessageDialog(
                        this,
                        "Estudiante registrado con éxito:\n"
                                + nuevo.toString(),
                        "Registro Exitoso",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        // Evento del botón Limpiar
        btnLimpiar.addActionListener(e -> {

            txtCarnet.setText("");
            txtNombre.setText("");
            txtCarrera.setText("");
        });

        // Agregar el panel principal a la ventana
        this.add(panelPrincipal);
    }
}


