package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/*
 * Represents a single chat message.
 * Stores sender, content and timestamp.
 */
public class Message {

    private String sender;
    private String content;
    private String timestamp;

    public Message(String sender, String content) {

        this.sender = sender;
        this.content = content;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        this.timestamp = LocalDateTime.now().format(formatter);
    }

    public String getSender() {
        return sender;
    }

    public String getContent() {
        return content;
    }

    public String getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {

        return "[" + timestamp + "] "
                + sender + ": "
                + content;
    }
}