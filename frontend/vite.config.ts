import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

// Anfragen an /api werden im Entwicklungsmodus an das Spring-Boot-Backend weitergeleitet.
export default defineConfig({
  plugins: [vue()],
  server: {
    port: 5173,
    proxy: {
      '/api': 'http://localhost:8080',
    },
  },
})
