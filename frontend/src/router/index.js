import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue'),
    meta: { public: true }
  },
  {
    path: '/',
    name: 'Layout',
    component: () => import('../views/Layout.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: '/dashboard',
        name: 'Dashboard',
        component: () => import('../views/Dashboard.vue'),
        meta: { title: '首页', icon: 'HomeFilled' }
      },
      {
        path: '/student',
        name: 'Student',
        component: () => import('../views/Student.vue'),
        meta: { title: '学生管理', icon: 'UserFilled' }
      },
      {
        path: '/clazz',
        name: 'Clazz',
        component: () => import('../views/Clazz.vue'),
        meta: { title: '班级管理', icon: 'School' }
      },
      {
        path: '/course',
        name: 'Course',
        component: () => import('../views/Course.vue'),
        meta: { title: '课程管理', icon: 'Reading' }
      },
      {
        path: '/student-course',
        name: 'StudentCourse',
        component: () => import('../views/StudentCourse.vue'),
        meta: { title: '选课管理', icon: 'Collection' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  if (!to.meta.public && !token) {
    next('/login')
  } else if (to.path === '/login' && token) {
    next('/')
  } else {
    next()
  }
})

export default router
