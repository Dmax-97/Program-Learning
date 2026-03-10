<template>
  <div v-if="lesson">
    <router-link :to="`/courses/${route.params.id}`" style="color:#888; font-size:14px;">
      ← Torna al corso
    </router-link>

    <div class="card" style="margin-top: 16px;">
      <p style="font-size:12px; color:#888; margin-bottom:6px;">Lezione {{ lesson.orderIndex }}</p>
      <h1>{{ lesson.title }}</h1>
      <p style="margin-top: 16px; font-size: 15px; line-height: 1.8;">{{ lesson.content }}</p>

      <div style="margin-top: 28px; padding-top: 20px; border-top: 1px solid #eee;">
        <div v-if="!completata">
          <button class="btn" @click="completa" :disabled="!username">
            ✓ Segna come completata
          </button>
          <p v-if="!username" style="font-size:12px; color:#888; margin-top:8px;">
            Accedi per tracciare i progressi
          </p>
        </div>
        <div v-else style="color: #4caf78; font-weight: 600;">
          ✓ Lezione completata!
          <router-link :to="`/courses/${route.params.id}`" class="btn btn-outline" style="margin-left: 12px;">
            Torna al corso
          </router-link>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, inject } from 'vue'
import { useRoute } from 'vue-router'
import axios from 'axios'

const route = useRoute()
const username = inject('username')

const lesson = ref(null)
const completata = ref(false)

onMounted(async () => {
  const res = await axios.get(`/api/lessons/${route.params.lid}`)
  lesson.value = res.data

  if (username.value) {
    const all = await axios.get(`/api/progress/all?username=${username.value}`)
    completata.value = all.data.some(p => p.lessonId == route.params.lid)
  }
})

async function completa() {
  await axios.post(`/api/progress?username=${username.value}&lessonId=${route.params.lid}&courseId=${route.params.id}`)
  completata.value = true
}
</script>
