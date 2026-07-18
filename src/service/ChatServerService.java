package service;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/*
 * Main server class.
 *
 * Responsibilities:
 * - Start server
 * - Accept client connections
 * - Maintain connected clients
 * - Broadcast messages
 */
public class ChatServerService {

    private int port;

    private ServerSocket serverSocket;

    /*
     * Thread-safe collection.
     *
     * Stores all active client handlers.
     */
    private Set<ClientHandler> clients = new CopyOnWriteArraySet<>();

    public ChatServerService(int port) {

        this.port = port;
    }

    /*
     * Starts the server.
     */
    public void startServer() {

        try {

            serverSocket = new ServerSocket(port);

            System.out.println(
                    "================================");

            System.out.println(
                    "Chat Server Started");

            System.out.println(
                    "Running on port : "
                            + port);

            System.out.println(
                    "Waiting for clients...");

            System.out.println(
                    "================================");

            while (true) {

                /*
                 * Accept new client
                 */
                Socket socket = serverSocket.accept();

                System.out.println(
                        "New client connected : "
                                + socket.getInetAddress());

                ClientHandler handler = new ClientHandler(
                        socket,
                        this);

                clients.add(handler);

                Thread thread = new Thread(handler);

                thread.start();

            }

        } catch (IOException exception) {

            System.out.println(
                    "Server error : "
                            + exception.getMessage());

        }

    }

    /*
     * Send message to every client.
     */
    public void broadcast(
            String message,
            ClientHandler sender) {

        for (ClientHandler client : clients) {

            client.sendMessage(message);

        }

    }

    /*
     * Remove disconnected user.
     */
    public void removeClient(
            ClientHandler client) {

        clients.remove(client);

        System.out.println(
                "Client removed");

    }

    public Set<ClientHandler> getClients() {

        return clients;
    }

    /*
     * Stop server safely.
     */
    public void shutdown() {

        try {

            if (serverSocket != null)
                serverSocket.close();

        } catch (IOException exception) {

            System.out.println(
                    "Shutdown error");

        }

    }

}