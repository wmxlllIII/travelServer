package com.shenyang.travleserver.module.user.dto.resp;

import com.shenyang.travleserver.module.user.vo.RecommendationVO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HomeDataRespDto {
    private List<RecommendationVO> recommendations;
}
