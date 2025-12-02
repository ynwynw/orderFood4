	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import news from '@/views/news/list'
	import discusscanzhuoxinxi from '@/views/discusscanzhuoxinxi/list'
	import jiedanxinxi from '@/views/jiedanxinxi/list'
	import songdaxinxi from '@/views/songdaxinxi/list'
	import storeup from '@/views/storeup/list'
	import caipinxinxi from '@/views/caipinxinxi/list'
	import users from '@/views/users/list'
	import caipinfenlei from '@/views/caipinfenlei/list'
	import yonghu from '@/views/yonghu/list'
	import canzhuoxinxi from '@/views/canzhuoxinxi/list'
	import xiadanxinxi from '@/views/xiadanxinxi/list'
	import shouhuoxinxi from '@/views/shouhuoxinxi/list'
	import messages from '@/views/messages/list'
	import orders from '@/views/orders/list'
	import discusscaipinxinxi from '@/views/discusscaipinxinxi/list'
	import config from '@/views/config/list'
	import paotuiyuan from '@/views/paotuiyuan/list'
	import usersCenter from '@/views/users/center'
	import paotuiyuanRegister from '@/views/paotuiyuan/register'
	import paotuiyuanCenter from '@/views/paotuiyuan/center'

export const routes = [{
		path: '/login',
		name: 'login',
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: '首页',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true
			}
		}, {
			path: '/updatepassword',
			name: '修改密码',
			component: () => import('../views/updatepassword.vue')
		}
		
		,{
			path: '/usersCenter',
			name: '管理员个人中心',
			component: usersCenter
		}
		,{
			path: '/paotuiyuanCenter',
			name: '跑腿员个人中心',
			component: paotuiyuanCenter
		}
		,{
			path: '/news',
			name: '菜品资讯',
			component: news
		}
		,{
			path: '/discusscanzhuoxinxi',
			name: '餐桌信息评论-评论',
			component: discusscanzhuoxinxi
		}
		,{
			path: '/jiedanxinxi',
			name: '接单信息',
			component: jiedanxinxi
		}
		,{
			path: '/songdaxinxi',
			name: '送达信息',
			component: songdaxinxi
		}
		,{
			path: '/storeup',
			name: '我的收藏',
			component: storeup
		}
		,{
			path: '/caipinxinxi',
			name: '菜品信息',
			component: caipinxinxi
		}
		,{
			path: '/users',
			name: '管理员',
			component: users
		}
		,{
			path: '/caipinfenlei',
			name: '菜品分类',
			component: caipinfenlei
		}
		,{
			path: '/yonghu',
			name: '用户',
			component: yonghu
		}
		,{
			path: '/canzhuoxinxi',
			name: '餐桌信息',
			component: canzhuoxinxi
		}
		,{
			path: '/xiadanxinxi',
			name: '下单信息',
			component: xiadanxinxi
		}
		,{
			path: '/shouhuoxinxi',
			name: '收货信息',
			component: shouhuoxinxi
		}
		,{
			path: '/messages',
			name: '留言板',
			component: messages
		}
		,{
			path: '/orders',
			name: '订单管理',
			component: orders
		}
		,{
			path: '/discusscaipinxinxi',
			name: '菜品信息评论-评论',
			component: discusscaipinxinxi
		}
		,{
			path: '/config',
			name: '轮播图',
			component: config
		}
		,{
			path: '/paotuiyuan',
			name: '跑腿员',
			component: paotuiyuan
		}
		]
	},
	{
		path: '/paotuiyuanRegister',
		name: '跑腿员注册',
		component: paotuiyuanRegister
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
