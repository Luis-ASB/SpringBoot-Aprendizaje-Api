package com.spring.web.SpringBoot.product.application.query.getById;

import com.spring.web.SpringBoot.product.domain.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@AllArgsConstructor
@Data
public class GetProductByIdResponse {
    private Product product;
}
