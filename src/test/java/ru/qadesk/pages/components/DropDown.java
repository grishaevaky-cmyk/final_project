package ru.qadesk.pages.components;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class DropDown {

    private final String fieldName;

    public DropDown(String fieldName) {
        this.fieldName = fieldName;
    }

    private SelenideElement input() {
        return $x("//input[@name='" + fieldName + "']");
    }

    private SelenideElement arrow() {
        return $x("//input[@name='" + fieldName + "']/following-sibling::button");
    }

    private SelenideElement option(String value) {
        return $x("//input[@name='" + fieldName + "']/parent::div/following-sibling::div"
                + "//span[text()='" + value + "']");
    }

    public void select(String value) {
        arrow().shouldBe(visible).click();
        option(value).shouldBe(visible).click();
        input().shouldHave(com.codeborne.selenide.Condition.value(value));
    }

    public String value() {
        return input().getValue();
    }
}
