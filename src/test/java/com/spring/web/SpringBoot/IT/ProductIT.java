package com.spring.web.SpringBoot.IT;

import com.spring.web.SpringBoot.product.domain.Product;
import com.spring.web.SpringBoot.product.domain.ProductRepository;
import com.spring.web.SpringBoot.product.infrastructure.api.dto.ProductDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Slf4j
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@AutoConfigureMockMvc
public class ProductIT {
    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProductRepository productRepository;

    @BeforeEach
    void setUp() {
        log.info("Setting up integration test");
        productRepository.upsert(
                Product.builder().id(1L).name("Product 1").description("Description").price(100.0).build()
        );
    }

    @AfterEach
    void tearDown() {
        productRepository.deleteById(1L);
    }

    @Test
    public void getProductByIdExits(){
        ResponseEntity<ProductDto> response = restTemplate.getForEntity("http://localhost:8080/api/v1/products/1", ProductDto.class);

        Assertions.assertEquals(HttpStatus.OK, response.getStatusCode());
        Assertions.assertNotNull(response.getBody());
        Assertions.assertEquals("Product 1", response.getBody().getName());
        Assertions.assertEquals("Description", response.getBody().getDescription());
        Assertions.assertEquals(100.0, response.getBody().getPrice());

    }

    @Test
    public void saveProduct() throws  Exception {
        MockMultipartFile file = new MockMultipartFile("file", "image.jpeg", "image/jpeg", "image".getBytes());

        mockMvc.perform(
                multipart(HttpMethod.POST, "/api/v1/products")
                        .file(file)
                        .param("id","2")
                        .param("name","Name 2")
                        .param("description", "description 2 ")
                        .param("price", "150.00")
                        .contentType(MediaType.MULTIPART_FORM_DATA)
        ).andExpect(status().isCreated());
    }

}
