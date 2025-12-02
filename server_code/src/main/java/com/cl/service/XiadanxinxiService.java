package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.XiadanxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.XiadanxinxiView;


/**
 * 下单信息
 *
 * @author 
 * @email 
 * @date 2024-12-06 15:07:04
 */
public interface XiadanxinxiService extends IService<XiadanxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XiadanxinxiView> selectListView(Wrapper<XiadanxinxiEntity> wrapper);
   	
   	XiadanxinxiView selectView(@Param("ew") Wrapper<XiadanxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<XiadanxinxiEntity> wrapper);
   	
   
}

