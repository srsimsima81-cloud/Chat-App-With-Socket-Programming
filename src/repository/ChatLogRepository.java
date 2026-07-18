package repository;

import model.Message;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/*
 * Handles saving chat messages
 * into local file storage.
 */
public class ChatLogRepository {

    private static final String FILE_PATH = "logs/chat-log.txt";

    /*
     * Saves message into log file
     */
    public synchronized void saveMessage(Message message) {

        try {

            FileWriter fileWriter = new FileWriter(FILE_PATH, true);

            PrintWriter writer = new PrintWriter(fileWriter);

            writer.println(message.toString());

            writer.close();

        } catch (IOException exception) {

            System.out.println(
                    "Unable to save chat log: "
                            + exception.getMessage());

        }

    }

}