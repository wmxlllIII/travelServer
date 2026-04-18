package com.shenyang.travleserver.module.user.repository;

import com.shenyang.travleserver.module.user.entity.ScenicSpot;
import com.shenyang.travleserver.module.user.entity.SpotImage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SpotRepository {

    @Select("SELECT * FROM scenic_spot ORDER BY rating DESC")
    List<ScenicSpot> selectAllSpots();


    List<SpotImage> selectBySpotIds(@Param("spotIds") List<Integer> spotIds);

}
