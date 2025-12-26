package com.spring.web.SpringBoot.product.application.command.create;

import com.spring.web.SpringBoot.common.mediator.Request;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Data
@Getter
@RequiredArgsConstructor
public class CreateProductRequest implements Request<Void> {

    private Long id;
    private String name;
    private String description;
    private Double price;
//    private String image;
    private MultipartFile file;

}
