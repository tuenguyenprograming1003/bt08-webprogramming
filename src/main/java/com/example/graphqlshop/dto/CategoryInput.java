package com.example.graphqlshop.dto;

import java.util.List;

public class CategoryInput {
    private String name;
    private String images;
    private List<Long> productIds;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getImages() { return images; }
    public void setImages(String images) { this.images = images; }

    public List<Long> getProductIds() { return productIds; }
    public void setProductIds(List<Long> productIds) { this.productIds = productIds; }
}
