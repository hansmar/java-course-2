package bombastic.networking;

import java.io.Serializable;

public class Message implements Serializable {

    private final MessageType type;
    private final String sender;
    private final String text;

    public Message(MessageType type, String sender, String text) {
        this.type = type;
        this.sender = sender;
        this.text = text;
    }

    public MessageType getType() {
        return type;
    }

    public String getSender() {
        return sender;
    }

    public String getText() {
        return text;
    }

    @Override
    public String toString() {
        return type + " from " + sender + ": " + text;
    }
}