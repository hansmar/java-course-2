package bombastic.menu.chatmenu;

import bombastic.Controller;
import bombastic.Model;
import bombastic.networking.Client;
import bombastic.networking.Message;
import bombastic.networking.MessageType;

public class ChatMenuController {

    private final ChatModel chatModel = new ChatModel();
    private final ChatMenuView view;
    private final Client client;

    public ChatMenuController(Model model, Controller parent, Client client) {
        this.client = client;
        view = new ChatMenuView(model, chatModel);
        view.setOnSend(() -> sendMessage());
        view.setOnMainMenu(() -> parent.showMainMenu());
        client.setOnMessage(message -> receiveMessage(message));
    }

    private void sendMessage() {
        // System.out.println("Input was: [" + chatModel.inputProperty().get() + "]");
        String text = chatModel.inputProperty().get().trim();
        if (!text.isEmpty()) {
            client.send(new Message(MessageType.BROADCAST, client.getUsername(), text));
            chatModel.inputProperty().set("");
        }
    }

    private void receiveMessage(Message message) {
        // System.out.println("Updating GUI on thread: " + Thread.currentThread().getName());
        if (message.getType() == MessageType.JOIN) {
            chatModel.addUser(message.getSender());
            chatModel.addMessage(message.getSender() + " joined the chat");
        } else if (message.getType() == MessageType.EXIT) {
            chatModel.removeUser(message.getSender());
            chatModel.addMessage(message.getSender() + " left the chat");
        } else if (message.getType() == MessageType.BROADCAST) {
            chatModel.addMessage(message.getSender() + ": " + message.getText());
        }
    }

    public ChatMenuView getView() {
        return view;
    }
}