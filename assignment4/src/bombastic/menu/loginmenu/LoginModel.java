package bombastic.menu.loginmenu;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class LoginModel {

    private final StringProperty username = new SimpleStringProperty("");
    private final StringProperty address = new SimpleStringProperty("localhost");
    private final StringProperty port = new SimpleStringProperty("8888");
    private final StringProperty status = new SimpleStringProperty("");

    public StringProperty usernameProperty() {
        return username;
    }

    public StringProperty addressProperty() {
        return address;
    }

    public StringProperty portProperty() {
        return port;
    }

    public StringProperty statusProperty() {
        return status;
    }
}