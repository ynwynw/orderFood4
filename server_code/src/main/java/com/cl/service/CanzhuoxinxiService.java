package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.CanzhuoxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CanzhuoxinxiView;


/**
 * 餐桌信息
 *
 * @author 
 * @email 
 * @date 2024-12-06 15:07:04
 */
public interface CanzhuoxinxiService extends IService<CanzhuoxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CanzhuoxinxiView> selectListView(Wrapper<CanzhuoxinxiEntity> wrapper);
   	
   	CanzhuoxinxiView selectView(@Param("ew") Wrapper<CanzhuoxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<CanzhuoxinxiEntity> wrapper);
   	
   
}

