package bombastic.menu.loginmenu;

import java.io.IOException;

import bombastic.Controller;
import bombastic.Model;
import bombastic.networking.Client;

public class LoginMenuController {

    private final LoginModel loginModel = new LoginModel();
    private final LoginMenuView view;
    private final Client client;
    private final Controller parent;

    public LoginMenuController(Model model, Controller parent, Client client) {
        this.client = client;
        this.parent = parent;
        view = new LoginMenuView(model, loginModel);
        view.setOnConnect(() -> connect());
        view.setOnMainMenu(() -> parent.showMainMenu());
    }

    private void connect() {
        String username = loginModel.usernameProperty().get().trim();
        String address = loginModel.addressProperty().get().trim();
        if (username.isEmpty()) {
            loginModel.statusProperty().set("Please enter a username");
            return;
        }
        try {
            int port = Integer.parseInt(loginModel.portProperty().get().trim());
            client.connect(address, port, username);
            loginModel.statusProperty().set("");
            parent.showChatMenu();
        } catch (NumberFormatException e) {
            loginModel.statusProperty().set("Login failed: the port must be a number");
        } catch (IOException e) {
            loginModel.statusProperty().set("Login failed: no server at " + address);
        }
    }

    public LoginMenuView getView() {
        return view;
    }
}