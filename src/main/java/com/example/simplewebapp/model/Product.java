package com.example.simplewebapp.model;

public class Product {
    private int prodid;
    private String prodname;
    private int price;

    public Product() {}   // needed for JSON

    public Product(int prodid, String prodname, int price) {
        this.prodid = prodid;
        this.prodname = prodname;
        this.price = price;
    }

    // getters
    public int getProdid() {
        return prodid;
    }

    public String getProdname() {
        return prodname;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "prodid=" + prodid +
                ", prodname='" + prodname + '\'' +
                ", price=" + price +
                '}';
    }
}
