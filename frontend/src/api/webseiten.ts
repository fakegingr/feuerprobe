// Zugriff auf die REST-Schnittstelle des Backends (/api/sites).

export interface WebseiteAnfrage {
  name: string
  url: string
  empfaenger: string
  pruefrhythmus: 'TAEGLICH' | 'WOECHENTLICH' | 'MONATLICH'
  benachrichtigung: 'IMMER' | 'NUR_BEI_PROBLEMEN'
}

export interface Webseite extends WebseiteAnfrage {
  id: number
  angelegtAm: string
}

export interface Validierungsfehler {
  fehler: Record<string, string>
}

export async function ladeWebseiten(): Promise<Webseite[]> {
  const antwort = await fetch('/api/sites')
  if (!antwort.ok) throw new Error(`Backend antwortet mit ${antwort.status}`)
  return antwort.json()
}

export async function legeWebseiteAn(anfrage: WebseiteAnfrage): Promise<Webseite> {
  const antwort = await fetch('/api/sites', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(anfrage),
  })
  if (antwort.status === 400) {
    const daten = (await antwort.json()) as Validierungsfehler
    throw daten
  }
  if (!antwort.ok) throw new Error(`Backend antwortet mit ${antwort.status}`)
  return antwort.json()
}

export async function backendLaeuft(): Promise<boolean> {
  try {
    const antwort = await fetch('/api/status')
    return antwort.ok
  } catch {
    return false
  }
}
