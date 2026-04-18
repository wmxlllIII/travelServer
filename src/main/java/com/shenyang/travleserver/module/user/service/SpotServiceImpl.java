package com.shenyang.travleserver.module.user.service;

import com.shenyang.travleserver.module.user.dto.resp.HomeDataRespDto;
import com.shenyang.travleserver.module.user.dto.resp.ScenicSpotListRespDto;
import com.shenyang.travleserver.module.user.entity.ScenicSpot;
import com.shenyang.travleserver.module.user.entity.SpotImage;
import com.shenyang.travleserver.module.user.repository.SpotRepository;
import com.shenyang.travleserver.module.user.vo.ScenicSpotVO;
import com.shenyang.travleserver.util.UrlUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class SpotServiceImpl implements SpotService{

    @Autowired
    private SpotRepository spotRepository;
    @Override
    public HomeDataRespDto getHomeData() {

        return null;
    }

    @Override
    public ScenicSpotListRespDto getScenicSpotList() {
        List<ScenicSpot> spotEntities = spotRepository.selectAllSpots();

        if (spotEntities == null || spotEntities.isEmpty()) {
            ScenicSpotListRespDto respDto = new ScenicSpotListRespDto();
            respDto.setSpots(Collections.emptyList());
            return respDto;
        }

        List<Integer> spotIds = spotEntities.stream()
                .map(ScenicSpot::getId)
                .collect(Collectors.toList());

        Map<Integer, String> coverImageMap = spotRepository.selectBySpotIds(spotIds).stream()
                .filter(img -> img.getSequence() != null && img.getSequence() == 1)
                .collect(Collectors.toMap(SpotImage::getSpotId, img -> UrlUtil.fillUrl(img.getImageUrl()), (v1, v2) -> v1));



        List<ScenicSpotVO> spots = spotEntities.stream().map(entity -> {
            ScenicSpotVO vo = new ScenicSpotVO();
            vo.setId(entity.getId());
            vo.setName(entity.getName());
            vo.setLocation(entity.getLocation());
            vo.setRating(entity.getRating() != null ? entity.getRating() : 0.0);
            vo.setPrice(entity.getPrice() != null ? entity.getPrice() : 0.0);
            vo.setCoverImage(coverImageMap.getOrDefault(entity.getId(), ""));
            vo.setReviewCount(0);
            vo.setOriginalPrice(entity.getPrice() != null ? entity.getPrice() * 1.2 : 0.0);
            vo.setPriceDesc("成人票");
            vo.setDistance("");
            vo.setTag("");
            return vo;
        }).collect(Collectors.toList());

        ScenicSpotListRespDto respDto = new ScenicSpotListRespDto();
        respDto.setSpots(spots);

        log.info("返回景点列表，共{}个景点", spots.size());
        return respDto;
    }
}
