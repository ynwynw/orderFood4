package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ShouhuoxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ShouhuoxinxiView;


/**
 * 收货信息
 *
 * @author 
 * @email 
 * @date 2024-12-06 15:07:04
 */
public interface ShouhuoxinxiService extends IService<ShouhuoxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShouhuoxinxiView> selectListView(Wrapper<ShouhuoxinxiEntity> wrapper);
   	
   	ShouhuoxinxiView selectView(@Param("ew") Wrapper<ShouhuoxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShouhuoxinxiEntity> wrapper);
   	
   
}

