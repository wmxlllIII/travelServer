package com.shenyang.travleserver.module.user.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LocalCuisine {
    private Integer id;
    private String name;
    private String description;
    private String location;
    private String priceRange;
    private Double rating;
    private String imageUrl;
}
