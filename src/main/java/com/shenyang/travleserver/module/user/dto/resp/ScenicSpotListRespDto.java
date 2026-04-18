package com.shenyang.travleserver.module.user.dto.resp;

import com.shenyang.travleserver.module.user.vo.ScenicSpotVO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScenicSpotListRespDto {
    private List<ScenicSpotVO> spots;
}
