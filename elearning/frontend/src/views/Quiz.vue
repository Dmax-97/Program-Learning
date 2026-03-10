<template>
  <div>
    <router-link :to="`/courses/${route.params.id}`" style="color:#888; font-size:14px;">
      ← Torna al corso
    </router-link>

    <!-- Risultato finale -->
    <div v-if="risultato" class="card" style="margin-top: 16px; text-align:center;">
      <div style="font-size: 3rem;">{{ risultato.superato ? '🏆' : '📖' }}</div>
      <h1 style="margin-top: 12px;">{{ risultato.superato ? 'Superato!' : 'Riprova!' }}</h1>
      <p style="margin-top: 8px; font-size: 1.4rem; font-weight: 700;">
        {{ risultato.punteggio }}%
      </p>
      <p style="color: #888; margin-top: 4px;">
        {{ risultato.corrette }} risposte corrette su {{ risultato.totale }}
      </p>
      <div style="margin-top: 24px; display:flex; gap:12px; justify-content:center;">
        <button class="btn btn-outline" @click="ricomincia">Riprova</button>
        <router-link :to="`/courses/${route.params.id}`" class="btn">Torna al corso</router-link>
      </div>
    </div>

    <!-- Quiz -->
    <div v-else-if="domande.length">
      <div class="card" style="margin-top: 16px;">
        <h1>Quiz del Corso</h1>
        <p style="margin-top:6px;">Rispondi a tutte le domande e poi consegna.</p>
      </div>

      <div v-for="(d, i) in domande" :key="d.id" class="card">
        <p style="font-size:12px; color:#888;">Domanda {{ i + 1 }}</p>
        <h2 style="margin: 8px 0 16px;">{{ d.question }}</h2>

        <div v-for="opt in ['A','B','C','D']" :key="opt"
             :class="['opzione', { selezionata: risposte[d.id] === opt }]"
             @click="risposte[d.id] = opt">
          <span class="opt-key">{{ opt }}</span>
          <span>{{ d['option' + opt] }}</span>
        </div>
      </div>

      <div style="text-align:right; margin-top: 8px;">
        <p style="font-size: 13px; color:#888; margin-bottom: 8px;">
          {{ Object.keys(risposte).length }} / {{ domande.length }} risposte date
        </p>
        <button class="btn"
                @click="consegna"
                :disabled="Object.keys(risposte).length < domande.length">
          Consegna Quiz ✓
        </button>
      </div>
    </div>

    <div v-else>Caricamento...</div>
  </div>
</template>

<script setup>
import { ref, onMounted, inject } from 'vue'
import { useRoute } from 'vue-router'
import axios from 'axios'

const route = useRoute()
const username = inject('username')

const domande = ref([])
const risposte = ref({})
const risultato = ref(null)

onMounted(async () => {
  const res = await axios.get(`/api/courses/${route.params.id}/quiz`)
  domande.value = res.data
})

async function consegna() {
  const user = username.value || 'anonimo'
  const res = await axios.post(
    `/api/courses/${route.params.id}/quiz/submit?username=${user}`,
    risposte.value
  )
  risultato.value = res.data
}

function ricomincia() {
  risultato.value = null
  risposte.value = {}
}
</script>

<style scoped>
.opzione {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 16px;
  border: 1px solid #eee;
  border-radius: 8px;
  margin-bottom: 8px;
  cursor: pointer;
  transition: all 0.15s;
}
.opzione:hover { border-color: #1a1a2e; background: #f8f8ff; }
.opzione.selezionata { border-color: #1a1a2e; background: #e8eaf6; }
.opt-key {
  width: 28px; height: 28px;
  border-radius: 50%;
  background: #eee;
  display: flex; align-items: center; justify-content: center;
  font-weight: 700; font-size: 13px;
  flex-shrink: 0;
}
.selezionata .opt-key { background: #1a1a2e; color: white; }
</style>
