package ch.allgeier.maven.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class LoginPage {

    private final SelenideElement usernameField = $("#username");

    private final SelenideElement passwordField = $("#password");

    private final SelenideElement loginButton = $("button[type='submit']");

    private final SelenideElement flashMessage = $("#flash-container");

    @Step("Login-Seite öffnen")
    public void open(String baseUrl) {
        Selenide.open(baseUrl + "/login");
    }

    @Step("Mit Benutzer {username} anmelden")
    public void login(String username, String password) {
        usernameField.setValue(username);
        passwordField.setValue(password);
        loginButton.click();
    }

    @Step("Flash-Nachricht lesen")
    public String getFlashMessageText() {
        return flashMessage.getText();
    }
}
