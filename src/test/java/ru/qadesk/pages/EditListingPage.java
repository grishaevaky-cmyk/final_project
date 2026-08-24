package ru.qadesk.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class EditListingPage extends ListingFormPage {

    private final SelenideElement pageTitle = $x("//h1[text()='Редактировать объявление']");
    private final SelenideElement submitButton = $x("//button[text()='Сохранить изменения']");

    @Override
    protected SelenideElement pageTitle() {
        return pageTitle;
    }

    @Override
    protected SelenideElement submitButton() {
        return submitButton;
    }
}
