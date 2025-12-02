import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'
import login from '../views/pages/login.vue'
import newsList from '@/views/pages/news/list'
import messagesList from '@/views/pages/messages/list'
import yonghuList from '@/views/pages/yonghu/list'
import yonghuDetail from '@/views/pages/yonghu/formModel'
import yonghuAdd from '@/views/pages/yonghu/formAdd'
import yonghuRegister from '@/views/pages/yonghu/register'
import yonghuCenter from '@/views/pages/yonghu/center'
import paotuiyuanList from '@/views/pages/paotuiyuan/list'
import paotuiyuanDetail from '@/views/pages/paotuiyuan/formModel'
import paotuiyuanAdd from '@/views/pages/paotuiyuan/formAdd'
import caipinfenleiList from '@/views/pages/caipinfenlei/list'
import caipinfenleiDetail from '@/views/pages/caipinfenlei/formModel'
import caipinfenleiAdd from '@/views/pages/caipinfenlei/formAdd'
import caipinxinxiList from '@/views/pages/caipinxinxi/list'
import caipinxinxiDetail from '@/views/pages/caipinxinxi/formModel'
import caipinxinxiAdd from '@/views/pages/caipinxinxi/formAdd'
import storeupList from '@/views/pages/storeup/list'
import canzhuoxinxiList from '@/views/pages/canzhuoxinxi/list'
import canzhuoxinxiDetail from '@/views/pages/canzhuoxinxi/formModel'
import canzhuoxinxiAdd from '@/views/pages/canzhuoxinxi/formAdd'
import xiadanxinxiList from '@/views/pages/xiadanxinxi/list'
import xiadanxinxiDetail from '@/views/pages/xiadanxinxi/formModel'
import xiadanxinxiAdd from '@/views/pages/xiadanxinxi/formAdd'
import jiedanxinxiList from '@/views/pages/jiedanxinxi/list'
import jiedanxinxiDetail from '@/views/pages/jiedanxinxi/formModel'
import jiedanxinxiAdd from '@/views/pages/jiedanxinxi/formAdd'
import songdaxinxiList from '@/views/pages/songdaxinxi/list'
import songdaxinxiDetail from '@/views/pages/songdaxinxi/formModel'
import songdaxinxiAdd from '@/views/pages/songdaxinxi/formAdd'
import shouhuoxinxiList from '@/views/pages/shouhuoxinxi/list'
import shouhuoxinxiDetail from '@/views/pages/shouhuoxinxi/formModel'
import shouhuoxinxiAdd from '@/views/pages/shouhuoxinxi/formAdd'
import cartList from '@/views/pages/shop_order/cart'
import order_confirm from '@/views/pages/shop_order/confirm'
import ordersList from '@/views/pages/shop_order/list'

const routes = [{
		path: '/',
		redirect: '/index/home'
	},
	{
		path: '/index',
		component: index,
		children: [{
			path: 'home',
			component: home
		}
		, {
			path: 'newsList',
			component: newsList
		}
		, {
			path: 'messagesList',
			component: messagesList
		}
		, {
			path: 'yonghuList',
			component: yonghuList
		}, {
			path: 'yonghuDetail',
			component: yonghuDetail
		}, {
			path: 'yonghuAdd',
			component: yonghuAdd
		}
		, {
			path: 'yonghuCenter',
			component: yonghuCenter
		}
		, {
			path: 'paotuiyuanList',
			component: paotuiyuanList
		}, {
			path: 'paotuiyuanDetail',
			component: paotuiyuanDetail
		}, {
			path: 'paotuiyuanAdd',
			component: paotuiyuanAdd
		}
		, {
			path: 'caipinfenleiList',
			component: caipinfenleiList
		}, {
			path: 'caipinfenleiDetail',
			component: caipinfenleiDetail
		}, {
			path: 'caipinfenleiAdd',
			component: caipinfenleiAdd
		}
		, {
			path: 'caipinxinxiList',
			component: caipinxinxiList
		}, {
			path: 'caipinxinxiDetail',
			component: caipinxinxiDetail
		}, {
			path: 'caipinxinxiAdd',
			component: caipinxinxiAdd
		}
        , {
            path: 'storeupList',
            component: storeupList
        }
		, {
			path: 'canzhuoxinxiList',
			component: canzhuoxinxiList
		}, {
			path: 'canzhuoxinxiDetail',
			component: canzhuoxinxiDetail
		}, {
			path: 'canzhuoxinxiAdd',
			component: canzhuoxinxiAdd
		}
		, {
			path: 'xiadanxinxiList',
			component: xiadanxinxiList
		}, {
			path: 'xiadanxinxiDetail',
			component: xiadanxinxiDetail
		}, {
			path: 'xiadanxinxiAdd',
			component: xiadanxinxiAdd
		}
		, {
			path: 'jiedanxinxiList',
			component: jiedanxinxiList
		}, {
			path: 'jiedanxinxiDetail',
			component: jiedanxinxiDetail
		}, {
			path: 'jiedanxinxiAdd',
			component: jiedanxinxiAdd
		}
		, {
			path: 'songdaxinxiList',
			component: songdaxinxiList
		}, {
			path: 'songdaxinxiDetail',
			component: songdaxinxiDetail
		}, {
			path: 'songdaxinxiAdd',
			component: songdaxinxiAdd
		}
		, {
			path: 'shouhuoxinxiList',
			component: shouhuoxinxiList
		}, {
			path: 'shouhuoxinxiDetail',
			component: shouhuoxinxiDetail
		}, {
			path: 'shouhuoxinxiAdd',
			component: shouhuoxinxiAdd
		}
		, {
			path: 'cartList',
			component: cartList
		}
		, {
			path: 'order_confirm',
			component: order_confirm
		}
		, {
			path: 'ordersList',
			component: ordersList
		}
		]
	},
	{
		path: '/login',
		component: login
	}
	,{
		path: '/yonghuRegister',
		component: yonghuRegister
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})

export default router
