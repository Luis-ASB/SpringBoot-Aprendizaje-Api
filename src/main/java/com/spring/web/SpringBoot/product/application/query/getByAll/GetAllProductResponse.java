package com.spring.web.SpringBoot.product.application.query.getByAll;

import com.spring.web.SpringBoot.product.domain.Product;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class GetAllProductResponse {
    private List<Product> products;
}
