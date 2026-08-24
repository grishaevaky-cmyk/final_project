package ru.qadesk.pages.components;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class Header {

    private final SelenideElement loginAndRegistrationButton = $x("//button[text()='Вход и регистрация']");
    private final SelenideElement placeListingButton = $x("//button[text()='Разместить объявление']");
    private final SelenideElement logoutButton = $x("//button[text()='Выйти']");
    private final SelenideElement userName = $("h3.profileText.name");

    @Step("Открыть форму входа и регистрации")
    public void openAuthForm() {
        loginAndRegistrationButton.shouldBe(visible).click();
    }

    @Step("Нажать Разместить объявление")
    public void clickPlaceListing() {
        placeListingButton.shouldBe(visible).click();
    }

    public SelenideElement logoutButtonElement() {
        return logoutButton;
    }

    public SelenideElement userNameElement() {
        return userName;
    }
}