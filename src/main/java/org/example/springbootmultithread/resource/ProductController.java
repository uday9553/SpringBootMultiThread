package org.example.springbootmultithread.resource;

import org.example.springbootmultithread.dto.ProductDetailDTO;
import org.example.springbootmultithread.facade.ProductASyncFacade;
import org.example.springbootmultithread.facade.ProductSyncFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("products")
public class ProductController {

    @Autowired
    private ProductSyncFacade productSyncFacade;

    @Autowired
    private ProductASyncFacade productASyncFacade;



    @GetMapping("/{id}/sync")
    public ResponseEntity<ProductDetailDTO> getProductSync(@PathVariable Long id) {
        return ResponseEntity.ok(productSyncFacade.getProductDetails(id));
    }

    @GetMapping("/{id}/async")
    public ResponseEntity<ProductDetailDTO> getProductAsync(@PathVariable Long id) {
        return ResponseEntity.ok(productASyncFacade.getProductDetails(id));
    }



}