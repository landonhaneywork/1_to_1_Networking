package com.landonhaney.lab_server;

import java.io.*;
import java.util.*;

import javax.swing.border.Border;

import java.net.*;
import java.awt.*;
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
