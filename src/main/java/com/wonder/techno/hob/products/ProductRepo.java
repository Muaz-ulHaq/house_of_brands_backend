package com.wonder.techno.hob.products;

import com.wonder.techno.generated.server.model.PageInfo;
import com.wonder.techno.generated.server.model.Product;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductRepo {

    private final JdbcTemplate jdbcTemplate;

    public ProductRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Product> getProduct(PageInfo pageInfo) {
        RowMapper<Product> mapper = (rs, rowNum) -> {
            Product product = new Product();
            product.setProductId(rs.getInt(1));
            product.setProductName(rs.getString(2));
            product.setBrandName(rs.getString(3));
            product.setSellingPrice(rs.getObject(5, Integer.class));
            product.setIsAvailable(rs.getBoolean(6));
            return product;
        };
        return jdbcTemplate.query("""
                SELECT * FROM products
                ORDER BY 6
                OFFSET ? LIMIT ?
                """, mapper, (pageInfo.getPageNumber() - 1) * pageInfo.getPageSize(), pageInfo.getPageSize());
    }
}
