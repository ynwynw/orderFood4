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

import com.cl.entity.XiadanxinxiEntity;
import com.cl.entity.view.XiadanxinxiView;

import com.cl.service.XiadanxinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 下单信息
 * 后端接口
 * @author 
 * @email 
 * @date 2024-12-06 15:07:04
 */
@RestController
@RequestMapping("/xiadanxinxi")
public class XiadanxinxiController {
    @Autowired
    private XiadanxinxiService xiadanxinxiService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,XiadanxinxiEntity xiadanxinxi,
                                                                                                                                HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                if(tableName.equals("yonghu")) {
                    xiadanxinxi.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                EntityWrapper<XiadanxinxiEntity> ew = new EntityWrapper<XiadanxinxiEntity>();
                                                                                                                                                                                                    
        
        
        PageUtils page = xiadanxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xiadanxinxi), params), params));
        return R.ok().put("data", page);
    }
    
    
    
    
    
    
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,XiadanxinxiEntity xiadanxinxi, 
		HttpServletRequest request){
        EntityWrapper<XiadanxinxiEntity> ew = new EntityWrapper<XiadanxinxiEntity>();

		PageUtils page = xiadanxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xiadanxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( XiadanxinxiEntity xiadanxinxi){
       	EntityWrapper<XiadanxinxiEntity> ew = new EntityWrapper<XiadanxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( xiadanxinxi, "xiadanxinxi")); 
        return R.ok().put("data", xiadanxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(XiadanxinxiEntity xiadanxinxi){
        EntityWrapper< XiadanxinxiEntity> ew = new EntityWrapper< XiadanxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( xiadanxinxi, "xiadanxinxi")); 
		XiadanxinxiView xiadanxinxiView =  xiadanxinxiService.selectView(ew);
		return R.ok("查询下单信息成功").put("data", xiadanxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        XiadanxinxiEntity xiadanxinxi = xiadanxinxiService.selectById(id);
		xiadanxinxi = xiadanxinxiService.selectView(new EntityWrapper<XiadanxinxiEntity>().eq("id", id));
        return R.ok().put("data", xiadanxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        XiadanxinxiEntity xiadanxinxi = xiadanxinxiService.selectById(id);
		xiadanxinxi = xiadanxinxiService.selectView(new EntityWrapper<XiadanxinxiEntity>().eq("id", id));
        return R.ok().put("data", xiadanxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody XiadanxinxiEntity xiadanxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(xiadanxinxi);
        xiadanxinxiService.insert(xiadanxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody XiadanxinxiEntity xiadanxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(xiadanxinxi);
        xiadanxinxiService.insert(xiadanxinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody XiadanxinxiEntity xiadanxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xiadanxinxi);
        xiadanxinxiService.updateById(xiadanxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        xiadanxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
