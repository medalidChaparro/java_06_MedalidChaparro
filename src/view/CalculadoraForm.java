package view;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculadoraForm extends JFrame {
    private JTextField txtNumero1;
    private JTextField txtNumero2;
    private JButton btnSumar;
    private JButton btnRestar;
    private JButton btnMultiplicar;
    private JButton btnDividir;
    private JLabel lblResultado;

    // ✅ Constructor correcto
    public CalculadoraForm() {
        setTitle("Calculadora");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Campos de texto
        txtNumero1 = new JTextField();
        txtNumero1.setBounds(50, 20, 80, 25);
        add(txtNumero1);

        txtNumero2 = new JTextField();
        txtNumero2.setBounds(150, 20, 80, 25);
        add(txtNumero2);

        // Botones
        btnSumar = new JButton("+");
        btnSumar.setBounds(30, 60, 50, 25);
        add(btnSumar);

        btnRestar = new JButton("-");
        btnRestar.setBounds(90, 60, 50, 25);
        add(btnRestar);

        btnMultiplicar = new JButton("*");
        btnMultiplicar.setBounds(150, 60, 50, 25);
        add(btnMultiplicar);

        btnDividir = new JButton("/");
        btnDividir.setBounds(210, 60, 50, 25);
        add(btnDividir);

        // Label de resultado
        lblResultado = new JLabel("Resultado: ");
        lblResultado.setBounds(50, 100, 200, 25);
        add(lblResultado);

        // ✅ Eventos
        btnSumar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                operar("+");
            }
        });
        btnRestar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                operar("-");
            }
        });
        btnMultiplicar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                operar("*");
            }
        });
        btnDividir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                operar("/");
            }
        });
    }

    // ✅ Método para operaciones
    private void operar(String op) {
        try {
            double n1 = Double.parseDouble(txtNumero1.getText());
            double n2 = Double.parseDouble(txtNumero2.getText());
            double resultado = 0;

            switch (op) {
                case "+": resultado = n1 + n2; break;
                case "-": resultado = n1 - n2; break;
                case "*": resultado = n1 * n2; break;
                case "/": resultado = (n2 != 0) ? n1 / n2 : 0; break;
            }

            lblResultado.setText("Resultado: " + resultado);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingrese números válidos");
        }
    }

    // ✅ Método principal para probar la calculadora
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CalculadoraForm().setVisible(true);
        });
    }
}