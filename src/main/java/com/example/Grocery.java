package com.example;

public class Grocery {
    private String name;

    public Grocery(String name) {
        this.name = name;
    }

    public String getOffer() {
        return this.name;
    }
}

class Store extends Grocery {

    private String storeName;

    Store(String s) {
        super(s);
        this.storeName = s;
    }

    public String getStoreName() {
        return storeName;
    }
}
