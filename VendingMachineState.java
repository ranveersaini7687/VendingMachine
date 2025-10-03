package com.example.demo.VendingMachine.state;

import org.apache.coyote.BadRequestException;

public interface VendingMachineState {
    void addProduct(String productId, int quantity);
    void collectCoin(int coins);
    void dispatch();
    void cancel();
}
