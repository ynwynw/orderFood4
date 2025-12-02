<template>
	<div class="menu_wrapper">
		<el-menu :default-openeds="[]" :unique-opened="true" default-active="0" class="menu_view" mode="horizontal"
		 :ellipsis="false">
			<el-menu-item class="first-item" :index="0" @click="menuHandler('')">
				<i class="iconfont icon-zhuye2"></i>
				<span>首页</span>
			</el-menu-item>
			<template v-for=" (item,index) in menuList.backMenu" :key="item.menu">
				<el-sub-menu class="first-item" :index="index+2+''" popper-class="menu_popper">
					<template #title>
						<i class="iconfont" :class="item.fontClass"></i>
						<span>{{ item.menu }}</span>
					</template>
					<el-menu-item class="second-item" v-for=" (child,sort) in item.child" :key="sort"
						:index="(index+2)+'-'+sort"
						@click="menuHandler(child.classname||child.tableName,child.menuJump)">{{ child.menu }}
					</el-menu-item>
				</el-sub-menu>
			</template>
		</el-menu>
	</div>
</template>

<script setup>
	import menu from '@/utils/menu'
	import {
		ref,
		toRefs,
		getCurrentInstance,
		nextTick
	} from 'vue';
	import { useStore } from 'vuex'
	const store = useStore()
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	//props
	const props = defineProps({
		collapse: Boolean
	})
	const {
		collapse
	} = toRefs(props)
	//data
	const menuList = ref([])
	const role = ref('')
	//权限验证
	const btnAuth = (e,a)=>{
		return context?.$toolUtil.isAuth(e,a)
	}
	const init = () => {
		const menus = menu.list()
		if (menus) {
			menuList.value = menus
		}
		role.value = context?.$toolUtil.storageGet('role')

		for (let i = 0; i < menuList.value.length; i++) {
			if (menuList.value[i].roleName == role.value) {
				menuList.value = menuList.value[i];
				break;
			}
		}
	}
	const menuHandler = (name,menuJump) => {
        if(name == 'center'){
            context.$router.push(`/${role.value}Center`)
        }else if(name == 'storeup'){
            context.$router.push(`/storeup?type=${menuJump}`)
        }else if(name == 'exampaper' && menuJump == '12'){
            context.$router.push('/exampaperlist')
        }else if(name == 'examrecord' && menuJump == '22'){
            context.$router.push('/examfailrecord')
        }else{
            context.$router.push(`/${name}${menuJump?'?menuJump='+menuJump:''}`)
        }
	}
	init()
</script>

<style lang="scss" scoped>
	.el-sub-menu__hide-arrow{
		display: block !important;
	}
	// 总盒子
	.menu_view {
		:deep(.first-item.el-sub-menu) {
		}
		// 一级菜单
		:deep(.first-item) {
			&.el-sub-menu{
			}
			&.el-menu-item,>.el-sub-menu__title{
			}
			// 悬浮
			&.el-menu-item:hover,>.el-sub-menu__title:hover{
			}
			// 图标
			.iconfont {
			}
		
			// 标题
			span {
			}
		
			//箭头
			.el-sub-menu__icon-arrow {
			}
		}
		// 选中
		:deep(.is-active){
			&.el-menu-item{
			}
			&.el-sub-menu>.el-sub-menu__title{
			}
		}
	}
</style>
<style lang="scss">
	// 二级
	.menu_popper {
		border:none !important;
		background: none !important;

		// 二级总盒子
		.el-menu--popup {
			border: none !important;
		}

		// 二级菜单
		.second-item {
		}
		
		// 选中
		.is-active {
		}
		
		// 悬浮
		.second-item:hover {
		}
	}
</style>
<style>
/* 菜单展开样式 */
/* 中间内容总盒子 */
.main-container{
    margin: 0px 0px 0px 0px;
    padding: 80px 0px 0px !important;
    overflow: hidden;
    background: #EDEFF3;
}

/* 总盒子 */
.menu_wrapper{
    width: 100%;
    background: none;
    height: auto;
    overflow: hidden;
    position: fixed;
    left: 0px;
    border-width: 0px;
    border-style: solid;
    border-color: rgb(255, 255, 255);
    padding: 0px;
    transition: all 0.3s ease-in-out 0s;
    z-index: 8;
    background-image: url(http://clfile.zggen.cn/20241031/cc57fdf60ebd401abad4ae0cb6384fbb.png);
    background-size: 100% 250px;
    background-position-y: -80px;
    text-align: center;
}
/* 菜单盒子 */
.menu_wrapper .menu_view.el-menu--horizontal{
    height: 100%;
    color: rgb(255, 255, 255);
    padding: 0;
    border: 0px;
    transition: all 0s ease 0s;
    background: transparent;
    border-bottom: 4px solid;
    margin: 0 10px;
    overflow-x: auto;
    overflow-y: hidden;
    display: inline-flex;
    max-width: calc(100% - 20px);
}
.menu_wrapper .menu_view::-webkit-scrollbar { background: none;height: 9px;}

.menu_wrapper .menu_view:hover::-webkit-scrollbar-thumb {
    background: rgba(0,0,0,0.2);
    border-radius: 4px;
}

/* 一级菜单 */
/* 盒子 */
.menu_wrapper .menu_view li.el-sub-menu{
    padding: 0px;
    cursor: pointer;
    position: relative;
    white-space: nowrap;
    background: none;
}
/* 图标 */
.menu_wrapper .menu_view li.el-sub-menu .el-sub-menu__title .el-icon-location{
    vertical-align: middle;
    margin: 0px 5px 0px 0px;
    width: 20px;
    text-align: center;
    font-size: 20px;
    color: inherit;
}
/* item */
.menu_wrapper .menu_view li.el-sub-menu .el-sub-menu__title{
    height: 40px;
    padding: 0px 10px 0px 20px;
    color: rgb(255, 255, 255);
    background: none;
    line-height: 40px;
    border-width: 0px 0px 0px;
    border-style: solid;
    border-color: rgb(114, 96, 89);
    font-weight: 600;
    margin: 0px;
    transition: all 0s ease 0s;
}
/* 悬浮*/
.menu_wrapper .menu_view li.el-sub-menu .el-sub-menu__title:hover{
    background: none;
    color: #fff;
}
/* 选中 */
.menu_wrapper .menu_view li.el-sub-menu .el-sub-menu__title.is-active{
    background: #4f403d;
}
/* 箭头*/
.menu_wrapper .menu_view li.el-sub-menu .el-sub-menu__title .el-sub-menu__icon-arrow{
    position: absolute;
    margin: -6px 0px 0px 8px;
    font-size: 12px;
    vertical-align: middle;
    color: inherit;
    right: 10px;
    display: none;
}
.menu_wrapper .menu_view li.el-menu-item{
    height: 40px;
    padding: 0px 10px 0px 20px;
    line-height: 40px;
    border-width: 0px;
    border-style: solid;
    border-color: rgb(255, 156, 5);
    font-weight: 600;
    margin: 0px;
    transition: all 0s ease 0s;
    color: #fff;
}
.menu_wrapper .menu_view li.el-menu-item:hover{
    background: #fff;
}
.menu_wrapper .menu_view li.el-menu-item.is-active{
    background: none!important;
    border-bottom: none;
    color: #fff!important;
}


.menu_wrapper .first-item:hover {
    background: none!important;
    color: #fff!important;
}

.el-menu.el-menu--popup {
    box-shadow: 0px 4px 10px 0px #FFD4A0;
    border-radius: 5px;
    padding: 10px;
    width: 100px!;
}

.el-menu-item.second-item.is-active {
    background: linear-gradient( 180deg, #FF9A5D 0%, #FDC95C 100%);
    border-radius: 5px;
    color: #fff!important;
}

.el-menu-item.second-item {
    text-align: center;
    display: block;
}

.first-item i.iconfont {
    margin-right: 4px;
}
</style>