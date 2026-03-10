import { createApp } from 'vue'
import { createRouter, createWebHistory } from 'vue-router'
import App from './App.vue'
import Home from './views/Home.vue'
import Courses from './views/Courses.vue'
import CourseDetail from './views/CourseDetail.vue'
import Lesson from './views/Lesson.vue'
import Quiz from './views/Quiz.vue'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/',                        component: Home },
    { path: '/courses',                 component: Courses },
    { path: '/courses/:id',             component: CourseDetail },
    { path: '/courses/:id/lessons/:lid', component: Lesson },
    { path: '/courses/:id/quiz',        component: Quiz },
  ]
})

createApp(App).use(router).mount('#app')
