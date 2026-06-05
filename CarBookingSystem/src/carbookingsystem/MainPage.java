/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package carbookingsystem;

/**
 *
 * @author admin
 */

import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class MainPage extends JFrame {
    
    private JButton BookACarButton;
    private JLabel MainPageTitle;
    private JLabel WelcomeLabel;
    
    private User user;
    
    public MainPage() {
        this.user = user;
        customInitComponents();
    }
    
    public MainPage(User user) {
        this.user = user;
        customInitComponents();
    }
    
    private void customInitComponents() {
    setTitle("Main Page");

    // Initialize components
    MainPageTitle = new JLabel("Main Page");
    WelcomeLabel = new JLabel("Welcome to 4 Jejaka's Car Booking System");
    BookACarButton = new JButton("Book a Car");

    // Set fonts
    MainPageTitle.setFont(new Font("Segoe UI", Font.PLAIN, 24));
    WelcomeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));

    // Set horizontal alignment for labels
    MainPageTitle.setHorizontalAlignment(SwingConstants.CENTER);
    WelcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);

    // Set layout manager
    getContentPane().setLayout(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(10, 0, 10, 0);
    gbc.anchor = GridBagConstraints.CENTER;
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.gridx = 0;
    gbc.weightx = 1.0; // Ensure the component expands horizontally

    // Add components to the layout
    gbc.gridy = 0;
    getContentPane().add(MainPageTitle, gbc);

    gbc.gridy = 1;
    getContentPane().add(WelcomeLabel, gbc);

    // Center the buttons without stretching
    gbc.fill = GridBagConstraints.NONE; // Prevent buttons from stretching

    gbc.gridy = 2;
    gbc.insets = new Insets(10, 100, 10, 100); // Add insets to center the button
    getContentPane().add(BookACarButton, gbc);
    
    // Book A Car Button
    BookACarButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent evt) {
            BookACarButtonActionPerformed(evt);
        }
    });

    // Finalize the layout
    pack();
    setSize(400, 400);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public void BookACarButtonActionPerformed(ActionEvent evt) {
        BookingPage bookingPage = new BookingPage(user);
        bookingPage.setVisible(true);
        this.dispose(); 
    }
    
}

