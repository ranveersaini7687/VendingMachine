package com.example.demo.VendingMachine;

public class Item {
    String productId;
    String name;
    int quantity;
    int price;
    int blockId;
    boolean outOfStock;

    public Item(String productId, String name, int quantity, int price, int blockId, boolean outOfStock) {
        this.productId = productId;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.blockId = blockId;
        this.outOfStock = outOfStock;
    }

    public Item(String productId, int quantity, int price) {
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getPrice() {
        return price;
    }

    public String getProductId() {
        return productId;
    }
}
