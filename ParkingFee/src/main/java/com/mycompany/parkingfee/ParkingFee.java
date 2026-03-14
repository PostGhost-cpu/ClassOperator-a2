/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.parkingfee;
/**
 *
 * @author lab_services_student
 */
import javax.swing.JOptionPane;
public class ParkingFee {

    public static void main(String[] args) {
        // Input
        int hours = Integer.parseInt(JOptionPane.showInputDialog("Enter number of parking hours"));
        double discount = Integer.parseInt(JOptionPane.showInputDialog("Enter discount percentage"));
        double vat = Integer.parseInt(JOptionPane.showInputDialog("Enter Value-Added Tax (VAT)"));
        
        // Output
        JOptionPane.showMessageDialog(null, "Hour(s) spend: " + hours + " Net Pay: R" + calculateParkingFee(int hours, double discount) + " Paid: R" + calculateParkingFee((int hours, double discount, double vat);
    }
    // Process
    public static double calculateParkingFee() { // Displays the cost for 1 hour of parking, which is R10
        return 10.0;
    }
    public static double calculateParkingFee(int hours) { 
    // Calculates and displays the total parking fee based on the number of hours parked
        double parkingfee = hours * 10;
        return parkingfee; 
    }
    public static double calculateParkingFee(int hours, double discount) { 
    // Calculates the parking fee based on the number of hours and applies a discount percentage
        double parkingfee = (hours * 10) - ((hours * 10) * discount);
        return parkingfee;
    }
    public static double calculateParkingFee((int hours, double discount, double vat) { 
    // Calculates the parking fee, applies the discount, and then adds VAT to the final amount
        double parkingfee = (hours * 10) - ((hours * 10) * discount) + (1.0 + vat);
        return parkingfee;
    }    
}
