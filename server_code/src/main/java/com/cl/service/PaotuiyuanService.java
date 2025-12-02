package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.PaotuiyuanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.PaotuiyuanView;


/**
 * 跑腿员
 *
 * @author 
 * @email 
 * @date 2024-12-06 15:07:03
 */
public interface PaotuiyuanService extends IService<PaotuiyuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<PaotuiyuanView> selectListView(Wrapper<PaotuiyuanEntity> wrapper);
   	
   	PaotuiyuanView selectView(@Param("ew") Wrapper<PaotuiyuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<PaotuiyuanEntity> wrapper);
   	
   
}

