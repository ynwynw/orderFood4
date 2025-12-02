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

import com.cl.entity.CanzhuoxinxiEntity;
import com.cl.entity.view.CanzhuoxinxiView;

import com.cl.service.CanzhuoxinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;
import com.cl.service.StoreupService;
import com.cl.entity.StoreupEntity;

/**
 * 餐桌信息
 * 后端接口
 * @author 
 * @email 
 * @date 2024-12-06 15:07:04
 */
@RestController
@RequestMapping("/canzhuoxinxi")
public class CanzhuoxinxiController {
    @Autowired
    private CanzhuoxinxiService canzhuoxinxiService;

    @Autowired
    private StoreupService storeupService;






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CanzhuoxinxiEntity canzhuoxinxi,
                                                                                                                                            HttpServletRequest request){
                                    EntityWrapper<CanzhuoxinxiEntity> ew = new EntityWrapper<CanzhuoxinxiEntity>();
                                                                                                                                                                                                                        
        
        
        PageUtils page = canzhuoxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, canzhuoxinxi), params), params));
        return R.ok().put("data", page);
    }
    
    
    
    
    
    
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CanzhuoxinxiEntity canzhuoxinxi, 
		HttpServletRequest request){
        EntityWrapper<CanzhuoxinxiEntity> ew = new EntityWrapper<CanzhuoxinxiEntity>();

		PageUtils page = canzhuoxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, canzhuoxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CanzhuoxinxiEntity canzhuoxinxi){
       	EntityWrapper<CanzhuoxinxiEntity> ew = new EntityWrapper<CanzhuoxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( canzhuoxinxi, "canzhuoxinxi")); 
        return R.ok().put("data", canzhuoxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CanzhuoxinxiEntity canzhuoxinxi){
        EntityWrapper< CanzhuoxinxiEntity> ew = new EntityWrapper< CanzhuoxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( canzhuoxinxi, "canzhuoxinxi")); 
		CanzhuoxinxiView canzhuoxinxiView =  canzhuoxinxiService.selectView(ew);
		return R.ok("查询餐桌信息成功").put("data", canzhuoxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CanzhuoxinxiEntity canzhuoxinxi = canzhuoxinxiService.selectById(id);
		canzhuoxinxi = canzhuoxinxiService.selectView(new EntityWrapper<CanzhuoxinxiEntity>().eq("id", id));
        return R.ok().put("data", canzhuoxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CanzhuoxinxiEntity canzhuoxinxi = canzhuoxinxiService.selectById(id);
		canzhuoxinxi = canzhuoxinxiService.selectView(new EntityWrapper<CanzhuoxinxiEntity>().eq("id", id));
        return R.ok().put("data", canzhuoxinxi);
    }
    


    /**
     * 赞或踩
     */
    @RequestMapping("/thumbsup/{id}")
    public R vote(@PathVariable("id") String id,String type){
        CanzhuoxinxiEntity canzhuoxinxi = canzhuoxinxiService.selectById(id);
        if(type.equals("1")) {
        	canzhuoxinxi.setThumbsupNumber(canzhuoxinxi.getThumbsupNumber()+1);
        } else {
        	canzhuoxinxi.setCrazilyNumber(canzhuoxinxi.getCrazilyNumber()+1);
        }
        canzhuoxinxiService.updateById(canzhuoxinxi);
        return R.ok("投票成功");
    }

    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CanzhuoxinxiEntity canzhuoxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(canzhuoxinxi);
        canzhuoxinxiService.insert(canzhuoxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody CanzhuoxinxiEntity canzhuoxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(canzhuoxinxi);
        canzhuoxinxiService.insert(canzhuoxinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody CanzhuoxinxiEntity canzhuoxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(canzhuoxinxi);
        canzhuoxinxiService.updateById(canzhuoxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        canzhuoxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
