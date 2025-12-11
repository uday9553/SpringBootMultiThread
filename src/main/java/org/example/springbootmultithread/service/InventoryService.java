package org.example.springbootmultithread.service;

import java.util.ArrayList;
import java.util.List;
import org.example.springbootmultithread.entity.Inventory;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    List<Inventory> inventoryList;

    public InventoryService() {
        inventoryList = new ArrayList<Inventory>();
        inventoryList.add(new Inventory(1L,1L,1L,10,10,"active"));
    }


    public Inventory getInventoryByProductId(Long productId) {
        Inventory inventory1 = inventoryList.stream().filter(inventory -> inventory.getProductId().equals(productId)).findFirst().orElse(null);
        addDelay();
        return inventory1;
    }

    private void addDelay() {
        try {
            // adding 2s delay
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}