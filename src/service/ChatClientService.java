package service;

import java.io.*;
import java.net.Socket;

/*
 * Client networking service.
 *
 * Handles:
 * - Connecting to server
 * - Sending messages
 * - Receiving messages
 */
public class ChatClientService {

    private Socket socket;

    private BufferedReader reader;

    private PrintWriter writer;

    private String host;

    private int port;

    public ChatClientService(
            String host,
            int port) {

        this.host = host;
        this.port = port;

    }

    /*
     * Connect client to server
     */
    public boolean connect(String username) {

        try {

            socket = new Socket(
                    host,
                    port);

            reader = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()));

            writer = new PrintWriter(
                    socket.getOutputStream(),
                    true);

            /*
             * First message sent is username
             */
            writer.println(username);

            return true;

        } catch (IOException exception) {

            System.out.println(
                    "Connection failed : "
                            + exception.getMessage());

            return false;

        }

    }

    /*
     * Send message to server
     */
    public void sendMessage(
            String message) {

        if (writer != null) {

            writer.println(message);

        }

    }

    /*
     * Listen continuously
     *
     * Runs in separate thread
     */
    public void receiveMessages(
            MessageListener listener) {

        Thread receiverThread = new Thread(() -> {

            try {

                String message;

                while ((message = reader.readLine()) != null) {

                    listener.onMessageReceived(
                            message);

                }

            } catch (IOException exception) {

                listener.onMessageReceived(
                        "Disconnected from server");

            }

        });

        receiverThread.start();

    }

    /*
     * Disconnect client
     */
    public void disconnect() {

        try {

            if (writer != null) {

                writer.println("/quit");

            }

            if (socket != null) {

                socket.close();

            }

        } catch (IOException exception) {

            System.out.println(
                    "Disconnect error");

        }

    }

    /*
     * Callback interface
     *
     * GUI implements this
     */
    public interface MessageListener {

        void onMessageReceived(String message);

    }

}