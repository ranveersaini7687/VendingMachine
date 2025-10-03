package com.example.demo.VendingMachine.state;

import com.example.demo.VendingMachine.VendingMachine;
import org.apache.coyote.BadRequestException;

public class IdleState implements VendingMachineState {
    private VendingMachine vendingMachine;

    public IdleState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
        vendingMachine.setVendingMachineState(new SelectionState(vendingMachine));
    }

    @Override
    public void addProduct(String productId, int quantity)  {
        System.out.println("Not supported yet.");
    }

    @Override
    public void collectCoin(int coins) {
        vendingMachine.addCoin(coins);
        vendingMachine.setVendingMachineState(new SelectionState(vendingMachine));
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
