package com.spring.web.SpringBoot.product.infrastructure.api.mapper;


import com.spring.web.SpringBoot.product.application.command.create.CreateProductRequest;
import com.spring.web.SpringBoot.product.application.command.update.UpdateProductRequest;
import com.spring.web.SpringBoot.product.domain.Product;
import com.spring.web.SpringBoot.product.infrastructure.api.dto.CreateProductDto;
import com.spring.web.SpringBoot.product.infrastructure.api.dto.ProductDto;
import com.spring.web.SpringBoot.product.infrastructure.api.dto.UpdateProductDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ProductMapper {
    CreateProductRequest mapToCreateProductRequest(CreateProductDto createProductDto);

    UpdateProductRequest mapToUpdateProductRequest(UpdateProductDto updateProductDto);

    ProductDto mapToProduct(Product product);
}
