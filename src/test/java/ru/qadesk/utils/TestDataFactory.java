package ru.qadesk.utils;

import net.datafaker.Faker;
import ru.qadesk.model.Listing;
import ru.qadesk.model.User;

import java.util.concurrent.ThreadLocalRandom;

public final class TestDataFactory {

    private static final String[] CATEGORIES = {"Авто", "Книги", "Садоводство", "Хобби", "Технологии"};

    private static final String[] CITIES = {"Москва", "Санкт-Петербург", "Новосибирск", "Екатеринбург",
            "Нижний Новгород", "Казань"};

    private static final String NEW_CONDITION = "Новый";

    private static final Faker FAKER = new Faker();

    private TestDataFactory() {
    }

    public static User uniqueUser() {
        return new User(FAKER.name().firstName(), uniqueEmail(), password());
    }

    public static Listing randomListing() {
        return listingInCategory(randomItem(CATEGORIES));
    }

    public static Listing listingInCategory(String category) {
        return new Listing()
                .setTitle(uniqueTitle())
                .setCategory(category)
                .setCondition(NEW_CONDITION)
                .setCity(randomItem(CITIES))
                .setDescription(randomDescription())
                .setPrice(randomPrice());
    }

    public static String uniqueTitle() {
        return "Автотест " + FAKER.commerce().productName() + " " + System.currentTimeMillis();
    }

    public static String randomDescription() {
        return FAKER.lorem().sentence(10);
    }

    public static int randomPrice() {
        return ThreadLocalRandom.current().nextInt(1_000, 99_000);
    }

    private static String uniqueEmail() {
        return "qa.auto." + System.currentTimeMillis() + "." + ThreadLocalRandom.current().nextInt(1000, 9999)
                + "@example.com";
    }

    private static String password() {
        return "Passw0rd!" + ThreadLocalRandom.current().nextInt(100, 999);
    }

    private static String randomItem(String[] items) {
        return items[ThreadLocalRandom.current().nextInt(items.length)];
    }
}
