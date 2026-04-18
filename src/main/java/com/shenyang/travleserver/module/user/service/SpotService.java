package com.shenyang.travleserver.module.user.service;

import com.shenyang.travleserver.module.user.dto.resp.HomeDataRespDto;
import com.shenyang.travleserver.module.user.dto.resp.ScenicSpotListRespDto;

public interface SpotService {

    HomeDataRespDto getHomeData();

    ScenicSpotListRespDto getScenicSpotList();
}
