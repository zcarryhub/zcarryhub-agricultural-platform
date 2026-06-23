<template>
  <div>
    <h2>数据统计</h2>
    <el-card style="margin-top: 20px;">
      <div style="line-height: 2; font-size: 14px;">
        <p><strong>热门品种排行：</strong>{{ varietyRankStr }}</p>
        <p><strong>供需匹配趋势：</strong>近30天匹配成功率 {{ statistics.matchRate }}</p>
        <p><strong>地区供需分布：</strong>{{ regionStr }}</p>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { adminStatistics } from '../../api'

const statistics = ref({ varietyRank: [], matchRate: '0%', regionDistribution: [] })

const varietyRankStr = computed(() => {
  if (!statistics.value.varietyRank || statistics.value.varietyRank.length === 0) return '暂无数据'
  return statistics.value.varietyRank.slice(0, 4).map(v => v.name).join('、')
})

const regionStr = computed(() => {
  if (!statistics.value.regionDistribution || statistics.value.regionDistribution.length === 0) return '暂无数据'
  return statistics.value.regionDistribution.join('、') + '为核心产区'
})

onMounted(async () => {
  const res = await adminStatistics()
  statistics.value = res.data
})
</script>