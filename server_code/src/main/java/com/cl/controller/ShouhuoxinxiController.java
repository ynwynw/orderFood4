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

import com.cl.entity.ShouhuoxinxiEntity;
import com.cl.entity.view.ShouhuoxinxiView;

import com.cl.service.ShouhuoxinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 收货信息
 * 后端接口
 * @author 
 * @email 
 * @date 2024-12-06 15:07:04
 */
@RestController
@RequestMapping("/shouhuoxinxi")
public class ShouhuoxinxiController {
    @Autowired
    private ShouhuoxinxiService shouhuoxinxiService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ShouhuoxinxiEntity shouhuoxinxi,
                                                                                                                                                                    HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                    if(tableName.equals("yonghu")) {
                    shouhuoxinxi.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                                            if(tableName.equals("paotuiyuan")) {
                    shouhuoxinxi.setPaotuizhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                        EntityWrapper<ShouhuoxinxiEntity> ew = new EntityWrapper<ShouhuoxinxiEntity>();
                                                                                                                                                                                                                                                                
        
        
        PageUtils page = shouhuoxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shouhuoxinxi), params), params));
        return R.ok().put("data", page);
    }
    
    
    
    
    
    
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ShouhuoxinxiEntity shouhuoxinxi, 
		HttpServletRequest request){
        EntityWrapper<ShouhuoxinxiEntity> ew = new EntityWrapper<ShouhuoxinxiEntity>();

		PageUtils page = shouhuoxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shouhuoxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ShouhuoxinxiEntity shouhuoxinxi){
       	EntityWrapper<ShouhuoxinxiEntity> ew = new EntityWrapper<ShouhuoxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( shouhuoxinxi, "shouhuoxinxi")); 
        return R.ok().put("data", shouhuoxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ShouhuoxinxiEntity shouhuoxinxi){
        EntityWrapper< ShouhuoxinxiEntity> ew = new EntityWrapper< ShouhuoxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( shouhuoxinxi, "shouhuoxinxi")); 
		ShouhuoxinxiView shouhuoxinxiView =  shouhuoxinxiService.selectView(ew);
		return R.ok("查询收货信息成功").put("data", shouhuoxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ShouhuoxinxiEntity shouhuoxinxi = shouhuoxinxiService.selectById(id);
		shouhuoxinxi = shouhuoxinxiService.selectView(new EntityWrapper<ShouhuoxinxiEntity>().eq("id", id));
        return R.ok().put("data", shouhuoxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ShouhuoxinxiEntity shouhuoxinxi = shouhuoxinxiService.selectById(id);
		shouhuoxinxi = shouhuoxinxiService.selectView(new EntityWrapper<ShouhuoxinxiEntity>().eq("id", id));
        return R.ok().put("data", shouhuoxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ShouhuoxinxiEntity shouhuoxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(shouhuoxinxi);
        shouhuoxinxiService.insert(shouhuoxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ShouhuoxinxiEntity shouhuoxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(shouhuoxinxi);
        shouhuoxinxiService.insert(shouhuoxinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ShouhuoxinxiEntity shouhuoxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shouhuoxinxi);
        shouhuoxinxiService.updateById(shouhuoxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        shouhuoxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
