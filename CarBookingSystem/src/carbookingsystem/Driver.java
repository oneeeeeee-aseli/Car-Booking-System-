/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carbookingsystem;

/**
 *
 * @author admin
 */

public class Driver {
    public static void main(String args[]) {
    
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                UserDatabase userDatabase = new UserDatabase();
                new LoginPage(userDatabase).setVisible(true);
            }
        });
    }
    
}
