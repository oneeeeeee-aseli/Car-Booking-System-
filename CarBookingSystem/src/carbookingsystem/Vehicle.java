/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package carbookingsystem;

/**
 *
 * @author admin
 */

public abstract class Vehicle {
    
    protected String brand;
    protected String model;
    protected double pricePerHour;

    public Vehicle(String brand, String model, double pricePerHour) {
        this.brand = brand;
        this.model = model;
        this.pricePerHour = pricePerHour;
    }

    public abstract String getName();

    // Getters for brand, model, and pricePerHour
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getPricePerHour() {
        return pricePerHour;
    }

    @Override
    public String toString() {
        return brand + " " + model + " (RM" + pricePerHour + "/hr)";
    }
}