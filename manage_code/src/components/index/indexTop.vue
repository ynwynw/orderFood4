<template>
  <div class="top_view">
    <div class="top_left_view">
      <div v-if="date && weather" class="weather_time_view"></div>
    </div>

    <div class="projectTitle">在线订餐系统</div>
    <div class="top_right_view">
      <el-dropdown class="avatar-container" trigger="hover">
        <div class="avatar-wrapper">
          <div class="nickname">
            欢迎 {{ $toolUtil.storageGet('adminName') }}
          </div>
          <img class="user-avatar" :src="store.getters['user/avatar']" />
          <el-icon class="el-icon-arrow-down">
            <arrow-down />
          </el-icon>
        </div>
        <template #dropdown>
          <el-dropdown-menu class="user-dropDown" slot="dropdown">
            <el-dropdown-item @click="centerClick"> 个人中心 </el-dropdown-item>
            <el-dropdown-item @click="updatepasswordClick">
              修改密码
            </el-dropdown-item>
            <el-dropdown-item>
              <span style="display: block" @click="frontClick">系统前台</span>
            </el-dropdown-item>
            <el-dropdown-item>
              <span style="display: block" @click="onLogout">退出登录</span>
            </el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>
    </div>
  </div>
</template>

<script setup>
import axios from 'axios'
import moment from 'moment'
import { ElMessageBox } from 'element-plus'
import {
  toRefs,
  defineEmits,
  getCurrentInstance,
  ref,
  onBeforeUnmount,
  computed,
} from 'vue'

import { useRouter, useRoute } from 'vue-router'
const router = useRouter()
const context = getCurrentInstance()?.appContext.config.globalProperties
const emit = defineEmits(['collapseChange'])
const role = context?.$toolUtil.storageGet('sessionTable')
const roleName = context?.$toolUtil.storageGet('role')

const props = defineProps({
  collapse: Boolean,
})
const { collapse } = toRefs(props)

//获取用户信息
import { useStore } from 'vuex'
const store = useStore()
const user = computed(() => store.getters['user/session'])
const avatar = ref(store.state.user.avatar)
if (!store.state.user.session.id) {
  store.dispatch('user/getSession')
}
const date = ref('')
const timer = ref('')
const interval = ref(null)
onBeforeUnmount(() => {
  clearInterval(interval.value)
})
interval.value = setInterval(() => {
  date.value = context?.$toolUtil.getCurDate()
  timer.value = context?.$toolUtil.getCurDateTime().split(' ')[1]
}, 1000)
const toggleClick = () => {
  emit('collapseChange')
}
// 退出登录
const onLogout = () => {
  let toolUtil = context?.$toolUtil
  store.dispatch('delAllCachedViews')
  store.dispatch('delAllVisitedViews')
  toolUtil.storageClear()
  router.replace({
    name: 'login',
  })
}
// 跳转前台
const frontClick = () => {
  window.open(`${context.$config.url}client/index.html#/index/home`, '_blank')
}
// 个人中心
const centerClick = () => {
  router.push(`/${role}Center`)
}
// 修改密码
const updatepasswordClick = () => {
  router.push(`/updatepassword`)
}
</script>

<style lang="scss" scoped>
// 总盒子
.top_view {
  // 左边盒子
  .top_left_view {
    display: none;
    .weather_time_view {
      .weather {
        .city {
        }
        .wea {
        }
      }
      .time {
        .date {
        }
        .timer {
        }
      }
    }
  }
  // 标题
  .projectTitle {
  }
  // 右部盒子
  .top_right_view {
    // 头像盒子
    .avatar-container {
      .avatar-wrapper {
        // 昵称
        .nickname {
        }
        // 头像
        .user-avatar {
        }
        // 图标
        .el-icon-arrow-down {
        }
      }
    }
  }
}
// 下拉盒子
.el-dropdown-menu {
  // 下拉盒子itme
  :deep(.el-dropdown-menu__item) {
  }
  // item悬浮
  :deep(.el-dropdown-menu__item:hover) {
  }
}
</style>
<style>
/*总盒子*/
.top_view {
  height: 80px;
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  position: fixed;
  left: 0px;
  top: 0px;
  z-index: 9;
  padding: 0px;
  border-width: 0px;
  border-style: solid;
  background-image: url(http://clfile.zggen.cn/20241031/cc57fdf60ebd401abad4ae0cb6384fbb.png);
  background-size: 100% 250px;
}
/*标题*/
.top_view .projectTitle {
  font-size: 24px;
  margin: 0px;
  padding: 0px 0px 0px 20px;
  line-height: 1;
  width: 100%;
  font-weight: 600;
  color: #fff;
}

/*左边盒子*/
.top_left_view {
  width: auto;
  display: flex;
  height: 100%;
  align-items: center;
}
/*折叠按钮*/
.top_left_view .fold_view {
  display: flex;
  padding: 0px;
  margin: 0px 0px 0px 222px;
  background: rgb(139, 92, 126);
  border-radius: 50%;
  width: 32px;
  height: 32px;
  align-items: center;
  justify-content: center;
}
.top_left_view .fold_view:hover {
  background: #fa9fa4;
}
/*图标*/
.top_left_view .fold_view .icons {
  font-size: 24px;
  color: rgb(255, 255, 255);
}

/*系统公告*/
.top_view .notice-btn {
  background: #fff2d0;
  border: none;
  padding: 0 10px;
  margin: 0 20px;
  height: 50px;
  line-height: 50px;
  font-size: 16px;
  color: #000;
}
.top_view .notice-btn:hover {
  color: #fff;
}
.top_view .notice-btn .iconfont {
  font-size: 20px;
}

/*右边盒子 横排*/
.top_right_view {
  width: auto;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: flex-end;
  order: 3;
}
.top_right_view .actionBar {
}
.top_right_view .actionBar .item {
  float: left;
  margin-right: 20px;
  margin-bottom: 5px;
  font-size: 16px;
  color: #8b5c7e;
  font-weight: 500;
}
.top_right_view .actionBar .item:hover {
  color: #fff;
  cursor: pointer;
}
.top_right_view .actionBar .item i {
  font-size: 18px;
}

.top_view .user-info {
  position: absolute;
  left: 20px;
  display: flex;
  align-items: center;
}
.top_view .user-info .img-wrapper {
  margin-right: 10px;
}
.top_view .user-info .img-wrapper .user-avatar {
  width: 50px;
}
.top_view .user-info .nickname {
  font-size: 16px;
  color: #fff;
}

.weather {
  display: flex;
  white-space: nowrap;
  align-items: center;
  background: #fff2d0;
  height: 50px;
  border-radius: 6px;
  margin: 0 20px;
  padding: 0px 16px;
}

.nowDate {
  background: #fff2d0;
  padding: 0 20px;
  height: 50px;
  display: flex;
  align-items: center;
  white-space: nowrap;
  border-radius: 6px;
  margin: 0 20px;
}

.avatar-container img.user-avatar {
  width: 50px;
  height: 50px;
  border-radius: 50%;
}

.avatar-wrapper {
  display: flex;
  align-items: center;
  white-space: nowrap;
  column-gap: 6px;
  color: #fff;
}

.avatar-container .nickname {
  order: 2;
}

.avatar-container .el-icon {
  order: 3;
}

.avatar-container.el-dropdown {
  margin: 0 20px;
}

.main-container:after {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 250px;
  background-image: url(http://clfile.zggen.cn/20241031/cc57fdf60ebd401abad4ae0cb6384fbb.png);
  background-size: 100% 100%;
  z-index: -1;
}
</style>
