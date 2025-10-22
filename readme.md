# TodoList 待办事项管理系统

## 项目信息
**2025年软件工程课程小组作业**  
**小组成员**：2307 陈华宇、2305 吴冕、2305 丁思源

## 技术栈
- **后端**：Spring Boot 2.7.0 + MySQL + JPA
- **前端**：Vue 3 + Element Plus + Pinia + Vue Router
- **构建工具**：Maven + Vite

## 核心功能
1. **待办事项管理** - 创建、编辑、删除、完成待办，优先级设置
2. **专注时间管理** - 番茄钟计时、专注会话记录、统计分析
3. **纪念日管理** - 日历展示、倒计时提醒、循环纪念日
4. **数据仪表盘** - 统计概览、快速操作、数据可视化

## 快速启动

### 后端启动
```bash
cd d:\spring_projects\todolist\todolist
mvn spring-boot:run
```
后端运行于 `http://localhost:8080`

### 前端启动
```bash
cd d:\spring_projects\todolist\todolist\todolist-vue
npm install
npm run dev
```
前端运行于 `http://localhost:5173`

### 数据库配置
创建数据库 `todolist_db`，配置详见 `src/main/resources/application.properties`

## API文档
- [用户模块](API_TEST_USER.md)
- [待办事项](API_TEST_TODOITEM.md)
- [专注时间](API_TEST_FOCUSSESSION.md)
- [纪念日](API_TEST_ANNIVERSARY.md)
- [快速测试指南](QUICK_TEST_GUIDE.md)

