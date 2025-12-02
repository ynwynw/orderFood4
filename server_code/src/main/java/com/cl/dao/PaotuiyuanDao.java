package com.cl.dao;

import com.cl.entity.PaotuiyuanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.PaotuiyuanView;


/**
 * 跑腿员
 * 
 * @author 
 * @email 
 * @date 2024-12-06 15:07:03
 */
public interface PaotuiyuanDao extends BaseMapper<PaotuiyuanEntity> {
	
	List<PaotuiyuanView> selectListView(@Param("ew") Wrapper<PaotuiyuanEntity> wrapper);

	List<PaotuiyuanView> selectListView(Pagination page,@Param("ew") Wrapper<PaotuiyuanEntity> wrapper);
	
	PaotuiyuanView selectView(@Param("ew") Wrapper<PaotuiyuanEntity> wrapper);


}
