package ru.qadesk.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import ru.qadesk.pages.components.DropDown;
import ru.qadesk.pages.components.Header;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;

public class HomePage {

    private final SelenideElement searchInput = $("input[placeholder='Я хочу купить...']");
    private final SelenideElement applyFiltersButton = $x("//button[text()='Применить']");
    private final ElementsCollection cards = $$(".card");

    private final DropDown categoryFilter = new DropDown("category");
    private final DropDown cityFilter = new DropDown("city");

    private final Header header = new Header();

    public Header header() {
        return header;
    }

    @Step("Открыть главную страницу")
    public HomePage open() {
        Selenide.open("/");
        searchInput.shouldBe(visible);
        return this;
    }

    @Step("Найти объявление {title} в категории {category}, город {city}")
    public HomePage searchListing(String title, String category, String city) {
        searchInput.shouldBe(visible).setValue(title);
        categoryFilter.select(category);
        cityFilter.select(city);
        applyFiltersButton.click();
        return this;
    }

    public ElementsCollection cards() {
        return cards;
    }

    public SelenideElement cardByTitle(String title) {
        return cards.findBy(text(title));
    }

    @Step("Открыть объявление {title}")
    public ListingPage openListing(String title) {
        cardByTitle(title).shouldBe(visible).click();
        return new ListingPage();
    }
}
