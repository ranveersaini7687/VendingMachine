package com.example.demo.VendingMachine.state;

import com.example.demo.VendingMachine.Item;
import com.example.demo.VendingMachine.ProductService;
import com.example.demo.VendingMachine.VendingMachine;
import org.apache.coyote.BadRequestException;

public class SelectionState implements VendingMachineState {
    private VendingMachine vendingMachine;

    public SelectionState(VendingMachine VendingMachine) {
        this.vendingMachine = VendingMachine;
    }

    @Override
    public void addProduct(String productId, int quantity)  {
        Item item = vendingMachine.getProductService().getProduct(productId);
        if (item == null) {
            System.out.println("Item doesn't exist");
            return;
        }
        if (!vendingMachine.getProductService().itemAvailable(productId, quantity)) {
            System.out.println("Product not available");
            return;
        }
        if (vendingMachine.getCoins() < item.getPrice() * quantity + vendingMachine.getOrderValue()) {
            System.out.println("Insufficient funds");
            return;
        }
        vendingMachine.addProductToCart(item.getProductId(), quantity, item.getPrice());
        vendingMachine.setVendingMachineState(new DispenseState(vendingMachine));
        vendingMachine.getVendingMachineState().dispatch();
    }

    @Override
    public void collectCoin(int coins) {
        vendingMachine.addCoin(coins);
    }

    @Override
    public void dispatch() {
        System.out.println("Not supported yet.");
    }

    @Override
    public void cancel() {
        vendingMachine.refund(vendingMachine.getCoins());
        vendingMachine.reset();
        vendingMachine.setVendingMachineState(new IdleState(vendingMachine));
    }
}
