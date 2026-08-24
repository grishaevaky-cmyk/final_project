package ru.qadesk.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

public class ProfilePage {

    private final SelenideElement pageTitle = $x("//h1[text()='Мой профиль']");
    private final SelenideElement myListingsTitle = $x("//h1[text()='Мои объявления']");
    private final ElementsCollection myListings = $$x("//h1[text()='Мои объявления']/following::div[@class='card']");
    private final SelenideElement emailInput = $x("//input[@name='email']");

    @Step("Открыть личный кабинет")
    public ProfilePage openPage() {
        open("/profile");
        pageTitle.shouldBe(visible);
        myListingsTitle.shouldBe(visible);
        return this;
    }

    public ElementsCollection myListings() {
        return myListings;
    }

    public SelenideElement emailInputElement() {
        return emailInput;
    }
}
