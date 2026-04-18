package com.shenyang.travleserver.module.user.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Integer id;
    private String username;
    private Long phone;
    private String password;
    private String avatarUrl;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
}
