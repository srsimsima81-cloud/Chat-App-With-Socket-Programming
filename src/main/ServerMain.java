package main;

import service.ChatServerService;

public class ServerMain {

    public static void main(String[] args) {

        int PORT = 5000;

        ChatServerService server = new ChatServerService(PORT);

        server.startServer();

    }

}