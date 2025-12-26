package com.spring.web.SpringBoot.product.application.query.getByAll;

import com.spring.web.SpringBoot.common.mediator.RequestHandler;
import com.spring.web.SpringBoot.product.domain.Product;
import com.spring.web.SpringBoot.product.domain.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllProductHandler implements RequestHandler<GetAllProductRequest, GetAllProductResponse> {

    private final ProductRepository productRepository;

    @Override
    public GetAllProductResponse handle(GetAllProductRequest request) {
        List<Product> products = productRepository.findAll();
        return new GetAllProductResponse(products);
    }

    @Override
    public Class<GetAllProductRequest> getRequestType() {
        return GetAllProductRequest.class;
    }
}
