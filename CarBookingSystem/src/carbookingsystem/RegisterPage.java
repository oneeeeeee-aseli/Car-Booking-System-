/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package carbookingsystem;

/**
 *
 * @author admin
 */

import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class RegisterPage extends JFrame {
    
    private JButton LoginPageButton;
    private JLabel Password;
    private JTextField PasswordTextField;
    private JButton RegisterButton;
    private JLabel RegisterPageTitle;
    private JLabel Username;
    private JTextField UsernameTextField;
    
    private UserDatabase userDatabase;

    public RegisterPage(UserDatabase userDatabase) {
        this.userDatabase = userDatabase;
        customInitComponents();
    }
    
    private void customInitComponents() {
        setTitle("Register Page");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        // Title
        RegisterPageTitle = new JLabel();
        RegisterPageTitle.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        RegisterPageTitle.setText("Register Page");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(10, 0, 10, 0); // Top padding top 20 bot 20
        getContentPane().add(RegisterPageTitle, gbc);

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Padding for form components
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        getContentPane().add(formPanel, gbc);

        // Username label and text field
        Username = new JLabel();
        Username.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        Username.setText("Username:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.insets = new Insets(5, 5, 5, 5); // Padding between form components
        formPanel.add(Username, gbc);

        UsernameTextField = new JTextField(15);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(UsernameTextField, gbc);

        // Password label and text field
        Password = new JLabel();
        Password.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        Password.setText("Password:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        formPanel.add(Password, gbc);

        PasswordTextField = new JTextField(15);
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(PasswordTextField, gbc);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10)); // Horizontal and vertical gap
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 0, 0, 0); // Top padding for buttons top 10
        getContentPane().add(buttonPanel, gbc);

        // Register button using overloaded method
        RegisterButton = new JButton("Register");
        RegisterButton.addActionListener(evt -> RegisterButtonActionPerformed(evt));
        buttonPanel.add(RegisterButton);

        // Login button
        LoginPageButton = new JButton("Login Page");
        LoginPageButton.addActionListener(evt -> LoginPageButtonActionPerformed(evt));
        buttonPanel.add(LoginPageButton);

        pack();
        setSize(400, 300);
        setLocationRelativeTo(null); // Center the frame 
    }
    
    private void RegisterButtonActionPerformed(ActionEvent evt) {                                               
        String username = UsernameTextField.getText();
        String password = PasswordTextField.getText();

        // Default role is "customer"
        if (userDatabase.addUser(username, password, "customer")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Registration successful!");
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Username already exists.");
        }
    }                                              

    private void LoginPageButtonActionPerformed(ActionEvent evt) {                                                
        LoginPage loginPage = new LoginPage(userDatabase);
        loginPage.setVisible(true);
        this.dispose();
    }
    
}