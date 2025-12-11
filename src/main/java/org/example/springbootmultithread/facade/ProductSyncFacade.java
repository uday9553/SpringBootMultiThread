package org.example.springbootmultithread.facade;

import org.example.springbootmultithread.dto.ProductDetailDTO;
import org.example.springbootmultithread.entity.Inventory;
import org.example.springbootmultithread.entity.Price;
import org.example.springbootmultithread.entity.Product;
import org.example.springbootmultithread.service.InventoryService;
import org.example.springbootmultithread.service.PriceService;
import org.example.springbootmultithread.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProductSyncFacade {

    @Autowired
    private ProductService productService;
    @Autowired
    private InventoryService inventoryService;
    @Autowired
    private PriceService priceService;


    public ProductDetailDTO getProductDetails(long productId) {
        //fetch product
        Product product = productService.findById(productId);

        //fetch the price
        Price price = priceService.getPriceByProductId(productId);

        //fetch the inventory
        Inventory inventory = inventoryService.getInventoryByProductId(productId);

        //combine result
        return new ProductDetailDTO(productId, product.getCategory().getName(),
                product.getName(), product.getDescription(),
                inventory.getAvailableQuantity(), price.getPrice(),
                inventory.getStatus());
    }

}