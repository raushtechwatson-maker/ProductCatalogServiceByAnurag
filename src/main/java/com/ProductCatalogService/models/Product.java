package com.ProductCatalogService.models;


import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Setter
@Getter
public class Product extends BaseModel {
    private String name;
    private String description;
    private String imageUrl;
    private Double price;
    private Category category;


    //Business specific field
    private boolean isPrime;


    public Product() {
        this.setCreatedAt(new Date());
        this.setLastUdatedAt(new Date());
        this.setState(State.ACTIVE);
    }

}
