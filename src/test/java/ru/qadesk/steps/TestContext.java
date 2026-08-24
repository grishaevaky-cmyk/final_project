package ru.qadesk.steps;

import ru.qadesk.model.Listing;
import ru.qadesk.model.User;

import java.util.ArrayList;
import java.util.List;

public class TestContext {

    private User user;
    private Listing listing;
    private final List<Integer> createdListingIds = new ArrayList<>();

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Listing getListing() {
        return listing;
    }

    public void setListing(Listing listing) {
        this.listing = listing;
    }

    public List<Integer> getCreatedListingIds() {
        return createdListingIds;
    }

    public void rememberCreatedListing(Integer id) {
        if (id != null) {
            createdListingIds.add(id);
        }
    }
}
