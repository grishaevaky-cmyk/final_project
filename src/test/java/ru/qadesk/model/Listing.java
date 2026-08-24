package ru.qadesk.model;

public class Listing {

    private Integer id;
    private String title;
    private String category;
    private String condition;
    private String city;
    private String description;
    private int price;

    public Integer getId() {
        return id;
    }

    public Listing setId(Integer id) {
        this.id = id;
        return this;
    }

    public String getTitle() {
        return title;
    }

    public Listing setTitle(String title) {
        this.title = title;
        return this;
    }

    public String getCategory() {
        return category;
    }

    public Listing setCategory(String category) {
        this.category = category;
        return this;
    }

    public String getCondition() {
        return condition;
    }

    public Listing setCondition(String condition) {
        this.condition = condition;
        return this;
    }

    public String getCity() {
        return city;
    }

    public Listing setCity(String city) {
        this.city = city;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public Listing setDescription(String description) {
        this.description = description;
        return this;
    }

    public int getPrice() {
        return price;
    }

    public Listing setPrice(int price) {
        this.price = price;
        return this;
    }

    @Override
    public String toString() {
        return "Listing{id=" + id + ", title='" + title + "', category='" + category + "', city='" + city + "'}";
    }
}
