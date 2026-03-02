/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.landonhaney.lab_client;

/**
 *
 * @author landonhaney
 */
import java.awt.event.*;

public class WinListener extends WindowAdapter{
    //method
    
    @Override
    public void windowClosing(WindowEvent e) {
        System.exit(0);
    }
    
    //contructor
    public WinListener() {
        
    }
}
