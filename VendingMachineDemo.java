package com.example.demo;

import com.example.demo.VendingMachine.Item;
import com.example.demo.VendingMachine.VendingMachine;

public class VendingMachineDemo {
    public static void main(String[] args) {
        VendingMachine vendingMachine = VendingMachine.getVendingMachine();
        vendingMachine.addProduct(new Item("1", "Coca Cole", 3, 5, 1, false));

        vendingMachine.insertCoin(1);
        vendingMachine.selectProduct("1", 1);
        vendingMachine.insertCoin(5);
        vendingMachine.selectProduct("1", 1);

        vendingMachine.insertCoin(5);
        vendingMachine.selectProduct("1", 1);

        vendingMachine.insertCoin(5);
        vendingMachine.selectProduct("1", 2);
        vendingMachine.cancel();

        vendingMachine.insertCoin(5);
        vendingMachine.selectProduct("2", 2);
        vendingMachine.cancel();

        System.out.println(vendingMachine.getVendingMachineState());
    }
}
