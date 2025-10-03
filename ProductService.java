package com.example.demo.VendingMachine;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductService {
    Map<String, Item> productMp;
    Map<String, Integer> inventoryMp;

    public ProductService() {
        productMp = new HashMap<>();
        inventoryMp = new HashMap<>();
    }

    List<Item> getAllProducts() {
        return productMp.values().stream().toList();
    }

    public Item getProduct(String productId) {
        if (productMp.containsKey(productId)) {
            return productMp.get(productId);
        }
        return null;
    }

    public boolean itemAvailable(String productId, int quantity) {
        if (productMp.containsKey(productId) && productMp.get(productId).quantity >= quantity) {
            return true;
        }
        return false;
    }

    //onlyAdmin
    void addProduct(Item p) {
        productMp.put(p.productId, p);
        inventoryMp.put(p.productId, p.quantity);
    }

    //onlyAdmin
    void addStock(String productId, int quantity) {
        inventoryMp.put(productId, inventoryMp.get(productId) + quantity);
    }

    public void reduceStock(String productId, int quantity) {
        inventoryMp.put(productId, inventoryMp.get(productId) - quantity);
    }
}
