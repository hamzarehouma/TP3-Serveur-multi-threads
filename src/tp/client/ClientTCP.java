package tp.client;

import java.io.*;
import java.net.*;

public class ClientTCP {

    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 1234);
            System.out.println("Connexion établie avec le serveur.");

            BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            String message;
            do {
                System.out.print("Client : ");
                message = input.readLine();
                out.println(message);
                String reponse = in.readLine();
                System.out.println("Serveur : " + reponse);
            } while (!message.equalsIgnoreCase("quit"));

            socket.close();
            System.out.println("Connexion fermée.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}