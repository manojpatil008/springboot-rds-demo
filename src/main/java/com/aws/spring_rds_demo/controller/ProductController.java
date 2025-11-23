package com.aws.spring_rds_demo.controller;

import com.aws.spring_rds_demo.dto.ProductDTO;
import com.aws.spring_rds_demo.entity.Product;
import com.aws.spring_rds_demo.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@RequestBody ProductDTO productDTO){
        ProductDTO productDTO1 = productService.createProduct(productDTO);
        return new ResponseEntity<>(productDTO1, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProductDTO>> getProducts(){
        List<ProductDTO> productDTOList = productService.getProduct();
        return new ResponseEntity<>(productDTOList,HttpStatus.OK);
    }
}
