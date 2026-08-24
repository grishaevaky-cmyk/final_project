package ru.qadesk.steps;

import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import ru.qadesk.api.AuthApi;
import ru.qadesk.pages.HomePage;
import ru.qadesk.pages.LoginPopup;
import ru.qadesk.pages.ProfilePage;
import ru.qadesk.utils.TestDataFactory;

import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;

public class AuthorizationSteps {

    private final TestContext context;
    private final AuthApi authApi = new AuthApi();
    private final HomePage homePage = new HomePage();
    private final LoginPopup loginPopup = new LoginPopup();
    private final ProfilePage profilePage = new ProfilePage();

    public AuthorizationSteps(TestContext context) {
        this.context = context;
    }

    @Дано("на сайте есть зарегистрированный пользователь")
    public void registeredUserExists() {
        context.setUser(authApi.register(TestDataFactory.uniqueUser()));
    }

    @Когда("пользователь входит на сайт под своими учётными данными")
    public void loginThroughUi() {
        homePage.header().openAuthForm();
        loginPopup.fill(context.getUser());
        loginPopup.submit();
    }

    @Дано("пользователь вошёл на сайт")
    public void userIsLoggedIn() {
        homePage.open();
        loginThroughUi();
        userIsAuthorized();
    }

    @Тогда("пользователь авторизован на сайте")
    public void userIsAuthorized() {
        homePage.header().logoutButtonElement().shouldBe(visible);
        homePage.header().userNameElement().shouldBe(visible);
    }

    @Тогда("пользователь не авторизован на сайте")
    public void userIsNotAuthorized() {
        homePage.header().logoutButtonElement().shouldNotBe(visible);
    }

    @Тогда("в личном кабинете отображается его email")
    public void profileShowsEmail() {
        profilePage.openPage().emailInputElement().shouldHave(value(context.getUser().getEmail()));
    }
}
