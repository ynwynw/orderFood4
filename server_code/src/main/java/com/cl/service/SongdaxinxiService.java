package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.SongdaxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.SongdaxinxiView;


/**
 * 送达信息
 *
 * @author 
 * @email 
 * @date 2024-12-06 15:07:04
 */
public interface SongdaxinxiService extends IService<SongdaxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<SongdaxinxiView> selectListView(Wrapper<SongdaxinxiEntity> wrapper);
   	
   	SongdaxinxiView selectView(@Param("ew") Wrapper<SongdaxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<SongdaxinxiEntity> wrapper);
   	
   
}

