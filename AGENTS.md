# AGENTS.md — Food-Client 安卓客户端协作规范

本文件供 AI 编码助手与开发者共同遵守。修改代码前请先阅读本文件。

## 项目概览

- **项目**：美食菜谱社区 Android 原生客户端（与 Food-Server 后端配套）
- **技术栈**：AGP 7.3.1 + Java 8 + Gradle，compileSdk 33 / minSdk 21 / targetSdk 30
- **包名**：`com.wzr.food`
- **单 module**：`:app`，已开启 ViewBinding
- **核心依赖**：Retrofit 2.9 + Gson + RxJava2/RxAndroid + OkHttp + PersistentCookieJar；Jetpack Navigation/ViewModel/LiveData；Material、ViewPager2、Glide、Banner、Lottie、PictureSelector

## 目录结构

```
app/src/main/java/com/wzr/food/
├── ui/activity/      14 个页面（启动/引导/登录/主页/创建菜谱/资料/消息/设置等）
├── ui/fragment/      24 个（首页/广场/我的/推荐/排行榜/直播/关注/评论/搜索等）
├── ui/adapter/       17 个（食谱/评论/食材/步骤/直播/关注列表等）
├── ui/base + custom  BaseActivity/BaseFragment、LottieDialog、SingleLiveEvent
├── logic/network/    Retrofit Service 接口、Request 静态工厂、ServiceCreator（OkHttp 配置）
├── logic/model/      响应 Bean，与后端 pojo 对应
├── logic/dao/        MessageDao（SharedPreferences 保存登录态）
└── repository/       Repository 门面，供 ViewModel 调用
app/src/main/res/     布局、drawable、values
```

## 构建与运行命令

```bash
./gradlew assembleDebug      # 构建 Debug APK
./gradlew clean              # 清理
./gradlew test               # 单元测试
```

## 关键实现要点

- **登录态**：`PersistentCookieJar` 自动持久化后端下发的 ticket Cookie，配合 `MessageDao` 的 `LoginBean` 判断登录状态——与后端 Cookie + Redis 鉴权闭环
- **网络层**：`ServiceCreator` 的 `BASE_URL` 指向后端服务；`Request` 静态工厂提供 28 个 Service
- **搜索**：客户端 `SearchService` 调用 `post/search/{title}`（MySQL 模糊查询），后端 ES 全文搜索接口未接入
- **BASE_URL 硬编码**：当前为局域网 IP，真机调试需同网段；换网络环境时需注意

## Git 规范（强制，禁止混乱）

- **分支**：只保留 `main` 分支，禁止创建或使用 `master`
- **remote**：只保留两个，名称固定：
  - `gitee` → `https://gitee.com/Wallfacer-Wan/Food-Client.git`
  - `github` → `https://github.com/Wallfacer-Wan/Food-Client.git`
- **推送**：双平台同步推送
  ```bash
  git push gitee main
  git push github main
  ```
- **GitHub 推送注意**：本机代理会拦截 github.com（CONNECT 502），推送需直连：
  ```bash
  https_proxy= HTTPS_PROXY= http_proxy= HTTP_PROXY= git -c http.proxy= push github main
  ```
- 提交信息使用中文，格式 `类型: 简述`（如 `feat: 新增菜谱详情页`、`fix: 修复启动崩溃`）

## 安全与代码规范（强制）

- **禁止提交明文密钥**（如 API Key、Token、密码）；敏感值用 BuildConfig 或环境变量注入
- 不要提交 `local.properties`（含本地 SDK 路径），保持其在 `.gitignore` 中
- 修改网络接口后同步检查 `logic/network/` 下对应 Service 与 `logic/model/` 的 Bean 是否匹配
- 不得引入会导致编译失败的残缺代码（历史教训：`FoodApplication.java` 曾残留 `private void doTHing` 导致编译中断）

## 协作约定

- 新增页面后同步更新 `AndroidManifest.xml` 与导航图
- 提交前确认 `./gradlew assembleDebug` 编译通过、工作区干净
- 与后端字段变更保持同步，Bean 字段名需与服务端响应一致
