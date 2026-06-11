package com.ProductCatalogService.services;

import com.ProductCatalogService.dtos.FakeStoreProductDto;
import com.ProductCatalogService.models.Category;
import com.ProductCatalogService.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class FakeStoreProductService implements IProductService {

    @Autowired
    private RestTemplate restTemplate;
    


    @Override
    public Product getProductById(Long id) {
       ResponseEntity<FakeStoreProductDto> responseEntity = restTemplate
               .getForEntity("https://fakestoreapi.com/products/{id}",
                       FakeStoreProductDto.class,id);

       if(responseEntity.getStatusCode().equals(HttpStatusCode.valueOf(200)) && responseEntity.hasBody()){
           return from(responseEntity.getBody());
       }

       return null;
    }

    @Override
    public List<Product> getAllProducts() {
        ResponseEntity<FakeStoreProductDto[]> responseEntity =restTemplate
                .getForEntity("https://fakestoreapi.com/products",
                FakeStoreProductDto[].class);
        FakeStoreProductDto[] fakeStoreProductDtos =responseEntity.getBody();
        List<Product> products = new ArrayList<>();
        for (FakeStoreProductDto fakeStoreProductDto : fakeStoreProductDtos) {
            products.add(from(fakeStoreProductDto));
        }
        return products;
    }

    @Override
    public Product createProduc(Product product) {
        return null;
    }


    private Product from(FakeStoreProductDto fakeStoreProductDto) {
        Product product = new Product();
        product.setId(fakeStoreProductDto.getId());
        product.setName(fakeStoreProductDto.getTitle());
        product.setDescription(fakeStoreProductDto.getDescription());
        product.setPrice(fakeStoreProductDto.getPrice());
        product.setImageUrl(fakeStoreProductDto.getImage());

        Category category = new Category();
        category.setName(fakeStoreProductDto.getCategory());
        product.setCategory(category);
        return product;
    }
}
