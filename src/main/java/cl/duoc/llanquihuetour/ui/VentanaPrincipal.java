package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.data.GestorEntidades;
import cl.duoc.llanquihuetour.model.ColaboradorExterno;
import cl.duoc.llanquihuetour.model.Direccion;
import cl.duoc.llanquihuetour.model.GuiaTuristico;
import cl.duoc.llanquihuetour.model.Vehiculo;

import javax.swing.*;
import java.awt.*;

/**
 * Interfaz gráfica principal de Llanquihue Tour.
 * Reutiliza un único formulario dinámico controlado por JComboBox.
 */
public class VentanaPrincipal extends JFrame {
    private final GestorEntidades gestor;

    private final JComboBox<String> tipo = new JComboBox<>(
            new String[]{"Guía Turístico", "Vehículo", "Colaborador Externo"}
    );

    private final JTextField campo1 = new JTextField(18);
    private final JTextField campo2 = new JTextField(18);
    private final JTextField campo3 = new JTextField(18);
    private final JTextField campo4 = new JTextField(18);
    private final JTextField campo5 = new JTextField(18);
    private final JTextField campo6 = new JTextField(18);
    private final JTextField campo7 = new JTextField(18);
    private final JTextField campo8 = new JTextField(18);

    private final JLabel etiqueta1 = new JLabel("Nombre:");
    private final JLabel etiqueta2 = new JLabel("RUT:");
    private final JLabel etiqueta3 = new JLabel("Teléfono:");
    private final JLabel etiqueta4 = new JLabel("Idiomas:");
    private final JLabel etiqueta5 = new JLabel("Años de experiencia:");
    private final JLabel etiqueta6 = new JLabel("Calle:");
    private final JLabel etiqueta7 = new JLabel("Número:");
    private final JLabel etiqueta8 = new JLabel("Comuna:");
    private final JLabel estado = new JLabel("Registros: 0");

    private final JTextArea salida = new JTextArea(12, 48);

    private final JButton agregar = new JButton("Registrar");
    private final JButton listar = new JButton("Ver resúmenes");
    private final JButton reporte = new JButton("Ver reporte");

    public VentanaPrincipal(GestorEntidades gestor) {
        super("Llanquihue Tour | Gestión de Entidades");
        this.gestor = gestor;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel contenido = new JPanel(new BorderLayout(10, 10));
        contenido.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        setContentPane(contenido);

        //Panel superior: formulario + botones
        JPanel panelSuperior = new JPanel(new BorderLayout(8, 8));

        JPanel formulario = new JPanel(new GridLayout(9, 2, 8, 6));
        formulario.add(new JLabel("Tipo de entidad:"));
        formulario.add(tipo);
        formulario.add(etiqueta1);
        formulario.add(campo1);
        formulario.add(etiqueta2);
        formulario.add(campo2);
        formulario.add(etiqueta3);
        formulario.add(campo3);
        formulario.add(etiqueta4);
        formulario.add(campo4);
        formulario.add(etiqueta5);
        formulario.add(campo5);
        formulario.add(etiqueta6);
        formulario.add(campo6);
        formulario.add(etiqueta7);
        formulario.add(campo7);
        formulario.add(etiqueta8);
        formulario.add(campo8);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        botones.add(agregar);
        botones.add(listar);
        botones.add(reporte);

        panelSuperior.add(formulario, BorderLayout.CENTER);
        panelSuperior.add(botones, BorderLayout.SOUTH);

        //Panel central: área de salida con scroll
        salida.setEditable(false);
        salida.setLineWrap(true);
        salida.setWrapStyleWord(true);
        salida.setMargin(new Insets(10, 12, 10, 12));
        JScrollPane scroll = new JScrollPane(salida);

        //Armado de la ventana
        contenido.add(panelSuperior, BorderLayout.NORTH);
        contenido.add(scroll, BorderLayout.CENTER);
        contenido.add(estado, BorderLayout.SOUTH);

        //Le damos vida a los botones
        tipo.addActionListener(e -> actualizarFormulario());
        agregar.addActionListener(e -> registrarEntidad());
        listar.addActionListener(e -> salida.setText(gestor.generarResumen()));
        reporte.addActionListener(e -> salida.setText(gestor.generarReporte()));

        actualizarEstado();

        pack();
        setLocationRelativeTo(null);
    }

    private void actualizarFormulario() {
        String seleccion = (String) tipo.getSelectedItem();

        if ("Guía Turístico".equals(seleccion)) {
            etiqueta1.setText("Nombre:");
            etiqueta2.setText("RUT:");
            etiqueta3.setText("Teléfono:");
            etiqueta4.setText("Idiomas:");
            etiqueta5.setText("Años de experiencia:");
            mostrarCamposExtra(true);
        } else if ("Vehículo".equals(seleccion)) {
            etiqueta1.setText("Patente (ej. PJRK-42):");
            etiqueta2.setText("Modelo:");
            etiqueta3.setText("Capacidad de pasajeros:");
            mostrarCamposExtra(false);
        } else if ("Colaborador Externo".equals(seleccion)) {
            etiqueta1.setText("Nombre:");
            etiqueta2.setText("RUT:");
            etiqueta3.setText("Teléfono:");
            etiqueta4.setText("Empresa:");
            etiqueta5.setText("Rubro del servicio:");
            mostrarCamposExtra(true);
        }

        limpiarCampos();
    }

    private void mostrarCamposExtra(boolean visible) {
        etiqueta4.setVisible(visible);
        campo4.setVisible(visible);
        etiqueta5.setVisible(visible);
        campo5.setVisible(visible);
        etiqueta6.setVisible(visible);
        campo6.setVisible(visible);
        etiqueta7.setVisible(visible);
        campo7.setVisible(visible);
        etiqueta8.setVisible(visible);
        campo8.setVisible(visible);
    }

    private void registrarEntidad() {
        String seleccion = (String) tipo.getSelectedItem();

        try {
            if ("Guía Turístico".equals(seleccion)) {
                int anios = Integer.parseInt(campo5.getText().trim());
                Direccion direccion = new Direccion(
                        campo6.getText(),
                        campo7.getText(),
                        campo8.getText()
                );
                GuiaTuristico guia = new GuiaTuristico(
                        campo1.getText(),
                        campo3.getText(),
                        direccion,
                        campo2.getText(),
                        campo4.getText(),
                        anios
                );
                gestor.agregarEntidad(guia);

            } else if ("Vehículo".equals(seleccion)) {
                int capacidad = Integer.parseInt(campo3.getText().trim());
                Vehiculo vehiculo = new Vehiculo(
                        campo1.getText(),
                        campo2.getText(),
                        capacidad
                );
                gestor.agregarEntidad(vehiculo);

            } else if ("Colaborador Externo".equals(seleccion)) {
                Direccion direccion = new Direccion(
                        campo6.getText(),
                        campo7.getText(),
                        campo8.getText()
                );
                ColaboradorExterno colaborador = new ColaboradorExterno(
                        campo1.getText(),
                        campo3.getText(),
                        direccion,
                        campo2.getText(),
                        campo4.getText(),
                        campo5.getText()
                );
                gestor.agregarEntidad(colaborador);
            }

            limpiarCampos();
            actualizarEstado();
            JOptionPane.showMessageDialog(this, "Entidad registrada correctamente.",
                    "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Debe ingresar un número entero válido.",
                    "Error de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Error de Validación", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        campo1.setText("");
        campo2.setText("");
        campo3.setText("");
        campo4.setText("");
        campo5.setText("");
        campo6.setText("");
        campo7.setText("");
        campo8.setText("");
    }

    private void actualizarEstado() {
        estado.setText("Registros: " + gestor.obtenerEntidades().size());
    }
}