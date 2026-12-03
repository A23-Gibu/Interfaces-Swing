/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Rectangle;
import javax.swing.*;

/**
 *
 * @author adrianm.gib
 */
public class Pruebas {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ejemplo JComboBox");
        
        // Crear lista de opciones
        String[] contenidos = {"Manzana", "Naranja", "Guayaba"};
        JComboBox<String> comboBox = new JComboBox<>(contenidos);
        
        // Añadir al frame
        frame.add(comboBox);
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        
        // Obtener valor seleccionado
        String seleccion = (String) comboBox.getSelectedItem();
        System.out.println("Seleccionado: " + seleccion);
    }

}
