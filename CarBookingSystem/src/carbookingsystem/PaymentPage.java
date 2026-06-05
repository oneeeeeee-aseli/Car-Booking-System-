/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package carbookingsystem;


/**
 *
 * @author USER
 */

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class PaymentPage extends JFrame {

    private JLabel carDetailsLabel;
    private JLabel totalCostLabel;
    private JTextField paymentTextField;
    private JButton payButton;

    private String carDetails;
    private double totalCost;

    public PaymentPage(String carDetails, double totalCost) {
        this.carDetails = carDetails;
        this.totalCost = totalCost;
        customInitComponents();
    }

    private void customInitComponents() {
        setTitle("Payment Page");

        // Initialize components
        carDetailsLabel = new JLabel("Car Details: " + carDetails);
        totalCostLabel = new JLabel("Total Cost: RM" + totalCost);

        JLabel paymentLabel = new JLabel("Enter Payment Amount (RM):");
        paymentTextField = new JTextField(10);

        payButton = new JButton("Pay");
        payButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                payButtonActionPerformed();
            }
        });

        // Set layout manager
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        // Add components to the layout
        add(carDetailsLabel, gbc);

        gbc.gridy = 1;
        add(totalCostLabel, gbc);

        gbc.gridy = 2;
        add(paymentLabel, gbc);

        gbc.gridx = 1;
        add(paymentTextField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2; // Span across two columns
        add(payButton, gbc);

        // Finalize the layout
        pack();
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void payButtonActionPerformed() {
        String paymentText = paymentTextField.getText();
        if (paymentText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter payment amount.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double paymentAmount;
        try {
            paymentAmount = Double.parseDouble(paymentText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid payment amount format.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (paymentAmount < totalCost) {
            JOptionPane.showMessageDialog(this, "Insufficient payment amount.", "Payment Status", JOptionPane.INFORMATION_MESSAGE);
        } else if (paymentAmount == totalCost) {
            JOptionPane.showMessageDialog(this, "Payment success.", "Payment Status", JOptionPane.INFORMATION_MESSAGE);
        } else {
            double balance = paymentAmount - totalCost;
            JOptionPane.showMessageDialog(this, "Payment success. Your balance: RM" + balance, "Payment Status", JOptionPane.INFORMATION_MESSAGE);
        }

        // Close the payment page after processing payment
        this.dispose();
    }
}
