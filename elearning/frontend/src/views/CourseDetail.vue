<template>
  <div v-if="course">
    <router-link to="/courses" style="color: #888; font-size: 14px;">← Torna ai corsi</router-link>

    <div class="card" style="margin-top: 16px;">
      <div style="display:flex; justify-content:space-between; align-items:flex-start">
        <div>
          <h1>{{ course.title }}</h1>
          <p style="margin-top: 6px;">{{ course.description }}</p>
        </div>
        <span :class="['badge', badgeClass(course.level)]">{{ course.level }}</span>
      </div>

      <!-- Progresso -->
      <div style="margin-top: 20px;" v-if="username">
        <div style="display:flex; justify-content:space-between; font-size:13px; color:#888">
          <span>Progresso</span>
          <span>{{ prog.completate }}/{{ prog.totale }} lezioni — {{ prog.percentuale }}%</span>
        </div>
        <div class="progress-bar">
          <div class="progress-fill" :style="{ width: prog.percentuale + '%' }"></div>
        </div>
      </div>
    </div>

    <!-- Lezioni -->
    <h2 style="margin-bottom: 12px;">📖 Lezioni</h2>
    <div v-for="lesson in lessons" :key="lesson.id"
         class="card lesson-row"
         @click="router.push(`/courses/${course.id}/lessons/${lesson.id}`)">
      <div class="lesson-num">{{ lesson.orderIndex }}</div>
      <div>
        <strong>{{ lesson.title }}</strong>
        <p style="font-size:13px; margin-top:2px;">{{ lesson.content.substring(0, 80) }}...</p>
      </div>
      <span v-if="isCompleted(lesson.id)" style="color:#4caf78; font-weight:600; margin-left:auto;">✓</span>
    </div>

    <!-- Quiz -->
    <div style="margin-top: 24px;">
      <h2 style="margin-bottom: 12px;">🧠 Quiz</h2>
      <div class="card" style="display:flex; align-items:center; justify-content:space-between;">
        <div>
          <strong>Quiz del corso</strong>
          <p style="font-size:13px; margin-top:4px;">Metti alla prova le tue conoscenze</p>
        </div>
        <router-link :to="`/courses/${course.id}/quiz`" class="btn">Inizia Quiz</router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, inject } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import axios from 'axios'

const route = useRoute()
const router = useRouter()
const username = inject('username')

const course = ref(null)
const lessons = ref([])
const prog = ref({ completate: 0, totale: 0, percentuale: 0 })
const completedIds = ref(new Set())

onMounted(async () => {
  const id = route.params.id
  const [courseRes, lessonsRes] = await Promise.all([
    axios.get(`/api/courses/${id}`),
    axios.get(`/api/courses/${id}/lessons`)
  ])
  course.value = courseRes.data
  lessons.value = lessonsRes.data

  if (username.value) {
    const [progRes, allRes] = await Promise.all([
      axios.get(`/api/progress?username=${username.value}&courseId=${id}`),
      axios.get(`/api/progress/all?username=${username.value}`)
    ])
    prog.value = progRes.data
    completedIds.value = new Set(allRes.data.map(p => p.lessonId))
  }
})

function isCompleted(id) { return completedIds.value.has(id) }
function badgeClass(level) {
  if (level === 'Principiante') return 'badge-green'
  if (level === 'Intermedio') return 'badge-orange'
  return 'badge-red'
}
</script>

<style scoped>
.lesson-row {
  display: flex;
  align-items: center;
  gap: 16px;
  cursor: pointer;
  transition: border-color 0.2s;
  border: 1px solid #eee;
}
.lesson-row:hover { border-color: #1a1a2e; }
.lesson-num {
  width: 32px; height: 32px;
  border-radius: 50%;
  background: #f0f0f0;
  display: flex; align-items: center; justify-content: center;
  font-weight: 700; font-size: 13px;
  flex-shrink: 0;
}
</style>
