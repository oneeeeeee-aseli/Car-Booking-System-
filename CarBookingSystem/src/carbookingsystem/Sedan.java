/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carbookingsystem;

/**
 *
 * @author admin
 */

public class Sedan extends Vehicle {
    public Sedan(String brand, String model, double pricePerHour) {
        super(brand, model, pricePerHour);
    }

    @Override
    public String getName() {
        return brand + " " + model;
    }
}

