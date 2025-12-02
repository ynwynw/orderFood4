package com.cl.dao;

import com.cl.entity.XiadanxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.XiadanxinxiView;


/**
 * 下单信息
 * 
 * @author 
 * @email 
 * @date 2024-12-06 15:07:04
 */
public interface XiadanxinxiDao extends BaseMapper<XiadanxinxiEntity> {
	
	List<XiadanxinxiView> selectListView(@Param("ew") Wrapper<XiadanxinxiEntity> wrapper);

	List<XiadanxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<XiadanxinxiEntity> wrapper);
	
	XiadanxinxiView selectView(@Param("ew") Wrapper<XiadanxinxiEntity> wrapper);


}
