package ru.qadesk.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import ru.qadesk.model.User;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class LoginPopup {

    private final SelenideElement title = $x("//h1[text()='Войти']");
    private final SelenideElement emailInput = $x("//input[@name='email']");
    private final SelenideElement passwordInput = $x("//input[@name='password']");
    private final SelenideElement submitButton = $x("//button[text()='Войти']");
    private final SelenideElement noAccountButton = $x("//button[text()='Нет аккаунта']");

    public SelenideElement titleElement() {
        return title;
    }

    @Step("Заполнить форму входа данными пользователя {user}")
    public LoginPopup fill(User user) {
        title.shouldBe(visible);
        emailInput.setValue(user.getEmail());
        passwordInput.setValue(user.getPassword());
        return this;
    }

    @Step("Нажать Войти")
    public void submit() {
        submitButton.click();
    }

    @Step("Перейти к форме регистрации")
    public RegistrationPopup goToRegistration() {
        noAccountButton.shouldBe(visible).click();
        return new RegistrationPopup();
    }
}
