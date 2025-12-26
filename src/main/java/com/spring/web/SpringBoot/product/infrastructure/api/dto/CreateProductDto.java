package com.spring.web.SpringBoot.product.infrastructure.api.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import org.hibernate.validator.constraints.Length;
import org.springframework.web.multipart.MultipartFile;

@Data
public class CreateProductDto {

    private Long id;
    @NotBlank
    private String name;
    @Length(min = 10, message = "Description must have a min of 10 characters")
    private String description;
    @DecimalMin(value = "0.01", inclusive = false)
    @DecimalMax(value = "999.99", inclusive = false)
    private Double price;
//    @Size(max = 1024000)
    @NotNull
    private MultipartFile file;

}
