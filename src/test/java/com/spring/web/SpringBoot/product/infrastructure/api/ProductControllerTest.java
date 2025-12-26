package com.spring.web.SpringBoot.product.infrastructure.api;

import com.spring.web.SpringBoot.common.mediator.Mediator;
import com.spring.web.SpringBoot.product.application.query.getByAll.GetAllProductRequest;
import com.spring.web.SpringBoot.product.application.query.getByAll.GetAllProductResponse;
import com.spring.web.SpringBoot.product.domain.Product;
import com.spring.web.SpringBoot.product.infrastructure.api.dto.ProductDto;
import com.spring.web.SpringBoot.product.infrastructure.api.mapper.ProductMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {
    @Mock
    private Mediator mediator;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductController productController;

    @Test
    public void getAllProducts(){

        GetAllProductResponse getAllProductResponse = new GetAllProductResponse(List.of(
                Product.builder().id(1L).build(),
                Product.builder().id(2L).build()
        ));

        Mockito.when(mediator.dispatch(Mockito.any(GetAllProductRequest.class))).thenReturn(getAllProductResponse);

        ProductDto productDto = new ProductDto();
        productDto.setId(1L);
        Mockito.when(productMapper.mapToProduct(any(Product.class))).thenReturn(productDto);

        ResponseEntity<List<ProductDto>> response = productController.getAllProducts("4");

        Assertions.assertEquals(HttpStatus.OK, response.getStatusCode());
        Assertions.assertNotNull(response.getBody());

        List<ProductDto> products = response.getBody();
        assertEquals(2, products.size());

    }

}