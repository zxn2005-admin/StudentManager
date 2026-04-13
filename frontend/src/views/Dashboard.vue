<template>
  <div class="dashboard">
    <h2 class="page-title">数据概览</h2>
    <el-row :gutter="20">
      <el-col :span="8">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon" style="background-color: #409EFF;">
            <el-icon size="40" color="#fff"><UserFilled /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-title">学生总数</div>
            <div class="stat-value">{{ statistics.studentCount || 0 }}</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon" style="background-color: #67C23A;">
            <el-icon size="40" color="#fff"><School /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-title">班级数量</div>
            <div class="stat-value">{{ statistics.clazzCount || 0 }}</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon" style="background-color: #E6A23C;">
            <el-icon size="40" color="#fff"><Reading /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-title">课程数量</div>
            <div class="stat-value">{{ statistics.courseCount || 0 }}</div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="12">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>系统公告</span>
            </div>
          </template>
          <div class="notice-list">
            <div class="notice-item">
              <el-icon><Bell /></el-icon>
              <span>欢迎使用学生管理系统</span>
              <span class="notice-time">2024-01-01</span>
            </div>
            <div class="notice-item">
              <el-icon><Bell /></el-icon>
              <span>请及时更新学生信息</span>
              <span class="notice-time">2024-01-02</span>
            </div>
            <div class="notice-item">
              <el-icon><Bell /></el-icon>
              <span>新学期选课即将开始</span>
              <span class="notice-time">2024-01-03</span>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>快捷入口</span>
            </div>
          </template>
          <div class="quick-links">
            <el-button type="primary" @click="$router.push('/student')">
              <el-icon><UserFilled /></el-icon>
              学生管理
            </el-button>
            <el-button type="success" @click="$router.push('/clazz')">
              <el-icon><School /></el-icon>
              班级管理
            </el-button>
            <el-button type="warning" @click="$router.push('/course')">
              <el-icon><Reading /></el-icon>
              课程管理
            </el-button>
            <el-button type="info" @click="$router.push('/student-course')">
              <el-icon><Collection /></el-icon>
              选课管理
            </el-button>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { UserFilled, School, Reading, Collection, Bell } from '@element-plus/icons-vue'
import { getStatistics } from '../api/statistics'

const statistics = ref({})

const fetchStatistics = async () => {
  try {
    const res = await getStatistics()
    statistics.value = res.data
  } catch (error) {
    console.error(error)
  }
}

onMounted(() => {
  fetchStatistics()
})
</script>

<style scoped>
.dashboard {
  padding: 20px;
}

.page-title {
  margin-bottom: 20px;
  color: #303133;
  font-size: 20px;
}

.stat-card {
  display: flex;
  align-items: center;
  padding: 20px;
}

.stat-icon {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 20px;
}

.stat-info {
  flex: 1;
}

.stat-title {
  font-size: 14px;
  color: #909399;
  margin-bottom: 8px;
}

.stat-value {
  font-size: 32px;
  font-weight: bold;
  color: #303133;
}

.card-header {
  font-weight: bold;
}

.notice-list {
  .notice-item {
    display: flex;
    align-items: center;
    padding: 12px 0;
    border-bottom: 1px solid #EBEEF5;
    
    &:last-child {
      border-bottom: none;
    }
    
    .el-icon {
      margin-right: 10px;
      color: #409EFF;
    }
    
    span {
      flex: 1;
    }
    
    .notice-time {
      color: #909399;
      font-size: 12px;
    }
  }
}

.quick-links {
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
  
  .el-button {
    display: flex;
    align-items: center;
    gap: 5px;
  }
}
</style>
