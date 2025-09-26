package com.mdr.ui;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class MainWindow extends JFrame {    
    public MainWindow() {
        setTitle("Life Simulation");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public MainWindow(JPanel panel) {
        this();
        add(panel);
    }    
}
