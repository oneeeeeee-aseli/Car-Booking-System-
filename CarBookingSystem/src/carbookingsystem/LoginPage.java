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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginPage extends JFrame {
    
    private JButton LoginButton;
    private JLabel LoginPageTitle;
    private JLabel Password;
    private JPasswordField PasswordTextField;
    private JButton RegisterPageButton;
    private JLabel Username;
    private JTextField UsernameTextField;
    
    private UserDatabase userDatabase;

    public LoginPage(UserDatabase userDatabase) {
        this.userDatabase = userDatabase; 
        customInitComponents();
    }
    
    private void customInitComponents() {
        
    setTitle("Login Page");
    setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
    getContentPane().setLayout(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();

    // Title
    LoginPageTitle = new JLabel();
    LoginPageTitle.setFont(new Font("Segoe UI", Font.PLAIN, 24));
    LoginPageTitle.setText("Login Page");
    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.anchor = GridBagConstraints.CENTER;
    gbc.insets = new Insets(10, 0, 10, 0); // Top padding top 20 bot 20
    getContentPane().add(LoginPageTitle, gbc);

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

    PasswordTextField = new JPasswordField(15);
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

    // Login button
    LoginButton = new JButton("Login");
    LoginButton.addActionListener(evt -> LoginButtonActionPerformed(evt));
    buttonPanel.add(LoginButton);

    // Register button
    RegisterPageButton = new JButton("Register Page");
    RegisterPageButton.addActionListener(evt -> RegisterPageButtonActionPerformed(evt));
    buttonPanel.add(RegisterPageButton);

    pack();
    setSize(400, 300);
    setLocationRelativeTo(null); // Center the frame
}
    
    private void LoginButtonActionPerformed(ActionEvent evt) {  
        
    String username = UsernameTextField.getText();
    String password = new String(PasswordTextField.getPassword());

    // Check if username or password is empty
    if (username.isEmpty() || password.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Username and password are required.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        if (userDatabase.validateUser(username, password)) {
            JOptionPane.showMessageDialog(this, "Login successful! Redirecting to Main Page.");
            MainPage mainPage = new MainPage(); 
            mainPage.setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        ex.printStackTrace();
        }         
    }                                           

    private void RegisterPageButtonActionPerformed(ActionEvent evt) {                                                   
        RegisterPage registerPage = new RegisterPage(userDatabase);
        registerPage.setVisible(true);
        this.dispose();  
    }                                                  

    private void UsernameTextFieldActionPerformed(ActionEvent evt) {                                                  
    }                                                 

    private void PasswordTextFieldActionPerformed(ActionEvent evt) {                                                  
    }
  
}
