package org.example.springbootmultithread.service;

import java.util.ArrayList;
import org.example.springbootmultithread.entity.Price;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PriceService {

    List<Price> priceList;
    public PriceService() {
        priceList = new ArrayList<Price>();
        priceList.add(new Price(1L,1L,1000,"active"));
    }


    public Price getPriceByProductId(Long productId) {
        Price price = priceList.stream().filter(p -> p.getProductId().equals(productId)).findFirst().orElse(null);
        addDelay();
        return price;
    }

    private void addDelay() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}