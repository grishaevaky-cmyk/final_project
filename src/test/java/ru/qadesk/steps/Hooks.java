package ru.qadesk.steps;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import io.qameta.allure.selenide.AllureSelenide;
import ru.qadesk.api.ListingApi;
import ru.qadesk.config.TestConfig;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverRunner.hasWebDriverStarted;

public class Hooks {

    private final TestContext context;
    private final ListingApi listingApi = new ListingApi();

    public Hooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void setUpSelenide() {
        Configuration.baseUrl = TestConfig.baseUrl();
        Configuration.browser = TestConfig.browser();
        Configuration.browserSize = TestConfig.browserSize();
        Configuration.headless = TestConfig.headless();
        Configuration.timeout = TestConfig.timeout();
        Configuration.pageLoadTimeout = TestConfig.pageLoadTimeout();

        SelenideLogger.addListener("AllureSelenide", new AllureSelenide().screenshots(true));
    }

    @After
    public void tearDown(Scenario scenario) {
        attachPageOnFailure(scenario);
        deleteCreatedListings();

        SelenideLogger.removeListener("AllureSelenide");
        closeWebDriver();
    }

    private void attachPageOnFailure(Scenario scenario) {
        if (scenario.isFailed() && hasWebDriverStarted()) {
            Allure.addAttachment("Страница в момент падения", "text/html",
                    new ByteArrayInputStream(webdriver().driver().source().getBytes(StandardCharsets.UTF_8)), ".html");
        }
    }

    private void deleteCreatedListings() {
        if (context.getUser() == null || context.getUser().getToken() == null) {
            return;
        }
        for (Integer id : context.getCreatedListingIds()) {
            listingApi.delete(context.getUser().getToken(), id);
        }
    }
}
