package com.shenyang.travleserver.module.user.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SpotImage {
    private Integer id;
    private Integer spotId;
    private Integer sequence;
    private String imageUrl;
}
