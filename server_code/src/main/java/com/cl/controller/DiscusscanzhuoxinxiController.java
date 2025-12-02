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

import com.cl.entity.DiscusscanzhuoxinxiEntity;
import com.cl.entity.view.DiscusscanzhuoxinxiView;

import com.cl.service.DiscusscanzhuoxinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 餐桌信息评论表
 * 后端接口
 * @author 
 * @email 
 * @date 2024-12-06 15:07:04
 */
@RestController
@RequestMapping("/discusscanzhuoxinxi")
public class DiscusscanzhuoxinxiController {
    @Autowired
    private DiscusscanzhuoxinxiService discusscanzhuoxinxiService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscusscanzhuoxinxiEntity discusscanzhuoxinxi,
                                                                                                                            HttpServletRequest request){
                                    EntityWrapper<DiscusscanzhuoxinxiEntity> ew = new EntityWrapper<DiscusscanzhuoxinxiEntity>();
                                                                                                                                                                                        
        
        
        PageUtils page = discusscanzhuoxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusscanzhuoxinxi), params), params));
        return R.ok().put("data", page);
    }
    
    
    
    
    
    
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DiscusscanzhuoxinxiEntity discusscanzhuoxinxi, 
		HttpServletRequest request){
        EntityWrapper<DiscusscanzhuoxinxiEntity> ew = new EntityWrapper<DiscusscanzhuoxinxiEntity>();

		PageUtils page = discusscanzhuoxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusscanzhuoxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscusscanzhuoxinxiEntity discusscanzhuoxinxi){
       	EntityWrapper<DiscusscanzhuoxinxiEntity> ew = new EntityWrapper<DiscusscanzhuoxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discusscanzhuoxinxi, "discusscanzhuoxinxi")); 
        return R.ok().put("data", discusscanzhuoxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscusscanzhuoxinxiEntity discusscanzhuoxinxi){
        EntityWrapper< DiscusscanzhuoxinxiEntity> ew = new EntityWrapper< DiscusscanzhuoxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discusscanzhuoxinxi, "discusscanzhuoxinxi")); 
		DiscusscanzhuoxinxiView discusscanzhuoxinxiView =  discusscanzhuoxinxiService.selectView(ew);
		return R.ok("查询餐桌信息评论表成功").put("data", discusscanzhuoxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscusscanzhuoxinxiEntity discusscanzhuoxinxi = discusscanzhuoxinxiService.selectById(id);
		discusscanzhuoxinxi = discusscanzhuoxinxiService.selectView(new EntityWrapper<DiscusscanzhuoxinxiEntity>().eq("id", id));
        return R.ok().put("data", discusscanzhuoxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscusscanzhuoxinxiEntity discusscanzhuoxinxi = discusscanzhuoxinxiService.selectById(id);
		discusscanzhuoxinxi = discusscanzhuoxinxiService.selectView(new EntityWrapper<DiscusscanzhuoxinxiEntity>().eq("id", id));
        return R.ok().put("data", discusscanzhuoxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiscusscanzhuoxinxiEntity discusscanzhuoxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(discusscanzhuoxinxi);
        discusscanzhuoxinxiService.insert(discusscanzhuoxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiscusscanzhuoxinxiEntity discusscanzhuoxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(discusscanzhuoxinxi);
        discusscanzhuoxinxiService.insert(discusscanzhuoxinxi);
        return R.ok();
    }

     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        DiscusscanzhuoxinxiEntity discusscanzhuoxinxi = discusscanzhuoxinxiService.selectOne(new EntityWrapper<DiscusscanzhuoxinxiEntity>().eq("", username));
        return R.ok().put("data", discusscanzhuoxinxi);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscusscanzhuoxinxiEntity discusscanzhuoxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discusscanzhuoxinxi);
        discusscanzhuoxinxiService.updateById(discusscanzhuoxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        discusscanzhuoxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	
	/**
     * 前端智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DiscusscanzhuoxinxiEntity discusscanzhuoxinxi, HttpServletRequest request,String pre){
        EntityWrapper<DiscusscanzhuoxinxiEntity> ew = new EntityWrapper<DiscusscanzhuoxinxiEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");
		PageUtils page = discusscanzhuoxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusscanzhuoxinxi), params), params));
        return R.ok().put("data", page);
    }









}
