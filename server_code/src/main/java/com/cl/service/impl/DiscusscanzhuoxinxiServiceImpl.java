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


import com.cl.dao.DiscusscanzhuoxinxiDao;
import com.cl.entity.DiscusscanzhuoxinxiEntity;
import com.cl.service.DiscusscanzhuoxinxiService;
import com.cl.entity.view.DiscusscanzhuoxinxiView;

@Service("discusscanzhuoxinxiService")
public class DiscusscanzhuoxinxiServiceImpl extends ServiceImpl<DiscusscanzhuoxinxiDao, DiscusscanzhuoxinxiEntity> implements DiscusscanzhuoxinxiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusscanzhuoxinxiEntity> page = this.selectPage(
                new Query<DiscusscanzhuoxinxiEntity>(params).getPage(),
                new EntityWrapper<DiscusscanzhuoxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscusscanzhuoxinxiEntity> wrapper) {
		  Page<DiscusscanzhuoxinxiView> page =new Query<DiscusscanzhuoxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<DiscusscanzhuoxinxiView> selectListView(Wrapper<DiscusscanzhuoxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscusscanzhuoxinxiView selectView(Wrapper<DiscusscanzhuoxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
