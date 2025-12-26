package com.spring.web.SpringBoot.product.application.command.delete;

import com.spring.web.SpringBoot.common.mediator.RequestHandler;
import com.spring.web.SpringBoot.product.domain.Product;
import com.spring.web.SpringBoot.product.domain.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteProductHandler implements RequestHandler<DeleteProductRequest, Void> {
    private final ProductRepository productRepository;
    @Override
    public Void handle(DeleteProductRequest request) {
        System.out.println("Eliminando producto con id: " + request.getId() + "...");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e){
            throw new RuntimeException(e);
        }

        System.out.println("Producto eliminado con id: " + request.getId());

        productRepository.deleteById(request.getId());

        return null;
    }

    @Override
    public Class<DeleteProductRequest> getRequestType() {
        return DeleteProductRequest.class;
    }
}
