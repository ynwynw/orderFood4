package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DiscusscanzhuoxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscusscanzhuoxinxiView;


/**
 * 餐桌信息评论表
 *
 * @author 
 * @email 
 * @date 2024-12-06 15:07:04
 */
public interface DiscusscanzhuoxinxiService extends IService<DiscusscanzhuoxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusscanzhuoxinxiView> selectListView(Wrapper<DiscusscanzhuoxinxiEntity> wrapper);
   	
   	DiscusscanzhuoxinxiView selectView(@Param("ew") Wrapper<DiscusscanzhuoxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscusscanzhuoxinxiEntity> wrapper);
   	
   
}

