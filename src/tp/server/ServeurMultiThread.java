package tp.server;



import java.io.*;
import java.net.*;

public class ServeurMultiThread {
    public static void main(String[] args) {
        int port = 1234; 
        int clientCount = 0;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("=== Serveur multi-thread démarré sur le port " + port + " ===");

     
            while (true) {
                // Attente d'un client
                Socket clientSocket = serverSocket.accept();
                clientCount++;

               
                System.out.println("\n--> Nouveau client connecté !");
                System.out.println("Adresse IP : " + clientSocket.getRemoteSocketAddress());
                System.out.println("Client n°" + clientCount);

               
                ClientHandler clientHandler = new ClientHandler(clientSocket, clientCount);
                clientHandler.start(); 
            }

        } catch (IOException e) {
            System.err.println("Erreur du serveur : " + e.getMessage());
        }
    }
}
