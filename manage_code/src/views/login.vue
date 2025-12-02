<template>
  <div>
    <div class="login_view">
      <el-form :model="loginForm" class="login_form">
        <div class="title_view">在线订餐系统登录</div>
        <div class="list_item" v-if="loginType == 1">
          <div class="list_label">账号：</div>
          <input
            class="list_inp"
            v-model="loginForm.username"
            placeholder="请输入账号"
            name="username"
          />
        </div>
        <div class="list_item" v-if="loginType == 1">
          <div class="list_label">密码：</div>
          <input
            class="list_inp"
            v-model="loginForm.password"
            type="password"
            placeholder="请输入密码"
            @keydown.enter.native="handleLogin"
          />
        </div>
        <div class="list_type" v-if="userList.length > 1">
          <el-radio
            v-for="(item, index) in userList"
            :key="index"
            v-model="loginForm.role"
            :label="item.roleName"
            >{{ item.roleName }}</el-radio
          >
        </div>
        <div class="btn_view">
          <el-button
            class="login"
            v-if="loginType == 1"
            type="success"
            @click="handleLogin"
            >登录</el-button
          >
          <el-button
            class="register"
            type="primary"
            @click="handleRegister('paotuiyuan')"
            >注册跑腿员</el-button
          >
        </div>
      </el-form>
    </div>
    <Vcode
      :show="isShow"
      @success="success"
      @close="close"
      @fail="fail"
    ></Vcode>
  </div>
</template>
<script setup>
import { ref, getCurrentInstance, nextTick, onMounted } from 'vue'
import { useStore } from 'vuex'
const store = useStore()
const userList = ref([])
const menus = ref([])
const loginForm = ref({
  role: '',
  username: '',
  password: '',
})
const tableName = ref('')
const loginType = ref(1)
const context = getCurrentInstance()?.appContext.config.globalProperties
//注册
const handleRegister = (tableName) => {
  context?.$router.push(`/${tableName}Register`)
}
const handleLogin = () => {
  if (!loginForm.value.username) {
    context?.$toolUtil.message('请输入用户名', 'error')

    return
  }
  if (!loginForm.value.password) {
    context?.$toolUtil.message('请输入密码', 'error')
    return
  }
  if (userList.value.length > 1) {
    if (!loginForm.value.role) {
      context?.$toolUtil.message('请选择角色', 'error')
      verifySlider.value.reset()
      return
    }
    for (let i = 0; i < menus.value.length; i++) {
      if (menus.value[i].roleName == loginForm.value.role) {
        tableName.value = menus.value[i].tableName
      }
    }
  } else {
    tableName.value = userList.value[0].tableName
    loginForm.value.role = userList.value[0].roleName
  }
  login()
}
const login = () => {
  context
    ?.$http({
      url: `${tableName.value}/login?username=${loginForm.value.username}&password=${loginForm.value.password}`,
      method: 'post',
    })
    .then(
      (res) => {
        context?.$toolUtil.storageSet('Token', res.data.token)
        context?.$toolUtil.storageSet('role', loginForm.value.role)
        context?.$toolUtil.storageSet('sessionTable', tableName.value)
        context?.$toolUtil.storageSet('adminName', loginForm.value.username)
        store.dispatch('user/getSession') //vuex中获取用户信息并保存
        context?.$router.push('/')
      },
      (err) => {}
    )
}
//获取菜单
const getMenu = () => {
  let params = {
    page: 1,
    limit: 1,
    sort: 'id',
  }

  context
    ?.$http({
      url: 'menu/list',
      method: 'get',
      params: params,
    })
    .then((res) => {
      menus.value = JSON.parse(res.data.data.list[0].menujson)
      for (let i = 0; i < menus.value.length; i++) {
        if (menus.value[i].hasBackLogin == '是') {
          userList.value.push(menus.value[i])
        }
      }
      loginForm.value.role = userList.value[0].roleName
      context?.$toolUtil.storageSet('menus', JSON.stringify(menus.value))
    })
}
//初始化
const init = () => {
  getMenu()
}
onMounted(() => {
  init()
})
</script>

<style lang="scss" scoped>
.login_view {
  background-image: url('http://clfile.zggen.cn/20241105/2817102354df427db868c95070d57633.webp');
  // 表单盒子
  .login_form {
  }
  .title_view {
  }
  // item盒子
  .list_item {
    // label
    .list_label {
    }
    // 输入框
    .list_inp {
    }
  }
  // 用户类型样式
  .list_type {
    // 未选中样式
    :deep(.el-radio) {
      // 单选框
      .el-radio__inner {
      }
      // 提示文字
      .el-radio__label {
      }
    }
    // 选中样式
    :deep(.is-checked) {
      // 单选框
      .el-radio__inner {
      }
      // 提示文字
      .el-radio__label {
      }
    }
  }
  // 按钮盒子
  .btn_view {
    // 登录
    .login {
    }
    // 注册
    .register {
    }
  }
}
</style>
<style>
.login_view {
  min-height: 100vh;
  position: relative;
  display: flex;
  flex-direction: column;
  align-items: center;
  background-position: center center;
  background-size: 100% 140% !important;
  background-repeat: no-repeat;
  background-attachment: initial;
  background-origin: initial;
  background-clip: initial;
  background-color: initial;
  justify-content: flex-end;
  background-color: #fff;
}

/*表单盒子*/
.login_view .login_form {
  width: 500px;
  margin: 0 auto;
  padding: 30px 30px 20px 30px;
  background: none;
  font-size: 16px;
  border-radius: 10px;
  transform: scale(1);
  -webkit-transform: scale(1);
  -ms-transform: scale(1);
  z-index: 5;
}

/*标题*/
.login_view .login_form .title_view {
  width: 100%;
  float: left;
  line-height: 46px;
  font-size: 24px;
  font-weight: 600;
  letter-spacing: 2px;
  color: #333333;
  position: relative;
  margin-bottom: 20px;
  text-align: center;
}

/*list_item*/
.login_view .login_form .list_item {
  display: flex;
  align-items: center;
  width: 100%;
  justify-content: flex-start;
  margin: 10px auto;
}
.login_view .login_form .list_item .list_label {
  margin-right: 10px;
  font-size: 16px;
  white-space: nowrap;
}
.login_view .login_form .list_item .list_label i {
  font-size: 24px;
  color: #999;
}
.login_view .login_form .list_item .list_inp {
  width: 100%;
  border: none;
  border: 1px solid #ddd;
  height: 40px;
  line-height: 40px;
  font-size: inherit;
  padding: 0 10px;
  border-radius: 8px;
}
.login_view .login_form .list_item .el-select {
}

/*用户类型*/
.login_view .login_form .list_type {
  display: flex;
  align-items: center;
  width: 100%;
  justify-content: center;
  padding: 10px 0px;
  margin-bottom: 10px;
}
.login_view .login_form .list_type .el-radio {
}
.login_view .login_form .list_type .el-radio .el-radio__label {
  color: #666;
  font-size: 16px;
}
.login_view .login_form .list_type .el-radio.is-checked {
}
.login_view .login_form .list_type .el-radio.is-checked .el-radio__label {
  color: var(--theme);
  font-size: 16px;
}
.login_view .login_form .list_type .el-radio__input {
}
.login_view .login_form .list_type .el-radio__input.is-checked {
}
.login_view .login_form .list_type .el-radio__input .el-radio__inner {
  background: rgb(255, 255, 255);
  border: 1px solid rgb(220, 223, 230);
}
.login_view
  .login_form
  .list_type
  .el-radio__input.is-checked
  .el-radio__inner {
  background-color: var(--theme);
  border-color: var(--theme);
}

/*记住密码*/
.login_view .login_form .remember_view {
  margin-bottom: 20px;
}
.login_view .login_form .remember_view .el-checkbox {
  width: 20%;
  margin: 0px;
  display: flex;
  justify-content: center;
  align-items: center;
}
.login_view .login_form .remember_view .el-checkbox .el-checkbox__label {
  background: rgb(255, 255, 255);
}
.login_view .login_form .remember_view .el-checkbox .el-checkbox__inner {
  color: rgb(153, 153, 153);
}
.login_view
  .login_form
  .remember_view
  .el-checkbox.is-checked
  .el-checkbox__label {
  color: var(--theme);
  font-size: 15px;
}
.login_view
  .login_form
  .remember_view
  .el-checkbox.is-checked
  .el-checkbox__inner {
  background: var(--theme);
  border-color: var(--theme);
  font-size: 16px;
}

/* 按钮 */
.login_view .login_form .btn_view {
  text-align: center;
  margin-top: 50px;
  display: flex;
  flex-wrap: wrap;
  column-gap: 16px;
  position: relative;
}
.login_view .login_form .btn_view .login {
  width: 100%;
  height: 50px;
  line-height: 46px;
  background: #fff;
  border: 0px solid #ccc;
  font-weight: 600;
  font-size: 20px;
  color: #fff;
  margin-bottom: 20px;
  padding: 0;
  background: linear-gradient(133deg, #ffa66a 0%, #ffc965 100%);
}
.login_view .login_form .btn_view .register {
  background: #ffd9c8;
  border: 0px solid #ccc;
  font-size: 16px;
  color: #ffa66a;
  padding: 8px;
  min-width: 30%;
  margin: 0;
  flex: 1;
}
.login_view .login_form .btn_view .forget {
  background: #fff;
  border: 1px solid #ccc;
  font-size: 16px;
  color: #666;
  margin: 0;
  position: absolute;
  top: -44px;
  width: 100%;
  border: none;
  height: 16px;
}

.login_view .login_form .face {
  width: 100%;
  height: 30px;
  line-height: 26px;
  background: #fff;
  border: 0px solid #ccc;
  font-weight: 400;
  font-size: 18px;
  color: #999;
  margin-bottom: 20px;
  text-align: center;
  margin-top: 20px;
  padding: 0;
  color: var(--theme);
}
</style>
