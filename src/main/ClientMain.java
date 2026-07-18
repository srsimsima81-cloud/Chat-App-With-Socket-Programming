package main;

import ui.ChatClientGUI;

public class ClientMain {

    public static void main(String[] args) {

        ChatClientGUI gui = new ChatClientGUI();

        gui.setVisible(true);

        gui.connectToServer();

    }

}