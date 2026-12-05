package server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import bombastic.networking.Message;
import bombastic.networking.MessageType;

public class ClientHandler implements Runnable {

    private final Socket socket;
    private final Server server;
    private ObjectOutputStream out;
    private String username;

    public ClientHandler(Socket socket, Server server) {
        this.socket = socket;
        this.server = server;
    }

    @Override
    public void run() {
        try {
            out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            while (true) {
                Message message = (Message) in.readObject();
                // System.out.println("Received: " + message);
                if (message.getType() == MessageType.JOIN) {
                    username = message.getSender();
                    server.join(this);
                } else if (message.getType() == MessageType.BROADCAST) {
                    server.broadcast(message);
                } else if (message.getType() == MessageType.EXIT) {
                    break;
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            // System.out.println("Connection lost: " + e.getMessage());
        } finally {
            server.leave(this);
            try {
                socket.close();
            } catch (IOException e) {
                // nothing more to do
            }
        }
    }

    public void send(Message message) {
        try {
            out.writeObject(message);
            out.flush();
        } catch (IOException e) {
            // System.out.println("Could not send to " + username);
        }
    }

    public String getUsername() {
        return username;
    }
}