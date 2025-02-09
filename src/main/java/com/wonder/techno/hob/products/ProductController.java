package com.wonder.techno.hob.products;

import com.wonder.techno.generated.server.api.ProductApi;
import com.wonder.techno.generated.server.model.PageInfo;
import com.wonder.techno.generated.server.model.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController implements ProductApi {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public ResponseEntity<List<Product>> getProduct(@RequestBody PageInfo pageInfo) {
        return ResponseEntity.ok(productService.getProduct(pageInfo));
    }
}
