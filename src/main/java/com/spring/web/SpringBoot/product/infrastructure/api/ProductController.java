package com.spring.web.SpringBoot.product.infrastructure.api;

import com.spring.web.SpringBoot.common.mediator.Mediator;
import com.spring.web.SpringBoot.product.application.command.create.CreateProductRequest;
import com.spring.web.SpringBoot.product.application.command.delete.DeleteProductRequest;
import com.spring.web.SpringBoot.product.application.command.update.UpdateProductRequest;
import com.spring.web.SpringBoot.product.application.query.getByAll.GetAllProductRequest;
import com.spring.web.SpringBoot.product.application.query.getByAll.GetAllProductResponse;
import com.spring.web.SpringBoot.product.application.query.getById.GetProductByIdRequest;
import com.spring.web.SpringBoot.product.application.query.getById.GetProductByIdResponse;
import com.spring.web.SpringBoot.product.domain.Product;
import com.spring.web.SpringBoot.product.infrastructure.api.dto.CreateProductDto;
import com.spring.web.SpringBoot.product.infrastructure.api.dto.ProductDto;
import com.spring.web.SpringBoot.product.infrastructure.api.dto.UpdateProductDto;
import com.spring.web.SpringBoot.product.infrastructure.api.mapper.ProductMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
@Slf4j
public class ProductController implements ProductApi{
    private final Mediator mediator;
    private final ProductMapper productMapper;

    @GetMapping("")
    public ResponseEntity<List<ProductDto>> getAllProducts(@RequestParam(required = false) String pageSize){
        log.info("Getting all products");

        GetAllProductResponse response = mediator.dispatch(new GetAllProductRequest());
        List<ProductDto> productDtos = response.getProducts().stream().map(productMapper::mapToProduct).toList();

        log.info("Found {} products", productDtos.size());

        return ResponseEntity.ok(productDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id) {
        log.info("Getting product with id {}", id);

        GetProductByIdResponse response = mediator.dispatch(new GetProductByIdRequest(id));
        ProductDto productDto =  productMapper.mapToProduct(response.getProduct());

        log.info("Found product with id {}", id);

        return ResponseEntity.ok(productDto);
    }

    @PostMapping("")
    public ResponseEntity<Void> saveProduct(@ModelAttribute @Valid CreateProductDto productDto) {
       log.info("Saving product with if {}", productDto.getId());

        CreateProductRequest request = productMapper.mapToCreateProductRequest(productDto);
        mediator.dispatch(request);

        log.info("Saved product with id {}", productDto.getId());

        return ResponseEntity.created(URI.create("/api/v1/products".concat(productDto.getId().toString()))).build();
    }

    @PutMapping("")
    public ResponseEntity<Void> updateProduct(@RequestBody @Valid UpdateProductDto productDto) {
        log.info("Updating product with id {}", productDto.getId());

        UpdateProductRequest request = productMapper.mapToUpdateProductRequest(productDto);
        mediator.dispatch(request);

        log.info("Update product with id {}", productDto.getId());

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        log.info("Deleting product with id {}", id);

        mediator.dispatchAsync(new DeleteProductRequest(id));

        log.info("Deleted prduct with id {}", id);

        return ResponseEntity.noContent().build();
    }
}
