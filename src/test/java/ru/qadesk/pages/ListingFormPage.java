package ru.qadesk.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import ru.qadesk.model.Listing;
import ru.qadesk.pages.components.DropDown;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public abstract class ListingFormPage {

    protected final SelenideElement titleInput = $x("//input[@name='name']");
    protected final SelenideElement descriptionInput = $("textarea[name='description']");
    protected final SelenideElement priceInput = $x("//input[@name='price']");

    protected final DropDown category = new DropDown("category");
    protected final DropDown city = new DropDown("city");

    protected abstract SelenideElement pageTitle();

    protected abstract SelenideElement submitButton();

    private SelenideElement conditionRadio(String condition) {
        return $x("//input[@name='condition'][@value='" + condition + "']/following-sibling::div[1]");
    }

    @Step("Заполнить объявление: {listing}")
    public void fill(Listing listing) {
        pageTitle().shouldBe(visible);
        setTitle(listing.getTitle());
        category.select(listing.getCategory());
        selectCondition(listing.getCondition());
        city.select(listing.getCity());
        setDescription(listing.getDescription());
        setPrice(listing.getPrice());
    }

    @Step("Указать название {value}")
    public void setTitle(String value) {
        titleInput.shouldBe(visible).setValue(value);
    }

    @Step("Указать описание {value}")
    public void setDescription(String value) {
        descriptionInput.shouldBe(visible).setValue(value);
    }

    @Step("Указать стоимость {value}")
    public void setPrice(int value) {
        priceInput.shouldBe(visible).setValue(String.valueOf(value));
    }

    @Step("Выбрать состояние {condition}")
    public void selectCondition(String condition) {
        conditionRadio(condition).shouldBe(visible).click();
    }

    @Step("Отправить форму объявления")
    public void submit() {
        submitButton().shouldBe(visible).click();
    }
}