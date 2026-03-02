/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.landonhaney.lab_client;


import java.awt.*;

import java.awt.event.*;

import java.io.*;
import java.net.Socket;

/**
 *
 * @author landonhaney
 */
public class Lab_client extends Frame implements ActionListener, TextListener {
    //field
    
    private TextArea dialog;
    private TextField message;
    private BufferedReader br;
    private BufferedWriter bw;
    
    //constructor
    public Lab_client() {     //graphic
        super("1 to 1 communication GUI");
        setBounds(100,200,500, 500);
        Font font = new Font("Times New Romans", Font.BOLD, 20);
        
        Label lb1 = new Label("Dialog Box: Client Side", Label.CENTER);
        lb1.setForeground(Color.blue);
        lb1.setFont(font);
        add(lb1, BorderLayout.NORTH);

        dialog = new TextArea("", 0, 0, TextArea.SCROLLBARS_VERTICAL_ONLY);
        add(dialog, BorderLayout.CENTER);
        
        Label lb2 = new Label("Message:");
        message = new TextField(30);
        message.addActionListener(this);
        Panel p = new Panel();
        p.add(lb2); p.add(message);
        add(p, BorderLayout.SOUTH);

        addWindowListener(new WinListener());
        setVisible(true);
    }
    
    
    //method
    
    public void runClient(){    //tcp contruction by socket
        try {
            //socket creation
            Socket socket = new Socket("localhost", 3000);
            dialog.append(socket.getInetAddress().getHostName() + " connected.\n");
                       
            //io stream set up
            br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            dialog.append("IO Stream Set Up.\n");
            dialog.append("----------------------------------------\n");

            
            //communication
            while (true) {
                String sm = br.readLine();

                if (sm.equals("quit")) {
                    dialog.append("Socket Close\n");
                    bw.flush();
                    break;
                }

                dialog.append("Server: " + sm + "\n");
            }
            
            
            //socket close
            socket.close();
            
        } catch (IOException ioe) {
            System.out.println("ioe");
        }
    }

    
    public static void main(String[] args) {
        Lab_client lc = new Lab_client();
        lc.runClient();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String cm = (String)message.getText();
            message.setText("");
            dialog.append("Send>> " + cm + "\n");
            bw.write(cm + "\n");
            bw.flush();
        } catch (IOException ioe){
            System.out.println("ioe");
        }
    }

    @Override
    public void textValueChanged(TextEvent e) {
        
    }
}
