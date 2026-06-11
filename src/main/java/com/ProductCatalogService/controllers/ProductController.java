package com.ProductCatalogService.controllers;

import com.ProductCatalogService.dtos.CategoryDto;
import com.ProductCatalogService.dtos.ProductDto;
import com.ProductCatalogService.models.Product;
import com.ProductCatalogService.services.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
//@RequestMapping("/products")
public class ProductController {

    @Autowired
    private IProductService iProductService;

//    public ProductController(IProductService iProductService){
//        this.iProductService = iProductService;
//    }

    @GetMapping("products/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable("id") Long id) {
        // 1.Logic to retrieve a product by its ID
        //        Product product = new Product();
        //        product.setId(id);
        //        return product;

        try {
            if (id <= 0) {
                return new ResponseEntity<>(null,(HttpHeaders) null,HttpStatus.BAD_REQUEST);
            }
            ProductDto productDto = from(iProductService.getProductById(id));
           // HttpHeaders headers = new HttpHeaders();
           // headers.add("showing to", "learners");
            return new ResponseEntity<>(productDto, HttpStatus.OK);
        } catch(Exception e) {
            return new ResponseEntity<>(null
                    ,(HttpHeaders) null,HttpStatus.BAD_REQUEST);
        }
    }


    @GetMapping("/products/")
    public List<Product> getAllProducts(){
        return iProductService.getAllProducts();
    }


    @PostMapping("/products")
    public ProductDto addProduct(@RequestBody Product input) {
        return null;
    }



    private ProductDto from(Product product){
     ProductDto productDto = new ProductDto();
     productDto.setId(product.getId());
     productDto.setName(product.getName());
     productDto.setDescription(product.getDescription());
     productDto.setPrice(product.getPrice());
     productDto.setImageUrl(product.getImageUrl());

     if (product.getCategory() != null) {
         CategoryDto categoryDto= new CategoryDto();
         categoryDto.setId(product.getCategory().getId());
         categoryDto.setName(product.getCategory().getName());
         categoryDto.setDescription(product.getCategory().getDescription());
         productDto.setCategoryDto(categoryDto);
     }
     return productDto;
    }
}


