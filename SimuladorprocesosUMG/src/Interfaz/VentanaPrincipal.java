/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package interfaz;

import Modelos.Proceso;
import Simulador.CPU;
import algoritmo.FCFS;
import algoritmo.RoundRobin;
import algoritmo.SJF;
import algoritmo.SRTF;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.Style;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;

public class VentanaPrincipal extends JFrame {
    private JTable tablaProcesos;
    private DefaultTableModel modeloTabla;
    private List<Proceso> listaProcesos;
    private JComboBox<String> comboAlgoritmo;
    private JTextArea areaCola;
   private JTextPane areaHistorial;


    public VentanaPrincipal() {
        setTitle("Simulador de Planificación de Procesos");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2));

        listaProcesos = new ArrayList<>();

        // Tabla de procesos
        String[] columnas = {"Nombre", " Instante de Llegada", "Tiempo de CPU", "Restante"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaProcesos = new JTable(modeloTabla);
        JScrollPane scrollTabla = new JScrollPane(tablaProcesos);
        scrollTabla.setBorder(BorderFactory.createTitledBorder("Procesos Creados"));
        add(scrollTabla, BorderLayout.NORTH);
        

        // Panel central con áreas de texto
        JPanel panelCentro = new JPanel(new GridLayout(1, 2));

        areaCola = new JTextArea();
        areaCola.setEditable(false);
        areaCola.setBorder(BorderFactory.createTitledBorder("Cola de Ejecución"));

        areaHistorial = new JTextPane();
        areaHistorial.setEditable(false);
        areaHistorial.setBorder(BorderFactory.createTitledBorder("Historial de Procesos"));


        panelCentro.add(new JScrollPane(areaCola));
        panelCentro.add(new JScrollPane(areaHistorial));
        add(panelCentro, BorderLayout.CENTER);

        // Panel inferior con controles
        JPanel panelInferior = new JPanel(new FlowLayout());

        JButton btnAgregar = new JButton("Agregar Proceso");
        btnAgregar.addActionListener(e -> mostrarDialogoAgregar());

        comboAlgoritmo = new JComboBox<>(new String[]{"FCFS", "SJF", "SRTF", "Round Robin"});

        JButton btnSimular = new JButton("Iniciar Simulación");
        btnSimular.addActionListener(e -> ejecutarSimulacion());

        panelInferior.add(btnAgregar);
        panelInferior.add(new JLabel("Algoritmo:"));
        panelInferior.add(comboAlgoritmo);
        panelInferior.add(btnSimular);

        add(panelInferior, BorderLayout.SOUTH);
    }

    private void mostrarDialogoAgregar() {
        JTextField campoNombre = new JTextField();
        JTextField campoLlegada = new JTextField();
        JTextField campoRafaga = new JTextField();

        Object[] campos = {
            "Nombre del Proceso:", campoNombre,
            "Tiempo de Llegada:", campoLlegada,
            "Ráfaga de CPU:", campoRafaga
        };

        int opcion = JOptionPane.showConfirmDialog(this, campos, "Nuevo Proceso", JOptionPane.OK_CANCEL_OPTION);

        if (opcion == JOptionPane.OK_OPTION) {
            try {
                String nombre = campoNombre.getText();
                int llegada = Integer.parseInt(campoLlegada.getText());
                int rafaga = Integer.parseInt(campoRafaga.getText());

                Proceso nuevo = new Proceso(nombre, llegada, rafaga);
                listaProcesos.add(nuevo);

                modeloTabla.addRow(new Object[]{
                    nuevo.getNombre(),
                    nuevo.getTiempoLlegada(),
                    nuevo.getRafagaCPU(),
                    nuevo.getTiempoRestante()
                });
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Valores inválidos. Usa números enteros.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void ejecutarSimulacion() {
        areaCola.setText("");
        areaHistorial.setText("");

        String algoritmoSeleccionado = (String) comboAlgoritmo.getSelectedItem();
        List<Proceso> procesosPlanificados = new ArrayList<>();

        switch (algoritmoSeleccionado) {
            case "FCFS":
                procesosPlanificados = new FCFS().planificar(new ArrayList<>(listaProcesos));
                break;
            case "SJF":
                procesosPlanificados = new SJF().planificar(new ArrayList<>(listaProcesos));
                break;
            case "SRTF":
                procesosPlanificados = new SRTF().planificar(new ArrayList<>(listaProcesos));
                break;
            case "Round Robin":
                String quantumStr = JOptionPane.showInputDialog(this, "Ingresa el quantum (en unidades):", "2");
                try {
                    int quantum = Integer.parseInt(quantumStr);
                    procesosPlanificados = new RoundRobin(quantum).planificar(new ArrayList<>(listaProcesos));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Quantum inválido. Usando valor por defecto: 2");
                    procesosPlanificados = new RoundRobin(2).planificar(new ArrayList<>(listaProcesos));
                }
                break;
        }

        // Mostrar cola de ejecución
        for (Proceso p : procesosPlanificados) {
            areaCola.append("→ " + p.getNombre() + "\n");
        }
            // Simulación visual con colores y progreso
    simularEjecucionConColores(procesosPlanificados);

    }
    // Simular ejecución en tiempo real
    public void simularEjecucion(List<Proceso> procesosPlanificados, JTextArea areaHistorial) {
    new Thread(() -> {
        for (Proceso p : procesosPlanificados) {
            areaHistorial.append("Ejecutando: " + p.getNombre() + "\n");
            try {
                Thread.sleep(5000); // 5 segundos por unidad
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        areaHistorial.append("Simulación finalizada.\n");
    }).start();
     
}
    private void simularEjecucionConColores(List<Proceso> procesosPlanificados) {
    StyledDocument doc = areaHistorial.getStyledDocument();
    Style estilo = areaHistorial.addStyle("estilo", null);

    JDialog progresoDialog = new JDialog(this, "Ejecución en curso", false);
    progresoDialog.setSize(400, 100);
    progresoDialog.setLocationRelativeTo(this);
    JProgressBar barra = new JProgressBar(0, procesosPlanificados.size());
    barra.setStringPainted(true);
    progresoDialog.add(barra);
    progresoDialog.setVisible(true);

    new Thread(() -> {
        int ejecutados = 0;
        for (Proceso p : procesosPlanificados) {
            try {
                // Color dinámico por proceso
                Color color = new Color((p.getNombre().hashCode() * 1234567) % 0xFFFFFF);
                estilo.addAttribute(StyleConstants.Foreground, color);
                doc.insertString(doc.getLength(), "Ejecutando: " + p.getNombre() + "\n", estilo);

                Thread.sleep(5000); // 5 segundos por unidad

                ejecutados++;
                barra.setValue(ejecutados);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        try {
            estilo.addAttribute(StyleConstants.Foreground, Color.GREEN);
            doc.insertString(doc.getLength(), "Simulación finalizada.\n", estilo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        progresoDialog.dispose();
    }).start();
}

}
