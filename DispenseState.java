package com.example.demo.VendingMachine.state;

import com.example.demo.VendingMachine.Item;
import com.example.demo.VendingMachine.VendingMachine;

public class DispenseState implements VendingMachineState {
    private VendingMachine vendingMachine;

    public DispenseState(VendingMachine VendingMachine) {
        this.vendingMachine = VendingMachine;
    }

    @Override
    public void addProduct(String productId, int quantity) {
        System.out.println("Not supported yet.");
    }

    @Override
    public void collectCoin(int coins) {
        System.out.println("Not supported yet.");
    }

    @Override
    public void dispatch() {
        // dispatch items
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Items Dispensed");
        for (Item item: vendingMachine.getSelectedProducts()) {
            vendingMachine.getProductService().reduceStock(item.getProductId(), item.getQuantity());
        }
        vendingMachine.refund(vendingMachine.getCoins() - vendingMachine.getOrderValue());
        vendingMachine.reset();
        vendingMachine.setVendingMachineState(new IdleState(vendingMachine));
    }

    @Override
    public void cancel() {
        System.out.println("Not supported yet.");
    }
}
