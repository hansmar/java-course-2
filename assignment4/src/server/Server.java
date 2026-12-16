package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

import bombastic.networking.Message;
import bombastic.networking.MessageType;

public class Server {

    private final List<ClientHandler> clients = new ArrayList<>();

    public void start(int port) {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server listening on port " + port);
            while (true) {
                Socket socket = serverSocket.accept();
                // System.out.println("Connection from " + socket.getInetAddress());
                ClientHandler handler = new ClientHandler(socket, this);
                Thread thread = new Thread(handler);
                thread.start();
            }
        } catch (IOException e) {
            System.out.println("Server stopped: " + e.getMessage());
        }
    }

    public synchronized void join(ClientHandler newClient) {
        for (ClientHandler client : clients) {
            newClient.send(new Message(MessageType.JOIN, client.getUsername(), null));
        }
        clients.add(newClient);
        broadcast(new Message(MessageType.JOIN, newClient.getUsername(), null));
        System.out.println(newClient.getUsername() + " joined. Online: " + clients.size());
    }

    public synchronized void leave(ClientHandler client) {
        if (clients.remove(client)) {
            broadcast(new Message(MessageType.EXIT, client.getUsername(), null));
            System.out.println(client.getUsername() + " left. Online: " + clients.size());
        }
    }

    public synchronized void broadcast(Message message) {
        // System.out.println("Broadcasting: " + message);
        for (ClientHandler client : clients) {
            client.send(message);
        }
    }
}