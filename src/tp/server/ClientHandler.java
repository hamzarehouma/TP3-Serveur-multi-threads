package tp.server;


import java.io.*;
import java.net.*;

public class ClientHandler extends Thread {
    private Socket clientSocket;
    private int clientNumber;

    public ClientHandler(Socket socket, int number) {
        this.clientSocket = socket;
        this.clientNumber = number;
    }

    @Override
    public void run() {
        try {
           
            BufferedReader in = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream())
            );
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

         
            out.println("Bienvenue Client n°" + clientNumber + " !");
            out.println("Votre adresse IP : " + clientSocket.getRemoteSocketAddress());

            String message;
            while ((message = in.readLine()) != null) {
                if (message.equalsIgnoreCase("exit")) {
                    out.println("Déconnexion...");
                    break;
                }
                System.out.println("[Client " + clientNumber + "] " + message);

               
                out.println("Serveur : " + message.toUpperCase());
            }

            // Fermeture de la connexion
            clientSocket.close();
            System.out.println("Client n°" + clientNumber + " déconnecté.");

        } catch (IOException e) {
            System.err.println("Erreur avec le client n°" + clientNumber + " : " + e.getMessage());
        }
    }
}

