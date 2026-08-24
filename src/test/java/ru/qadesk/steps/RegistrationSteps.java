package ru.qadesk.steps;

import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import io.cucumber.java.ru.Дано;
import ru.qadesk.api.AuthApi;
import ru.qadesk.model.User;
import ru.qadesk.pages.HomePage;
import ru.qadesk.pages.RegistrationPopup;
import ru.qadesk.utils.TestDataFactory;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;

public class RegistrationSteps {

    private final TestContext context;
    private final HomePage homePage = new HomePage();
    private final RegistrationPopup registrationPopup = new RegistrationPopup();
    private final AuthApi authApi = new AuthApi();

    public RegistrationSteps(TestContext context) {
        this.context = context;
    }

    @Дано("подготовлены данные нового пользователя")
    public void prepareNewUser() {
        context.setUser(TestDataFactory.uniqueUser());
    }

    @Когда("пользователь регистрируется на сайте")
    public void registerThroughUi() {
        openRegistrationForm();
        registrationPopup.fill(context.getUser());
        registrationPopup.submit();
    }

    @Когда("пользователь пытается зарегистрироваться с тем же email")
    public void registerWithBusyEmail() {
        openRegistrationForm();
        registrationPopup.fill(context.getUser());
        registrationPopup.submit();
    }

    @Тогда("форма регистрации сообщает об ошибке")
    public void registrationFormShowsError() {
        registrationPopup.titleElement().shouldBe(visible);
        registrationPopup.emailErrorElement().shouldBe(visible).shouldHave(text("Ошибка"));
    }

    private void openRegistrationForm() {
        homePage.header().openAuthForm();
        new ru.qadesk.pages.LoginPopup().goToRegistration();
    }
}
