package com.mycompany.calculadorasocketcs;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {
        
        final String HOST = "127.0.0.1";
        final int PUERTO = 5000;
        DataInputStream in;
        DataOutputStream out;
        
        try {
            Socket sc = new Socket(HOST,PUERTO);
            in = new DataInputStream(sc.getInputStream());
            out = new DataOutputStream(sc.getOutputStream());
            Scanner teclado = new Scanner(System.in);
            
            System.out.println("--Calculadora--\nAhora ingrese:");
            System.out.println("Primer numero: ");
            int num1 = teclado.nextInt();
            out.writeInt(num1);
            
            System.out.println("Operador: (+,-,*,/) ");
            String operador = teclado.next();
            out.writeUTF(operador);
            
            System.out.println("Segundo numero: ");
            int num2 = teclado.nextInt();
            out.writeInt(num2);
            
            int resultado = in.readInt();
            System.out.println("El resultado es: " + resultado);
            
            
            sc.close();
        } catch (IOException ex) {
            System.getLogger(Cliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        
    }
    
}
