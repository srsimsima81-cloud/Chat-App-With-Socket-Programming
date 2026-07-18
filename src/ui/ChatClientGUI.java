package ui;

import service.ChatClientService;
import utility.Validator;

import javax.swing.*;
import java.awt.*;

/*
 * Main desktop interface
 */
public class ChatClientGUI extends JFrame {

    private JTextArea chatArea;

    private JTextField messageField;

    private JButton sendButton;

    private JLabel statusLabel;

    private ChatClientService client;

    private String username;

    public ChatClientGUI() {

        initializeUI();

    }

    private void initializeUI() {

        setTitle(
                "Java Socket Chat Application");

        setSize(
                600,
                450);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        chatArea = new JTextArea();

        chatArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        messageField = new JTextField();

        sendButton = new JButton("Send");

        statusLabel = new JLabel(
                "Disconnected");

        JPanel bottomPanel = new JPanel(
                new BorderLayout(10, 10));

        bottomPanel.add(
                messageField,
                BorderLayout.CENTER);

        bottomPanel.add(
                sendButton,
                BorderLayout.EAST);

        JPanel mainPanel = new JPanel(
                new BorderLayout(10, 10));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        10,
                        10,
                        10));

        mainPanel.add(
                statusLabel,
                BorderLayout.NORTH);

        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER);

        mainPanel.add(
                bottomPanel,
                BorderLayout.SOUTH);

        add(mainPanel);

        sendButton.addActionListener(
                e -> sendMessage());

        messageField.addActionListener(
                e -> sendMessage());

    }

    /*
     * Connect to server
     */
    public void connectToServer() {

        username = JOptionPane.showInputDialog(
                this,
                "Enter Username");

        if (!Validator.validateUsername(username)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username");

            System.exit(0);

        }

        client = new ChatClientService(
                "localhost",
                5000);

        if (client.connect(username)) {

            statusLabel.setText(
                    "Connected as : "
                            + username);

            chatArea.append(
                    "Connected to server\n");

            client.receiveMessages(
                    message -> {

                        SwingUtilities.invokeLater(
                                () -> {

                                    chatArea.append(
                                            message
                                                    + "\n");

                                });

                    });

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Server unavailable");

        }

    }

    private void sendMessage() {

        String message = messageField.getText();

        if (Validator.validateMessage(message)) {

            client.sendMessage(
                    message);

            messageField.setText("");

        }

    }

    @Override
    public void dispose() {

        if (client != null) {

            client.disconnect();

        }

        super.dispose();

    }

}