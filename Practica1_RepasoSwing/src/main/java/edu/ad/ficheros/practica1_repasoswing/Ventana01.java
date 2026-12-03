/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package edu.ad.ficheros.practica1_repasoswing;

/**
 *
 * @author adrianm.gib
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Ventana01 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            //Crear la ventana
            JFrame ventana = new JFrame("Java | Mi ventana personalizada");
            ventana.setSize(500, 250); // Definir el tamaño (ancho, alto)
            
            ventana.setLocationRelativeTo(null); // Para colocarla en el centro de la pantalla
            ventana.setLayout(new BorderLayout(10, 10)); // Decidimos el tipo de layout de la ventana
            
            // Creamos la barra horizontal de arriba
            JLabel lbl = new JLabel("Mi ventana personalizada");
            lbl.setOpaque(true); // <-- Esta línea hace visible el fondo
            lbl.setBackground(Color.BLUE);
            lbl.setHorizontalAlignment(SwingConstants.CENTER); // Para centrarlo horizontalmente
            lbl.setForeground(Color.WHITE);
            
            ventana.add(lbl, BorderLayout.NORTH); // Añadimos el JLabel a la ventana en el norte (arriba)
            
            //Creamos los dos JPanel que mostrarán los textos
            JPanel panelCentro = new JPanel();
            panelCentro.setLayout(new BoxLayout(panelCentro, BoxLayout.Y_AXIS)); // Decidimos un BoxLayout que organiza horizontal o verticalmente info
            panelCentro.setBorder(BorderFactory.createEmptyBorder(10, 20, 0, 0)); // Para que tenga un padding donde lo decidamos
            
            // Creamos el primer texto a mostrar y lo añadimos al JPanel
            JLabel bienvenida = new JLabel("¡Bienvenido a Swing!");
            panelCentro.add(bienvenida);
            
            // Creamos el segundo texto a mostrar y lo añadimos al JPanel
            JLabel mensajePulsar = new JLabel("Pulsa Saludar para cambiar el mensaje.");
            panelCentro.add(mensajePulsar);
            
            ventana.add(panelCentro, BorderLayout.CENTER); // Se añade el JPanel que contiene los JLabel a la ventana en el centro
            
            // Creamos la barra inferior que contendrá los botones
            JPanel panelInferior = new JPanel();
            panelInferior.setLayout(new FlowLayout());
            
            // Creamos los tres botones
            JButton botonSaludar = new JButton("Saludar");
            JButton botonRestablecer = new JButton("Restablecer");
            JButton botonSalir = new JButton("Salir");
            
            panelInferior.add(botonSaludar);
            panelInferior.add(botonRestablecer);
            panelInferior.add(botonSalir);
            
            ventana.add(panelInferior, BorderLayout.SOUTH); // Añadimos el panel a la ventana en el Sur
            
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            ventana.setVisible(true);
        });
    }
}
