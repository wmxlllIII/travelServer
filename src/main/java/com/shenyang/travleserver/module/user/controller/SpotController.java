package com.shenyang.travleserver.module.user.controller;

import com.shenyang.travleserver.common.ApiResponse;
import com.shenyang.travleserver.module.user.dto.resp.HomeDataRespDto;
import com.shenyang.travleserver.module.user.dto.resp.ScenicSpotListRespDto;
import com.shenyang.travleserver.module.user.service.SpotService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/spot")
@Slf4j
public class SpotController {
    @Autowired
    private SpotService spotService;

    @GetMapping("/homeData")
    public ApiResponse<HomeDataRespDto> getHomeData(){
        HomeDataRespDto homeData = spotService.getHomeData();

        return ApiResponse.success(homeData);
    }

    @GetMapping("/list")
    public ApiResponse<ScenicSpotListRespDto> getScenicSpotList(){
        ScenicSpotListRespDto scenicSpotList = spotService.getScenicSpotList();

        return ApiResponse.success(scenicSpotList);
    }

}
