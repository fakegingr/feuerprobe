// Zugriff auf die REST-Schnittstelle des Backends (/api/sites).

export interface Webseite {
  id: number
  name: string
  url: string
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

export async function legeWebseiteAn(name: string, url: string): Promise<Webseite> {
  const antwort = await fetch('/api/sites', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ name, url }),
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
