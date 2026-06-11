package com.ProductCatalogService.dtos;


import com.ProductCatalogService.models.Category;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryDto {
    private Long id;
    private String name;
    private String description;

}
