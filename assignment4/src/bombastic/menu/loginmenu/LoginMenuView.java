package bombastic.menu.loginmenu;

import bombastic.Model;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class LoginMenuView extends VBox {

    private final TextField usernameField = new TextField();
    private final TextField addressField = new TextField();
    private final TextField portField = new TextField();
    private final Label statusLabel = new Label();
    private final Button connectButton = new Button("Connect");
    private final Button mainMenuButton = new Button("Main menu");

    public LoginMenuView(Model model, LoginModel loginModel) {
        super(10);
        setAlignment(Pos.CENTER);

        usernameField.setPromptText("Username");
        addressField.setPromptText("Server address");
        portField.setPromptText("Port");
        usernameField.getStyleClass().add("menu-choice");
        addressField.getStyleClass().add("menu-choice");
        portField.getStyleClass().add("menu-choice");
        connectButton.getStyleClass().add("menu-choice");
        mainMenuButton.getStyleClass().add("menu-choice");
        statusLabel.getStyleClass().add("info-text");

        usernameField.textProperty().bindBidirectional(loginModel.usernameProperty());
        addressField.textProperty().bindBidirectional(loginModel.addressProperty());
        portField.textProperty().bindBidirectional(loginModel.portProperty());
        statusLabel.textProperty().bind(loginModel.statusProperty());

        getChildren().addAll(createLabel("Username"), usernameField, createLabel("Server address"), addressField,
                createLabel("Port"), portField, connectButton, mainMenuButton, statusLabel);
        backgroundProperty().bind(model.backgroundProperty());
    }

    private Label createLabel(String text) {
        Label label = new Label(text);
        label.getStyleClass().add("info-text");
        return label;
    }

    public void setOnConnect(Runnable action) {
        connectButton.setOnAction(e -> action.run());
    }

    public void setOnMainMenu(Runnable action) {
        mainMenuButton.setOnAction(e -> action.run());
    }
}