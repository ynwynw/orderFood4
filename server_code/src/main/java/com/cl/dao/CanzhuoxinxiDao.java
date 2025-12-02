package com.cl.dao;

import com.cl.entity.CanzhuoxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CanzhuoxinxiView;


/**
 * 餐桌信息
 * 
 * @author 
 * @email 
 * @date 2024-12-06 15:07:04
 */
public interface CanzhuoxinxiDao extends BaseMapper<CanzhuoxinxiEntity> {
	
	List<CanzhuoxinxiView> selectListView(@Param("ew") Wrapper<CanzhuoxinxiEntity> wrapper);

	List<CanzhuoxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<CanzhuoxinxiEntity> wrapper);
	
	CanzhuoxinxiView selectView(@Param("ew") Wrapper<CanzhuoxinxiEntity> wrapper);


}
