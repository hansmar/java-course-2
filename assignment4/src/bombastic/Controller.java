package bombastic;

import bombastic.game.GameController;
import bombastic.menu.chatmenu.ChatMenuController;
import bombastic.menu.loginmenu.LoginMenuController;
import bombastic.menu.mainmenu.MainMenuController;
import bombastic.menu.settingsmenu.SettingsMenuController;
import bombastic.networking.Client;

public class Controller {

    private final Model model = new Model();
    private final View view = new View();
    private final Client client = new Client();

    private final MainMenuController mainMenuController;
    private final SettingsMenuController settingsMenuController;
    private final LoginMenuController loginMenuController;
    private final ChatMenuController chatMenuController;
    private final GameController gameController;

    public Controller() {
        mainMenuController = new MainMenuController(model, this);
        settingsMenuController = new SettingsMenuController(model, this);
        loginMenuController = new LoginMenuController(model, this, client);
        chatMenuController = new ChatMenuController(model, this, client);
        gameController = new GameController(model, this);
        // System.out.println("All four sub-controllers created");
        showMainMenu();
    }

    public void showMainMenu() {
        view.show(mainMenuController.getView());
    }

    public void showSettingsMenu() {
        view.show(settingsMenuController.getView());
    }

    public void showChatMenu() {
        if (client.isConnected()) {
            view.show(chatMenuController.getView());
        } else {
            view.show(loginMenuController.getView());
        }
    }

    public void showGame() {
        // System.out.println("Start game, arena is: " + model.arenaProperty().get());
        view.show(gameController.getView());
        gameController.startNewRound();
    }

    public void shutdown() {
        gameController.shutdown();
        client.disconnect();
    }

    public View getView() {
        return view;
    }
}