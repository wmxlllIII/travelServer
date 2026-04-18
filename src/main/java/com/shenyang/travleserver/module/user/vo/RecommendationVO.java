package com.shenyang.travleserver.module.user.vo;

import lombok.Data;

@Data
public class RecommendationVO {
    private long id;
    private String title;
    private String coverImage;
    private String description;
    private double rating;
    private String location;
}
