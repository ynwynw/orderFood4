package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.SongdaxinxiDao;
import com.cl.entity.SongdaxinxiEntity;
import com.cl.service.SongdaxinxiService;
import com.cl.entity.view.SongdaxinxiView;

@Service("songdaxinxiService")
public class SongdaxinxiServiceImpl extends ServiceImpl<SongdaxinxiDao, SongdaxinxiEntity> implements SongdaxinxiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<SongdaxinxiEntity> page = this.selectPage(
                new Query<SongdaxinxiEntity>(params).getPage(),
                new EntityWrapper<SongdaxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<SongdaxinxiEntity> wrapper) {
		  Page<SongdaxinxiView> page =new Query<SongdaxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<SongdaxinxiView> selectListView(Wrapper<SongdaxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public SongdaxinxiView selectView(Wrapper<SongdaxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
