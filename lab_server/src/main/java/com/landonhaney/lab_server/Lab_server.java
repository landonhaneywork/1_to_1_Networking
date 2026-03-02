/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


package com.landonhaney.lab_server;



/**
 *
 * @author landonhaney
 */

import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.net.*;

public class Lab_server extends Frame implements ActionListener, TextListener {

    
    //feild
    private TextArea dialog;
    private TextField message;
    private BufferedReader br;
    private BufferedWriter bw;
    
    
    
    //constructor: graphic
    
    public Lab_server() {
        super("1 to 1 communication GUI");
        setBounds(100,200,500, 500);
        Font font = new Font("Times New Romans", Font.BOLD, 20);
        
        Label lb1 = new Label("Dialog Box: Server Side", Label.CENTER);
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
    void runServer() {     //build network
        try {
            //1. Create Server socket
            ServerSocket server = new ServerSocket(3000, 10);
            dialog.append("Connecting......... \n");

            //2. Accept()
            Socket socket = server.accept();

            //3. IO streaming
            br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            dialog.append(socket.getInetAddress().getHostAddress() + " connected.\n");
            dialog.append("IO Stream Set Up.\n");
            dialog.append("----------------------------------------\n");

            //4. Communication
            while (true) {
                String cm = br.readLine();

                if (cm.equals("quit")) {
                    dialog.append("Client Exiting...\n");
                    bw.write("Bye Client.\n");
                    bw.write("Socket Close.\n");
                    bw.flush();
                    break;
                }

                dialog.append("Client: " + cm + "\n");
            }

            //5. Close Socket
            dialog.append("Closing the socket...\n");
            dialog.append("Socket Close\n");
            socket.close();


        } catch (IOException ioe) {
            System.out.println("ioe");
        }


    }
    
    
    public static void main(String[] args) {
        Lab_server ls = new Lab_server();
        ls.runServer();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String sm = (String)message.getText();
            message.setText("");
            dialog.append("Send>> " + sm + "\n");
            bw.write(sm + "\n");
            bw.flush();
        } catch (IOException ioe){
            System.out.println("ioe");
        }
    }

    @Override
    public void textValueChanged(TextEvent e) {
        
    }
}
