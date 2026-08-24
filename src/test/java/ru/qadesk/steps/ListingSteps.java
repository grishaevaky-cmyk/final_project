package ru.qadesk.steps;

import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import ru.qadesk.api.ListingApi;
import ru.qadesk.model.Listing;
import ru.qadesk.pages.CreateListingPage;
import ru.qadesk.pages.EditListingPage;
import ru.qadesk.pages.HomePage;
import ru.qadesk.pages.ListingPage;
import ru.qadesk.pages.ProfilePage;
import ru.qadesk.utils.TestDataFactory;

import java.util.Locale;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;

public class ListingSteps {

    private final TestContext context;
    private final ListingApi listingApi = new ListingApi();
    private final HomePage homePage = new HomePage();
    private final CreateListingPage createListingPage = new CreateListingPage();
    private final EditListingPage editListingPage = new EditListingPage();
    private final ProfilePage profilePage = new ProfilePage();
    private ListingPage listingPage = new ListingPage();

    public ListingSteps(TestContext context) {
        this.context = context;
    }

    @Дано("у пользователя есть объявление")
    public void userHasListing() {
        Listing listing = listingApi.create(context.getUser().getToken(), TestDataFactory.randomListing());
        context.setListing(listing);
        context.rememberCreatedListing(listing.getId());
    }

    @Когда("пользователь публикует объявление в категории {string}")
    public void publishListing(String category) {
        Listing listing = TestDataFactory.listingInCategory(category);
        context.setListing(listing);

        homePage.header().clickPlaceListing();
        createListingPage.fill(listing);
        createListingPage.submit();
    }

    @Когда("пользователь открывает своё объявление")
    public void openOwnListing() {
        Listing listing = context.getListing();
        homePage.open()
                .searchListing(listing.getTitle(), listing.getCategory(), listing.getCity());
        listingPage = homePage.openListing(listing.getTitle());
        listingPage.titleElement().shouldHave(text(listing.getTitle()));
    }

    @Когда("пользователь меняет название, описание и стоимость объявления")
    public void editListing() {
        Listing listing = context.getListing();
        listingPage.clickEdit();

        listing.setTitle(TestDataFactory.uniqueTitle())
                .setDescription(TestDataFactory.randomDescription())
                .setPrice(TestDataFactory.randomPrice());

        editListingPage.setTitle(listing.getTitle());
        editListingPage.setDescription(listing.getDescription());
        editListingPage.setPrice(listing.getPrice());
        editListingPage.submit();
    }

    @Когда("пользователь удаляет объявление")
    public void deleteListing() {
        listingPage.clickDelete();
    }

    @Тогда("объявление появляется в списке его объявлений")
    public void listingIsInProfile() {
        profilePage.openPage()
                .myListings()
                .findBy(text(context.getListing().getTitle()))
                .shouldBe(visible);
        rememberListingIdFromBoard();
    }

    @Тогда("объявление исчезает из списка его объявлений")
    public void listingIsNotInProfile() {
        profilePage.openPage()
                .myListings()
                .filterBy(text(context.getListing().getTitle()))
                .shouldHave(size(0));
    }

    @Тогда("объявление открывается с указанными данными")
    public void listingHasExpectedData() {
        Listing listing = context.getListing();
        openOwnListing();
        listingPage.titleElement().shouldHave(text(listing.getTitle()));
        listingPage.priceElement().shouldHave(text(formatPrice(listing.getPrice())));
        listingPage.descriptionElement().shouldHave(text(listing.getDescription()));
    }

    @Тогда("объявление больше не находится на доске")
    public void listingIsNotOnBoard() {
        Listing listing = context.getListing();
        homePage.open().searchListing(listing.getTitle(), listing.getCategory(), listing.getCity());
        homePage.cards().shouldHave(size(0));
    }

    private void rememberListingIdFromBoard() {
        Integer id = listingApi.findByTitle(context.getListing().getTitle())
                .jsonPath().get("offers[0].id");
        context.getListing().setId(id);
        context.rememberCreatedListing(id);
    }

    private String formatPrice(int price) {
        return String.format(new Locale("ru"), "%,d", price);
    }
}
