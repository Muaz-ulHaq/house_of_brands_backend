package com.wonder.techno.hob.products;

import com.wonder.techno.generated.server.model.PageInfo;
import com.wonder.techno.generated.server.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepo productRepo;

    public ProductService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    public List<Product> getProduct(PageInfo pageInfo) {
        return productRepo.getProduct(pageInfo);
    }
}
