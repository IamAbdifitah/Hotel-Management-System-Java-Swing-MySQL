import java.awt.*;
import javax.swing.*;/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author KCT
 */
public class Main {
    public static void main(String[] args) {
        // Create the splash screen instance
        Splash_Screan sp = new Splash_Screan();
        sp.setVisible(true); // Show splash screen
        LoginForm lg = new LoginForm();
        

        try {
            for (int i = 0; i <= 100; i++) {
                Thread.sleep(40);

                sp.loadingnum.setText(i + "%");
                sp.loadingbar.setValue(i);

                if (i == 100) {
                    sp.setVisible(false); // Close splash
                    
                    // ✅ Halkan kaliya abuur Dashboard
                   
                    lg.setVisible(true);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



    

