package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;

import com.cl.entity.SongdaxinxiEntity;
import com.cl.entity.view.SongdaxinxiView;

import com.cl.service.SongdaxinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 送达信息
 * 后端接口
 * @author 
 * @email 
 * @date 2024-12-06 15:07:04
 */
@RestController
@RequestMapping("/songdaxinxi")
public class SongdaxinxiController {
    @Autowired
    private SongdaxinxiService songdaxinxiService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,SongdaxinxiEntity songdaxinxi,
                                                                                                                                                                    HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                    if(tableName.equals("yonghu")) {
                    songdaxinxi.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                    if(tableName.equals("paotuiyuan")) {
                    songdaxinxi.setPaotuizhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                EntityWrapper<SongdaxinxiEntity> ew = new EntityWrapper<SongdaxinxiEntity>();
                                                                                                                                                                                                                                                                
        
        
        PageUtils page = songdaxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, songdaxinxi), params), params));
        return R.ok().put("data", page);
    }
    
    
    
    
    
    
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,SongdaxinxiEntity songdaxinxi, 
		HttpServletRequest request){
        EntityWrapper<SongdaxinxiEntity> ew = new EntityWrapper<SongdaxinxiEntity>();

		PageUtils page = songdaxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, songdaxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( SongdaxinxiEntity songdaxinxi){
       	EntityWrapper<SongdaxinxiEntity> ew = new EntityWrapper<SongdaxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( songdaxinxi, "songdaxinxi")); 
        return R.ok().put("data", songdaxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(SongdaxinxiEntity songdaxinxi){
        EntityWrapper< SongdaxinxiEntity> ew = new EntityWrapper< SongdaxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( songdaxinxi, "songdaxinxi")); 
		SongdaxinxiView songdaxinxiView =  songdaxinxiService.selectView(ew);
		return R.ok("查询送达信息成功").put("data", songdaxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        SongdaxinxiEntity songdaxinxi = songdaxinxiService.selectById(id);
		songdaxinxi = songdaxinxiService.selectView(new EntityWrapper<SongdaxinxiEntity>().eq("id", id));
        return R.ok().put("data", songdaxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        SongdaxinxiEntity songdaxinxi = songdaxinxiService.selectById(id);
		songdaxinxi = songdaxinxiService.selectView(new EntityWrapper<SongdaxinxiEntity>().eq("id", id));
        return R.ok().put("data", songdaxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SongdaxinxiEntity songdaxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(songdaxinxi);
        songdaxinxiService.insert(songdaxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody SongdaxinxiEntity songdaxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(songdaxinxi);
        songdaxinxiService.insert(songdaxinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody SongdaxinxiEntity songdaxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(songdaxinxi);
        songdaxinxiService.updateById(songdaxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        songdaxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
