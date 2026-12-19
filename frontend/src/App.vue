<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { backendLaeuft, ladeWebseiten, legeWebseiteAn, type WebseiteAnfrage, type Validierungsfehler, type Webseite } from './api/webseiten'

const webseiten = ref<Webseite[]>([])
const name = ref('')
const url = ref('')
const empfaenger = ref('')
const pruefrhythmus = ref<WebseiteAnfrage['pruefrhythmus']>('WOECHENTLICH')
const benachrichtigung = ref<WebseiteAnfrage['benachrichtigung']>('NUR_BEI_PROBLEMEN')
const fehler = ref<Record<string, string>>({})
const verbunden = ref<boolean | null>(null)
const meldung = ref('')

async function aktualisieren() {
  verbunden.value = await backendLaeuft()
  if (verbunden.value) webseiten.value = await ladeWebseiten()
}

async function anlegen() {
  fehler.value = {}
  meldung.value = ''
  try {
    await legeWebseiteAn({
      name: name.value.trim(), url: url.value.trim(), empfaenger: empfaenger.value.trim(),
      pruefrhythmus: pruefrhythmus.value, benachrichtigung: benachrichtigung.value,
    })
    meldung.value = `„${name.value}“ wurde angelegt.`
    name.value = ''
    url.value = ''
    await aktualisieren()
  } catch (e) {
    if ((e as Validierungsfehler).fehler) fehler.value = (e as Validierungsfehler).fehler
    else meldung.value = 'Das Backend ist nicht erreichbar.'
  }
}

onMounted(aktualisieren)
</script>

<template>
  <header>
    <span class="glut" aria-hidden="true"></span>
    <h1>Feuerprobe</h1>
    <span class="status" :class="{ an: verbunden, aus: verbunden === false }">
      {{ verbunden === null ? 'Verbinde …' : verbunden ? 'Backend verbunden' : 'Backend nicht erreichbar' }}
    </span>
  </header>

  <main>
    <section class="karte">
      <h2>Webseite hinzufügen</h2>
      <form @submit.prevent="anlegen" novalidate>
        <label>
          Name
          <input v-model="name" placeholder="z. B. Testseite problematisch" />
          <small v-if="fehler.name" class="fehler">{{ fehler.name }}</small>
        </label>
        <label>
          Adresse
          <input v-model="url" placeholder="http://localhost:8081/problematisch/" />
          <small v-if="fehler.url" class="fehler">{{ fehler.url }}</small>
        </label>
        <label>
          Report an
          <input v-model="empfaenger" type="email" placeholder="name@example.org" />
          <small v-if="fehler.empfaenger" class="fehler">{{ fehler.empfaenger }}</small>
        </label>
        <label>
          Prüfrhythmus
          <select v-model="pruefrhythmus">
            <option value="TAEGLICH">Täglich</option>
            <option value="WOECHENTLICH">Wöchentlich</option>
            <option value="MONATLICH">Monatlich</option>
          </select>
        </label>
        <label>
          Report versenden
          <select v-model="benachrichtigung">
            <option value="NUR_BEI_PROBLEMEN">Nur bei Problemen</option>
            <option value="IMMER">Nach jeder Prüfung</option>
          </select>
        </label>
        <small>Prüfplan und Versand werden vorerst nur gespeichert.</small>
        <button type="submit">Hinzufügen</button>
        <p v-if="meldung" class="meldung">{{ meldung }}</p>
      </form>
    </section>

    <section class="karte">
      <h2>Meine Webseiten</h2>
      <p v-if="webseiten.length === 0" class="leer">Noch keine Webseiten angelegt.</p>
      <ul v-else>
        <li v-for="w in webseiten" :key="w.id">
          <div>
            <strong>{{ w.name }}</strong>
            <span class="url">{{ w.url }}</span>
            <span v-if="w.empfaenger" class="url">{{ w.empfaenger }} ·
              {{ { TAEGLICH: 'Täglich', WOECHENTLICH: 'Wöchentlich', MONATLICH: 'Monatlich' }[w.pruefrhythmus] }} ·
              {{ w.benachrichtigung === 'IMMER' ? 'Immer' : 'Nur bei Problemen' }}
            </span>
          </div>
          <button disabled title="Kommt im nächsten Schritt">Jetzt prüfen</button>
        </li>
      </ul>
    </section>
  </main>
</template>
