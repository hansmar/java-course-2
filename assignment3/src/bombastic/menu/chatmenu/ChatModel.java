package bombastic.menu.chatmenu;

import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;

public class ChatModel {

    private final ListProperty<String> users = new SimpleListProperty<>(FXCollections.observableArrayList());
    private final StringProperty messages = new SimpleStringProperty("");
    private final StringProperty input = new SimpleStringProperty("");

    public ListProperty<String> usersProperty() {
        return users;
    }

    public StringProperty messagesProperty() {
        return messages;
    }

    public StringProperty inputProperty() {
        return input;
    }

    public void addMessage(String message) {
        messages.set(messages.get() + message + "\n");
        // System.out.println("All messages so far:\n" + messages.get());
    }

    public void addUser(String username) {
        users.add(username);
    }

    public void removeUser(String username) {
        users.remove(username);
    }
}