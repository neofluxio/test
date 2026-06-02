<script setup>
import { ref, onMounted, computed } from 'vue'

const visitors = ref([])

// 총 방문수 계산 (computed 속성 활용)
const totalCount = computed(() => {
  return visitors.value.reduce((sum, item) => sum + item.count, 0)
})

// 실시간 통계 조회 API 연동
async function fetchStats() {
  try {
    const response = await fetch('/api/visitor/stats')
    if (!response.ok) throw new Error('API 호출 실패')
    visitors.value = await response.json()
  } catch (error) {
    console.error('Error fetching visitor stats:', error)
    // 데이터 로딩 에러 시 빈 배열로 리턴하여 대체
    visitors.value = []
  }
}

onMounted(() => {
  fetchStats()
  
  // 5초마다 실시간 자동 갱신
  setInterval(fetchStats, 5000)
})
</script>

<template>
  <div class="ambient-light"></div>
  <div class="ambient-light-2"></div>

  <div class="container">
    <header>
      <h1>NexBrain Dev Dashboard</h1>
      <p class="subtitle">Web & WAS가 분리된 구조에서 REST API 비동기 데이터를 출력하는 대시보드입니다.</p>
    </header>

    <div class="stats-grid">
      <div class="card">
        <div class="card-title">오늘 누적 총 방문수</div>
        <div class="card-value">{{ totalCount.toLocaleString() }}</div>
      </div>
      <div class="card">
        <div class="card-title">연결 및 연동 상태</div>
        <div class="card-value" style="font-size: 1.5rem; color: var(--success); height: 58px;">
          <span class="badge-live">WAS CONNECTED</span>
        </div>
      </div>
    </div>

    <div class="table-container">
      <div class="table-title">페이지별 실시간 뷰 카운트 현황</div>
      <table>
        <thead>
          <tr>
            <th style="width: 70%;">페이지 경로 (Page Path)</th>
            <th style="width: 30%; text-align: right;">조회수 (Views)</th>
          </tr>
        </thead>
        <tbody>
          <!-- 조회할 통계 정보가 없을 때 -->
          <tr v-if="visitors.length === 0">
            <td colspan="2" style="text-align: center; color: var(--text-secondary); padding: 30px;">
              오늘 방문한 페이지 정보가 없거나 WAS 연결에 실패했습니다.
            </td>
          </tr>
          <!-- 통계 정보 루프 렌더링 -->
          <tr v-for="item in visitors" :key="item.pagePath">
            <td class="path-column">{{ item.pagePath }}</td>
            <td style="text-align: right; font-weight: 700; color: #38bdf8;">
              {{ item.count.toLocaleString() }}
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <button class="btn-refresh" @click="fetchStats">
      <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round">
        <path d="M21.5 2v6h-6M21.34 15.57a10 10 0 1 1-.57-8.38l5.67-5.67"/>
      </svg>
      새로고침
    </button>

    <footer>
      &copy; 2026 NexBrain Dev Environment. Frontend-Backend Separated Architecture (Vue 3 + Vite SPA)
    </footer>
  </div>
</template>
