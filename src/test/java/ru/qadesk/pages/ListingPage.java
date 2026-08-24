package ru.qadesk.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class ListingPage {

    private final SelenideElement title = $x("//h1[not(contains(text(),'₽'))]");
    private final SelenideElement price = $x("//h1[contains(text(),'₽')]");
    private final SelenideElement description = $("p.spanGlobal");
    private final SelenideElement editButton = $x("//button[text()='Редактировать объявление']");
    private final SelenideElement deleteButton = $x("//button[text()='Удалить']");

    public SelenideElement titleElement() {
        return title;
    }

    public SelenideElement priceElement() {
        return price;
    }

    public SelenideElement descriptionElement() {
        return description;
    }

    @Step("Перейти к редактированию объявления")
    public EditListingPage clickEdit() {
        editButton.shouldBe(visible).click();
        return new EditListingPage();
    }

    @Step("Удалить объявление")
    public void clickDelete() {
        deleteButton.shouldBe(visible).click();
    }
}