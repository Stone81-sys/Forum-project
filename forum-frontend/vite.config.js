import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

// 前端单独一个进程：npm run dev 起在 5173
// 浏览器里请求 /api/... → 被这里的 proxy 转发到 Forum-project 后端（58080）
// 后端路径没有 /api 前缀，所以 rewrite 去掉 /api：
//   /api/test/hello → http://127.0.0.1:58080/test/hello
export default defineConfig({
  plugins: [vue()],
  server: {
    port: 5173,
    proxy: {
      '/api': {
        target: 'http://127.0.0.1:58080',
        changeOrigin: true,
        rewrite: (p) => p.replace(/^\/api/, '')
      }
    }
  }
})
