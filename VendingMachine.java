package com.example.demo.VendingMachine;

import com.example.demo.VendingMachine.state.IdleState;
import com.example.demo.VendingMachine.state.VendingMachineState;
import org.apache.coyote.BadRequestException;

import java.util.ArrayList;
import java.util.List;

public class VendingMachine {
    private static VendingMachine instance;
    private VendingMachineState vendingMachineState;
    private ProductService productService;
    private List<Item> selectedProducts;
    private int coins;

    private VendingMachine() {
        this.vendingMachineState = new IdleState(this);
        productService = new ProductService();
        selectedProducts = new ArrayList<>();
        coins = 0;
    }

    public ProductService getProductService() {
        return productService;
    }

    public void setVendingMachineState(VendingMachineState vendingMachineState) {
        this.vendingMachineState = vendingMachineState;
    }

    public static VendingMachine getVendingMachine() {
        if (instance == null) {
            instance = new VendingMachine();
        }
        return instance;
    }

    public void reduceStock(String productId, int quantity) {
        productService.reduceStock(productId, quantity);
    }

    public int getCoins() {
        return this.coins;
    }

    public List<Item> getSelectedProducts() {
        return this.selectedProducts;
    }

    public VendingMachineState getVendingMachineState() {
        return this.vendingMachineState;
    }

    public int getOrderValue() {
        return selectedProducts.stream().map(item -> item.getPrice() * item.getQuantity()).reduce(0, Integer::sum);
    }

    public void selectProduct(String productId, int qty) {
        vendingMachineState.addProduct(productId, qty);
    }

    public void insertCoin(int value) {
        vendingMachineState.collectCoin(value);
    }

    public void dispense() {
        vendingMachineState.dispatch();
    }

    public void cancel() {
        vendingMachineState.cancel();
    }

    public void addProductToCart(String productId, int qty, int price) {
        this.selectedProducts.add(new Item(productId, qty, price));
    }

    public void addProduct(Item item) {
        this.productService.addProduct(item);
    }

    public void addStock(String productId, int quantity) {
        this.productService.addStock(productId, quantity);
    }

    public void addCoin(int value) {
        this.coins += value;
    }

    public void refund(int value) {
        System.out.println("Refunding " + value);
    }

    public void reset() {
        selectedProducts = new ArrayList<>();
        coins = 0;
    }
}
