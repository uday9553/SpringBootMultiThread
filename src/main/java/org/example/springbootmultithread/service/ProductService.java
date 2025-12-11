package org.example.springbootmultithread.service;

import java.util.ArrayList;
import java.util.List;
import org.example.springbootmultithread.entity.Category;
import org.example.springbootmultithread.entity.Product;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    List<Product> products;
    public ProductService() {
        products = new ArrayList<Product>();
        Category category1 = new Category(1L,"Electronics","Good","sctive");
        products.add(new Product(1L,category1,"smartphone","good mobile","active"));
        products.add(new Product(2L,new Category(2L,"Clothing","Good","sctive"),"Clothes","good clothes","active"));

    }


    public Product findById(Long id) {
        Product product = products.stream().filter(res->res.getId().equals(id)).findFirst().orElse(null);
        addDelay();
        return product;
    }

    private void addDelay() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}