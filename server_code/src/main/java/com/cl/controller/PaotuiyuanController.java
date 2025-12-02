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

import com.cl.entity.PaotuiyuanEntity;
import com.cl.entity.view.PaotuiyuanView;

import com.cl.service.PaotuiyuanService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 跑腿员
 * 后端接口
 * @author 
 * @email 
 * @date 2024-12-06 15:07:03
 */
@RestController
@RequestMapping("/paotuiyuan")
public class PaotuiyuanController {
    @Autowired
    private PaotuiyuanService paotuiyuanService;



	@Autowired
	private TokenService tokenService;
	
	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		PaotuiyuanEntity u = paotuiyuanService.selectOne(new EntityWrapper<PaotuiyuanEntity>().eq("paotuizhanghao", username));
        if(u==null || !u.getMima().equals(password)) {
            return R.error("账号或密码不正确");
        }
		String token = tokenService.generateToken(u.getId(), username,"paotuiyuan",  "跑腿员" );
		return R.ok().put("token", token);
	}


	
	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody PaotuiyuanEntity paotuiyuan){
    	//ValidatorUtils.validateEntity(paotuiyuan);
                            PaotuiyuanEntity u = paotuiyuanService.selectOne(new EntityWrapper<PaotuiyuanEntity>().eq("paotuizhanghao", paotuiyuan.getPaotuizhanghao()));
                                                                        		if(u!=null) {
			return R.error("注册用户已存在");
		}
		Long uId = new Date().getTime();
		paotuiyuan.setId(uId);
        paotuiyuanService.insert(paotuiyuan);
        return R.ok();
    }

	
	/**
	 * 退出
	 */
	@RequestMapping("/logout")
	public R logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return R.ok("退出成功");
	}
	
	/**
     * 获取用户的session用户信息
     */
    @RequestMapping("/session")
    public R getCurrUser(HttpServletRequest request){
    	Long id = (Long)request.getSession().getAttribute("userId");
        return R.ok().put("data", paotuiyuanService.selectView(new EntityWrapper<PaotuiyuanEntity>().eq("id", id)));
    }
    
    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	PaotuiyuanEntity u = paotuiyuanService.selectOne(new EntityWrapper<PaotuiyuanEntity>().eq("paotuizhanghao", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        u.setMima("123456");
        paotuiyuanService.updateById(u);
        return R.ok("密码已重置为：123456");
    }




    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,PaotuiyuanEntity paotuiyuan,
                                                                                                                            HttpServletRequest request){
                                    EntityWrapper<PaotuiyuanEntity> ew = new EntityWrapper<PaotuiyuanEntity>();
                                                                                                                                                                                        
        
        
        PageUtils page = paotuiyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, paotuiyuan), params), params));
        return R.ok().put("data", page);
    }
    
    
    
    
    
    
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,PaotuiyuanEntity paotuiyuan, 
		HttpServletRequest request){
        EntityWrapper<PaotuiyuanEntity> ew = new EntityWrapper<PaotuiyuanEntity>();

		PageUtils page = paotuiyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, paotuiyuan), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( PaotuiyuanEntity paotuiyuan){
       	EntityWrapper<PaotuiyuanEntity> ew = new EntityWrapper<PaotuiyuanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( paotuiyuan, "paotuiyuan")); 
        return R.ok().put("data", paotuiyuanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(PaotuiyuanEntity paotuiyuan){
        EntityWrapper< PaotuiyuanEntity> ew = new EntityWrapper< PaotuiyuanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( paotuiyuan, "paotuiyuan")); 
		PaotuiyuanView paotuiyuanView =  paotuiyuanService.selectView(ew);
		return R.ok("查询跑腿员成功").put("data", paotuiyuanView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        PaotuiyuanEntity paotuiyuan = paotuiyuanService.selectById(id);
		paotuiyuan = paotuiyuanService.selectView(new EntityWrapper<PaotuiyuanEntity>().eq("id", id));
        return R.ok().put("data", paotuiyuan);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        PaotuiyuanEntity paotuiyuan = paotuiyuanService.selectById(id);
		paotuiyuan = paotuiyuanService.selectView(new EntityWrapper<PaotuiyuanEntity>().eq("id", id));
        return R.ok().put("data", paotuiyuan);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody PaotuiyuanEntity paotuiyuan, HttpServletRequest request){
        if(paotuiyuanService.selectCount(new EntityWrapper<PaotuiyuanEntity>().eq("paotuizhanghao", paotuiyuan.getPaotuizhanghao()))>0) {
            return R.error("跑腿账号已存在");
        }
    	paotuiyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(paotuiyuan);
        PaotuiyuanEntity u = paotuiyuanService.selectOne(new EntityWrapper<PaotuiyuanEntity>().eq("paotuizhanghao", paotuiyuan.getPaotuizhanghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		paotuiyuan.setId(new Date().getTime());
        paotuiyuanService.insert(paotuiyuan);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody PaotuiyuanEntity paotuiyuan, HttpServletRequest request){
        if(paotuiyuanService.selectCount(new EntityWrapper<PaotuiyuanEntity>().eq("paotuizhanghao", paotuiyuan.getPaotuizhanghao()))>0) {
            return R.error("跑腿账号已存在");
        }
    	paotuiyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(paotuiyuan);
        PaotuiyuanEntity u = paotuiyuanService.selectOne(new EntityWrapper<PaotuiyuanEntity>().eq("paotuizhanghao", paotuiyuan.getPaotuizhanghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		paotuiyuan.setId(new Date().getTime());
        paotuiyuanService.insert(paotuiyuan);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody PaotuiyuanEntity paotuiyuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(paotuiyuan);
        paotuiyuanService.updateById(paotuiyuan);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        paotuiyuanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
