package com.mycompany.calculadorasocketcs;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 *
 * @author julia
 */
public class Servidor {

    public static void main(String[] args) {

        ServerSocket servidor = null;
        Socket sc = null;
        DataInputStream in;
        DataOutputStream out;
        
        final int PUERTO = 5000;

        try {
            servidor = new ServerSocket(PUERTO);
            System.out.println("Servidor iniciado!");
            
            while(true){
                System.out.println("Esperando conexion");
                
                //espero a que el cliente se conecte
                sc =servidor.accept();
                System.out.println("Cliente conectado");
                
                in = new DataInputStream(sc.getInputStream());
                out = new DataOutputStream(sc.getOutputStream());
                
                int num1 = in.readInt();
                String operador = in.readUTF();
                int num2 = in.readInt();
                
                System.out.println("La operacion que enviada fue: "  + num1 + " " + operador + " " + num2);
                
                int resultado = 0;
                
                switch(operador){
                    case "+":
                        resultado = num1 + num2;
                        break;
                    case "-":
                        resultado = num1 - num2;
                        break;
                    case "*":
                        resultado = num1 * num2;
                        break;
                    case "/":
                        if(num2 != 0){
                            resultado = num1 / num2;
                        }else{
                            System.out.println("El denominador tiene que ser distinto de 0");
                        }
                        break;
                    default:
                        System.out.println("Ingresa un operador valido.");
                }
                //respuesta desde el servidor
                out.writeInt(resultado);
                               
                sc.close();
                System.out.println("Cliente desconectado");
            }
        } catch (IOException ex) {
            System.getLogger(Servidor.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}
