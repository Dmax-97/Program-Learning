<template>
  <div>
    <nav>
      <span class="logo">📚 JavaLearn</span>
      <div class="nav-links">
        <router-link to="/courses">Corsi</router-link>
        <span class="user" v-if="username">👤 {{ username }}</span>
        <button v-if="!username" @click="askUsername">Accedi</button>
        <button v-else @click="logout">Esci</button>
      </div>
    </nav>
    <main>
      <router-view />
    </main>
  </div>
</template>

<script setup>
import { ref, provide } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const username = ref(localStorage.getItem('username') || '')

function askUsername() {
  const name = prompt('Inserisci il tuo nome:')
  if (name?.trim()) {
    username.value = name.trim()
    localStorage.setItem('username', username.value)
    router.push('/courses')
  }
}

function logout() {
  username.value = ''
  localStorage.removeItem('username')
  router.push('/')
}

// rende username disponibile a tutti i componenti figli
provide('username', username)
</script>

<style>
* { box-sizing: border-box; margin: 0; padding: 0; }
body { font-family: 'Inter', sans-serif; background: #f5f5f5; color: #222; }

nav {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 32px;
  height: 56px;
  background: #1a1a2e;
  color: white;
}
.logo { font-weight: 700; font-size: 1.1rem; }
.nav-links { display: flex; align-items: center; gap: 16px; }
.nav-links a { color: #aaa; text-decoration: none; font-size: 14px; }
.nav-links a:hover, .nav-links a.router-link-active { color: white; }
.user { font-size: 14px; color: #ccc; }
nav button {
  padding: 6px 14px;
  background: #e94560;
  color: white;
  border: none;
  border-radius: 6px;
  cursor: pointer;
  font-size: 13px;
}

main { max-width: 900px; margin: 32px auto; padding: 0 24px; }

h1 { font-size: 1.6rem; margin-bottom: 8px; }
h2 { font-size: 1.2rem; margin-bottom: 16px; color: #444; }
p { color: #555; line-height: 1.6; }

.card {
  background: white;
  border-radius: 10px;
  padding: 24px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.07);
  margin-bottom: 16px;
}

.btn {
  display: inline-block;
  padding: 10px 20px;
  background: #1a1a2e;
  color: white;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  font-size: 14px;
  text-decoration: none;
}
.btn:hover { background: #e94560; }
.btn-outline {
  background: transparent;
  color: #1a1a2e;
  border: 2px solid #1a1a2e;
}
.btn-outline:hover { background: #1a1a2e; color: white; }

.progress-bar {
  height: 8px;
  background: #eee;
  border-radius: 4px;
  overflow: hidden;
  margin: 8px 0;
}
.progress-fill {
  height: 100%;
  background: #4caf78;
  border-radius: 4px;
  transition: width 0.4s;
}

.badge {
  display: inline-block;
  padding: 2px 10px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 600;
}
.badge-green { background: #e8f5e9; color: #2e7d32; }
.badge-orange { background: #fff3e0; color: #e65100; }
.badge-red { background: #fce4ec; color: #c62828; }
</style>
