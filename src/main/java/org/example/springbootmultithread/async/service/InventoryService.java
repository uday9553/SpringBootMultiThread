package org.example.springbootmultithread.async.service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service("intService")
@Slf4j
public class InventoryService {

    public boolean checkProductAvailability(int productId) {
        return true;
    }
}