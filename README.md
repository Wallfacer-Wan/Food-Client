# Food-Client — 美食菜谱社区 Android 客户端

与 [Food-Server](../Food-Server) 配套的 Android 原生客户端。提供菜谱浏览、发布、点赞收藏、关注、评论、直播、搜索与个性化推荐等功能。

## 技术栈

| 类别 | 技术 |
|---|---|
| 构建 | AGP 7.3.1、Gradle、Java 8 |
| SDK | compileSdk 33 / minSdk 21 / targetSdk 30 |
| 网络 | Retrofit 2.9 + Gson + RxJava2/RxAndroid + OkHttp + PersistentCookieJar |
| 架构 | Jetpack Navigation、ViewModel、LiveData、Lifecycle |
| UI | Material、ViewPager2、Glide、Banner 轮播、Lottie、PictureSelector、圆形头像、评分条 |
| 其他 | 微信 SDK、LeakCanary、RxPermissions |

项目为单 module（`:app`），包名 `com.wzr.food`，已开启 ViewBinding。

## 快速开始

### 前置条件

- Android Studio（配套 Android SDK 33）
- JDK 8
- 运行中的 Food-Server 后端服务

### 配置后端地址

修改 `app/src/main/java/com/wzr/food/logic/network/creator/ServiceCreator.java` 中的 `BASE_URL`：

```java
private static final String BASE_URL = "http://<后端IP>:8081/food/";
```

当前默认指向局域网地址 `192.168.92.173:8081`，真机调试需保持同一网段。`AndroidManifest.xml` 已配置 `usesCleartextTraffic="true"` 允许 HTTP 明文请求。

### 构建

```bash
./gradlew assembleDebug    # 构建 Debug APK
./gradlew clean            # 清理
./gradlew test             # 单元测试
```

## 功能与页面

**主要 Activity**（`ui/activity/`）：

| 页面 | 说明 |
|---|---|
| Splash / Guide | 启动页与引导页 |
| Login | 登录注册，微信入口 |
| FoodActivity | 主页，承载各功能 Tab |
| CreateCookBookActivity | 创建菜谱（封面、食材、步骤图片） |
| FoodActivity / TypeFoodActivity | 菜谱详情与分类浏览 |
| Profile / EditProfile / OtherProfile | 个人与他人资料 |
| History / Message | 历史记录与消息通知 |
| Settings / About | 设置与关于 |

**主要 Fragment**（`ui/fragment/`）：首页、广场、我的、通知、推荐、排行榜、直播、关注、粉丝、评论、菜谱、搜索相关，共 24 个。

## 核心实现

- **登录态**：`PersistentCookieJar` 自动持久化后端下发的 ticket Cookie，配合 `MessageDao`（SharedPreferences）保存的 `LoginBean` 判断登录状态，与后端 Cookie + Redis 鉴权形成闭环。
- **网络层**：`logic/network/` 下 28 个 Retrofit Service 接口覆盖登录注册、菜谱发布/删除、点赞关注、评论、直播、上传、推荐、排行榜；`Request` 为静态工厂，`ServiceCreator` 统一配置 OkHttp。
- **数据模型**：`logic/model/` 下 24 个响应 Bean，与后端 `pojo` 一一对应；`Repository` 门面供 ViewModel 调用。
- **搜索**：当前调用后端 MySQL 模糊查询接口 `post/search/{title}`，后端提供的 ES 全文搜索与建议接口尚未接入。

## 注意事项

- `BASE_URL` 为硬编码局域网 IP，换网络环境需手动修改。
- `local.properties`（含本地 SDK 路径）不应提交版本控制。
- 禁止提交明文密钥；敏感值应通过 BuildConfig 或环境变量注入。
- 代码规范与 Git 流程见 [AGENTS.md](AGENTS.md)。

## 远程仓库

- Gitee：https://gitee.com/Wallfacer-Wan/Food-Client
- GitHub：https://github.com/Wallfacer-Wan/Food-Client
