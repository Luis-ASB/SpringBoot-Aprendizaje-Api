package com.spring.web.SpringBoot.product.application.query.getById;

import com.spring.web.SpringBoot.common.mediator.Request;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class GetProductByIdRequest implements Request<GetProductByIdResponse> {
    private Long id;

}
