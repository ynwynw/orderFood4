const config = {
  get() {
    return {
      url:
        process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
      name: process.env.VUE_APP_BASE_API,
      menuList: [
        {
          name: '菜品信息管理',
          icon: '',
          child: [
            {
              name: '菜品信息',
              url: '/index/caipinxinxiList',
            },
          ],
        },
        {
          name: '餐桌信息管理',
          icon: '',
          child: [
            {
              name: '餐桌信息',
              url: '/index/canzhuoxinxiList',
            },
          ],
        },
        {
          name: '新闻资讯管理',
          icon: '',
          child: [
            {
              name: '菜品资讯',
              url: '/index/newsList',
            },
          ],
        },
        {
          name: '留言板管理',
          icon: '',
          child: [
            {
              name: '留言板',
              url: '/index/messagesList',
            },
          ],
        },
      ],
    }
  },
  getProjectName() {
    return {
      projectName: '在线订餐系统',
    }
  },
}
export default config
