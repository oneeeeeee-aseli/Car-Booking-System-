/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package carbookingsystem;

/**
 *
 * @author admin
 */

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class BookingPage extends JFrame {

    private JComboBox<String> categoryComboBox;
    private JComboBox<String> carComboBox;
    private JTextField hoursTextField;
    private JButton cashButton; // Button for Cash payment
    private JButton onlineTransferButton; // Button for Online Transfer payment
    private JLabel paymentMethodLabel; // Label for payment method
    private JButton backButton;

    private User user;

    private HashMap<String, Double> carPrices;
    private HashMap<String, Vehicle[]> vehicleCategories;

    public BookingPage(User user) {
        this.user = user;
        initializeCarPrices();
        initializeVehicleCategories();
        customInitComponents();
    }

    private void initializeCarPrices() {
        carPrices = new HashMap<>();
        // Populate car prices
        carPrices.put("Toyota Camry", 20.0);
        carPrices.put("Honda Accord", 18.0);
        carPrices.put("Chevrolet Malibu", 17.0);
        carPrices.put("Honda Odyssey", 25.0);
        carPrices.put("Toyota Sienna", 24.0);
        carPrices.put("Chrysler Pacifica", 23.0);
        carPrices.put("Ford Explorer", 30.0);
        carPrices.put("Chevrolet Tahoe", 28.0);
        carPrices.put("Honda CR-V", 27.0);
    }

    private void initializeVehicleCategories() {
        vehicleCategories = new HashMap<>();
        // Populate vehicle categories
        vehicleCategories.put("Sedan", new Vehicle[]{
                new Sedan("Toyota", "Camry", 20.0),
                new Sedan("Honda", "Accord", 18.0),
                new Sedan("Chevrolet", "Malibu", 17.0)
        });
        vehicleCategories.put("MPV", new Vehicle[]{
                new MPV("Honda", "Odyssey", 25.0),
                new MPV("Toyota", "Sienna", 24.0),
                new MPV("Chrysler", "Pacifica", 23.0)
        });
        vehicleCategories.put("SUV", new Vehicle[]{
                new SUV("Ford", "Explorer", 30.0),
                new SUV("Chevrolet", "Tahoe", 28.0),
                new SUV("Honda", "CR-V", 27.0)
        });
    }

    private void customInitComponents() {
        setTitle("Booking Page");

        // Initialize components
        JLabel categoryLabel = new JLabel("Choose Category:");
        categoryComboBox = new JComboBox<>(new String[]{"Sedan", "MPV", "SUV"});
        categoryComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateCarComboBox();
            }
        });

        JLabel carLabel = new JLabel("Choose Car:");
        carComboBox = new JComboBox<>();

        JLabel hoursLabel = new JLabel("Hours:");
        hoursTextField = new JTextField();

        cashButton = new JButton("Cash");
        cashButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                CashButtonActionPerformed(e);
            }
        });

        onlineTransferButton = new JButton("Online Transfer");
        onlineTransferButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                OnlineTransferButtonActionPerformed(e);
            }
        });

        paymentMethodLabel = new JLabel("Select Payment Method:");

        backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                backToMainPage();
            }
        });

        // Set layout manager
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST; // Align components to the left
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        // Add components to the layout
        add(categoryLabel, gbc);

        gbc.gridx = 1;
        add(categoryComboBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        add(carLabel, gbc);

        gbc.gridx = 1;
        add(carComboBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(hoursLabel, gbc);

        gbc.gridx = 1;
        add(hoursTextField, gbc);

        // Add payment method label
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2; // Span across two columns
        add(paymentMethodLabel, gbc);

        // Reset grid width for subsequent components
        gbc.gridwidth = 1;

        // Add cash button
        gbc.gridx = 0;
        gbc.gridy = 4;
        add(cashButton, gbc);

        // Add online transfer button
        gbc.gridx = 1;
        add(onlineTransferButton, gbc);

        // Add back button below payment method
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2; // Span across two columns
        add(backButton, gbc);

        // Finalize the layout
        pack();
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Initial update of car combo box
        updateCarComboBox();
    }

    private void updateCarComboBox() {
        String selectedCategory = (String) categoryComboBox.getSelectedItem();
        carComboBox.removeAllItems();

        if (selectedCategory == null) {
            return;
        }

        Vehicle[] vehicles = vehicleCategories.get(selectedCategory);
        if (vehicles != null) {
            for (Vehicle vehicle : vehicles) {
                String displayText = vehicle.getBrand() + " " + vehicle.getModel() + " (RM" + vehicle.getPricePerHour() + "/hr)";
                carComboBox.addItem(displayText);
            }
        }
    }

    private void bookCar(String paymentMethod) {
        String selectedCarText = (String) carComboBox.getSelectedItem();

        if (selectedCarText == null) {
            JOptionPane.showMessageDialog(this, "Please select a car.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String selectedCarName = selectedCarText.split(" \\(")[0];

        Vehicle selectedVehicle = null;
        Vehicle[] vehicles = vehicleCategories.get((String) categoryComboBox.getSelectedItem());
        if (vehicles != null) {
            for (Vehicle vehicle : vehicles) {
                if ((vehicle.getBrand() + " " + vehicle.getModel()).equals(selectedCarName)) {
                    selectedVehicle = vehicle;
                    break;
                }
            }
        }

        if (selectedVehicle == null) {
            JOptionPane.showMessageDialog(this, "Selected vehicle not found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String hoursText = hoursTextField.getText();

        if (hoursText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter the number of hours.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int hours;
        try {
            hours = Integer.parseInt(hoursText);
            if (hours <= 0) {
                throw new NumberFormatException("Hours must be positive.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number of hours.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double pricePerHour = selectedVehicle.getPricePerHour();
        double totalCost = pricePerHour * hours;

        // Display booking details in PaymentPage
        PaymentPage paymentPage = new PaymentPage(selectedVehicle.getBrand() + " " + selectedVehicle.getModel(), totalCost);
        paymentPage.setVisible(true);
        this.dispose();
    }

    private void backToMainPage() {
        MainPage mainPage = new MainPage(user);
        mainPage.setVisible(true);
        this.dispose();
    }

    public void OnlineTransferButtonActionPerformed(ActionEvent e) {
        bookCar("Online Transfer");
    }

    public void CashButtonActionPerformed(ActionEvent e) {
        bookCar("Cash");
    }

}