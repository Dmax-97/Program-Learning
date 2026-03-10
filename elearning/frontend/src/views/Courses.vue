<template>
  <div>
    <h1>Corsi disponibili</h1>
    <p style="margin-bottom: 24px;">Scegli un corso per iniziare</p>

    <div v-if="loading">Caricamento...</div>

    <div v-for="course in courses" :key="course.id" class="card course-card">
      <div class="course-top">
        <div>
          <h2>{{ course.title }}</h2>
          <p>{{ course.description }}</p>
        </div>
        <span :class="['badge', badgeClass(course.level)]">{{ course.level }}</span>
      </div>
      <router-link :to="`/courses/${course.id}`" class="btn" style="margin-top: 16px;">
        Vai al corso →
      </router-link>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

const courses = ref([])
const loading = ref(true)

onMounted(async () => {
  const res = await axios.get('/api/courses')
  courses.value = res.data
  loading.value = false
})

function badgeClass(level) {
  if (level === 'Principiante') return 'badge-green'
  if (level === 'Intermedio') return 'badge-orange'
  return 'badge-red'
}
</script>

<style scoped>
.course-top { display: flex; justify-content: space-between; align-items: flex-start; gap: 16px; }
</style>
