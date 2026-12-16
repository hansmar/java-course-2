package bombastic.networking;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.function.Consumer;

import javafx.application.Platform;

public class Client {

    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private String username;
    private Consumer<Message> onMessage = message -> { };

    public void setOnMessage(Consumer<Message> onMessage) {
        this.onMessage = onMessage;
    }

    public void connect(String host, int port, String username) throws IOException {
        socket = new Socket();
        socket.connect(new InetSocketAddress(host, port), 3000);
        out = new ObjectOutputStream(socket.getOutputStream());
        in = new ObjectInputStream(socket.getInputStream());
        this.username = username;

        Thread listener = new Thread(() -> listen());
        listener.setDaemon(true);
        listener.start();

        send(new Message(MessageType.JOIN, username, null));
    }

    private void listen() {
        try {
            while (true) {
                Message message = (Message) in.readObject();
                // System.out.println("Client received: " + message + " on " + Thread.currentThread().getName());
                Platform.runLater(() -> onMessage.accept(message));
            }
        } catch (IOException | ClassNotFoundException e) {
            // System.out.println("Disconnected: " + e.getMessage());
        }
    }

    public void send(Message message) {
        try {
            out.writeObject(message);
            out.flush();
        } catch (IOException e) {
            System.out.println("Could not send: " + e.getMessage());
        }
    }

    public void disconnect() {
        if (isConnected()) {
            send(new Message(MessageType.EXIT, username, null));
            try {
                socket.close();
            } catch (IOException e) {
                // nothing more to do
            }
        }
    }

    public boolean isConnected() {
        return socket != null && socket.isConnected() && !socket.isClosed();
    }

    public String getUsername() {
        return username;
    }
}