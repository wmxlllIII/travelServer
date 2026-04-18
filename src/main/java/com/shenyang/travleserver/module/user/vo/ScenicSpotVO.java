package com.shenyang.travleserver.module.user.vo;

import lombok.Data;

@Data
public class ScenicSpotVO {
    private long id;
    private String name;
    private String coverImage;
    private double rating;
    private int reviewCount;
    private String location;
    private double price;
    private double originalPrice;
    private String priceDesc;
    private String distance;
    private String tag;
}
