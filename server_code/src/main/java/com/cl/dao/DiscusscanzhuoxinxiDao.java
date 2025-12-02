package com.cl.dao;

import com.cl.entity.DiscusscanzhuoxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscusscanzhuoxinxiView;


/**
 * 餐桌信息评论表
 * 
 * @author 
 * @email 
 * @date 2024-12-06 15:07:04
 */
public interface DiscusscanzhuoxinxiDao extends BaseMapper<DiscusscanzhuoxinxiEntity> {
	
	List<DiscusscanzhuoxinxiView> selectListView(@Param("ew") Wrapper<DiscusscanzhuoxinxiEntity> wrapper);

	List<DiscusscanzhuoxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<DiscusscanzhuoxinxiEntity> wrapper);
	
	DiscusscanzhuoxinxiView selectView(@Param("ew") Wrapper<DiscusscanzhuoxinxiEntity> wrapper);


}
