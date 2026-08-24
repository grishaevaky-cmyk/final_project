package ru.qadesk.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import ru.qadesk.model.User;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class RegistrationPopup {

    private final SelenideElement title = $x("//h1[text()='Зарегистрироваться']");
    private final SelenideElement emailInput = $x("//input[@name='email']");
    private final SelenideElement passwordInput = $x("//input[@name='password']");
    private final SelenideElement confirmPasswordInput = $x("//input[@name='submitPassword']");
    private final SelenideElement submitButton = $x("//button[text()='Создать аккаунт']");

    private final SelenideElement emailError = $x("//input[@name='email']/ancestor::div[3]/span");

    public SelenideElement titleElement() {
        return title;
    }

    public SelenideElement emailErrorElement() {
        return emailError;
    }

    @Step("Заполнить форму регистрации данными пользователя {user}")
    public RegistrationPopup fill(User user) {
        title.shouldBe(visible);
        emailInput.setValue(user.getEmail());
        passwordInput.setValue(user.getPassword());
        confirmPasswordInput.setValue(user.getPassword());
        return this;
    }

    @Step("Нажать Создать аккаунт")
    public void submit() {
        submitButton.click();
    }
}