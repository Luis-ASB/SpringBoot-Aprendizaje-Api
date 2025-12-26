package com.spring.web.SpringBoot.product.application.query.getById;

import com.spring.web.SpringBoot.common.mediator.RequestHandler;
import com.spring.web.SpringBoot.product.domain.Product;
import com.spring.web.SpringBoot.product.domain.ProductRepository;
import com.spring.web.SpringBoot.product.domain.exception.ProductNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetProductByIdHandler implements RequestHandler<GetProductByIdRequest, GetProductByIdResponse> {

    private final ProductRepository productRepository;

    @Override
    public GetProductByIdResponse handle(GetProductByIdRequest request) {
        Product product = productRepository.findById(request.getId()).orElseThrow(() -> new ProductNotFoundException(request.getId()));
        return new GetProductByIdResponse(product);
    }

    @Override
    public Class<GetProductByIdRequest> getRequestType() {
        return GetProductByIdRequest.class;
    }
}
