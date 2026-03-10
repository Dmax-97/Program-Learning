<template>
  <div class="home">
    <h1>Benvenuto su JavaLearn 👋</h1>
    <p>Una piattaforma semplice per imparare concetti di programmazione.</p>

    <div class="card" style="margin-top: 32px;">
      <h2>Inizia subito</h2>
      <p style="margin-bottom: 16px;">Inserisci il tuo nome per tracciare i tuoi progressi.</p>
      <div v-if="!username">
        <input v-model="name" placeholder="Il tuo nome..." class="input" @keyup.enter="login" />
        <button class="btn" @click="login" style="margin-left: 8px;">Accedi →</button>
      </div>
      <div v-else>
        <p>Ciao <strong>{{ username }}</strong>! 🎉</p>
        <router-link to="/courses" class="btn" style="margin-top: 12px; display: inline-block;">
          Vai ai Corsi →
        </router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, inject } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const username = inject('username')
const name = ref('')

function login() {
  if (!name.value.trim()) return
  username.value = name.value.trim()
  localStorage.setItem('username', username.value)
  router.push('/courses')
}
</script>

<style scoped>
.home { text-align: center; padding-top: 40px; }
.home h1 { font-size: 2rem; }
.home p { margin-top: 8px; }
.input {
  padding: 10px 14px;
  border: 1px solid #ddd;
  border-radius: 8px;
  font-size: 14px;
  width: 220px;
}
</style>
