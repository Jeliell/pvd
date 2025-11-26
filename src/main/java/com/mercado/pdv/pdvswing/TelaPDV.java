package com.mercado.pdv.pdvswing;

import javax.swing.*;
import java.awt.*;

public class TelaPDV extends JFrame {
    public TelaPDV() {
        setTitle("PDV - Mercado");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel label = new JLabel("PDV Funcionando", SwingConstants.CENTER);
        add(label, BorderLayout.CENTER);

        setVisible(true);
    }
}