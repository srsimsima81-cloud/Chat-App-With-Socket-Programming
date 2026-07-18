package service;

import model.Message;
import repository.ChatLogRepository;

import java.io.*;
import java.net.Socket;

/*
 * Handles communication
 * with a single client.
 */
public class ClientHandler implements Runnable {

    private Socket socket;

    private ChatServerService server;

    private BufferedReader reader;

    private PrintWriter writer;

    private String username;

    private ChatLogRepository repository = new ChatLogRepository();

    public ClientHandler(
            Socket socket,
            ChatServerService server) {

        this.socket = socket;
        this.server = server;

    }

    @Override
    public void run() {

        try {

            reader = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()));

            writer = new PrintWriter(
                    socket.getOutputStream(),
                    true);

            /*
             * First message from client
             * is username.
             */
            username = reader.readLine();

            System.out.println(
                    username +
                            " joined chat");

            server.broadcast(
                    username +
                            " joined the chat",
                    this);

            String message;

            while ((message = reader.readLine()) != null) {

                if (message.equalsIgnoreCase("/quit")) {

                    break;

                }

                Message chatMessage = new Message(
                        username,
                        message);

                repository.saveMessage(
                        chatMessage);

                server.broadcast(
                        chatMessage.toString(),
                        this);

            }

        } catch (IOException exception) {

            System.out.println(
                    "Connection lost with "
                            + username);

        }

        finally {

            closeConnection();

        }

    }

    /*
     * Send message to client
     */
    public void sendMessage(
            String message) {

        writer.println(message);

    }

    /*
     * Close client connection
     */
    private void closeConnection() {

        try {

            server.removeClient(this);

            server.broadcast(
                    username +
                            " left the chat",
                    this);

            socket.close();

        } catch (IOException exception) {

            System.out.println(
                    "Error closing connection");

        }

    }

    public String getUsername() {

        return username;

    }

}