package com.ProductCatalogService.services;

import com.ProductCatalogService.models.Product;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public interface IProductService {

        public Product getProductById(Long id);

        public List<Product> getAllProducts();

        public  Product createProduc(Product product);
}
