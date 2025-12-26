package com.spring.web.SpringBoot.product.application.command.update;

import com.spring.web.SpringBoot.common.mediator.RequestHandler;
import com.spring.web.SpringBoot.common.util.FileUtils;
import com.spring.web.SpringBoot.product.application.command.create.CreateProductRequest;
import com.spring.web.SpringBoot.product.domain.Product;
import com.spring.web.SpringBoot.product.domain.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateProductHandler implements RequestHandler<UpdateProductRequest, Void> {
    private final ProductRepository productRepository;
    private final FileUtils fileUtils;
    @Override
    public Void handle(UpdateProductRequest request) {
        String uniqueFileName = fileUtils.saveProductImage(request.getFile());

        Product product = Product.builder()
                .id(request.getId())
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .image(uniqueFileName)
                .build();

        productRepository.upsert(product);
        return null;
    }

    @Override
    public Class<UpdateProductRequest> getRequestType() {
        return UpdateProductRequest.class;
    }
}
