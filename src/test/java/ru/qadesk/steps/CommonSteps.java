package ru.qadesk.steps;

import io.cucumber.java.ru.Дано;
import ru.qadesk.pages.HomePage;

public class CommonSteps {

    private final HomePage homePage = new HomePage();

    @Дано("открыта главная страница доски объявлений")
    public void openHomePage() {
        homePage.open();
    }
}