package com.cl.dao;

import com.cl.entity.SongdaxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.SongdaxinxiView;


/**
 * 送达信息
 * 
 * @author 
 * @email 
 * @date 2024-12-06 15:07:04
 */
public interface SongdaxinxiDao extends BaseMapper<SongdaxinxiEntity> {
	
	List<SongdaxinxiView> selectListView(@Param("ew") Wrapper<SongdaxinxiEntity> wrapper);

	List<SongdaxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<SongdaxinxiEntity> wrapper);
	
	SongdaxinxiView selectView(@Param("ew") Wrapper<SongdaxinxiEntity> wrapper);


}
