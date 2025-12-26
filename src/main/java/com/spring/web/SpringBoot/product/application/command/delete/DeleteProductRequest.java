package com.spring.web.SpringBoot.product.application.command.delete;

import com.spring.web.SpringBoot.common.mediator.Request;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DeleteProductRequest implements Request<Void> {
    private Long id;

}
