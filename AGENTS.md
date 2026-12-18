# AGENTS.md

## 项目目标

本项目是面向 Android 10 车机的桌面 Launcher。首阶段提供普通 APK，可由用户选择为默认桌面。项目暂不依赖系统签名、车辆信号或厂商私有接口。

## 技术基线

- 使用 Kotlin、Android SDK、Android Views 和单一 `app` Gradle 模块。
- 最低及目标 Android 版本为 API 29。编译 SDK 由 `app/build.gradle.kts` 明确设置。
- Android Gradle Plugin 构建使用 JDK 17。
- 使用 Gradle Kotlin DSL，版本统一由 `gradle/libs.versions.toml` 管理。
- 未经需求确认，不增加架构框架、依赖注入框架、网络库或持久化库。
- 项目标识 `com.example.carlauncher` 和应用名称均为临时占位值。

## 产品与界面边界

- UI 视觉稿和布局由用户后续提供。收到前，只保留空白可启动页面和必要的系统入口，不自行设计桌面、图标、卡片、动效或配色。
- 不虚构车速、车辆状态、导航、媒体或其他车载数据。
- 不申请与当前功能无关的权限，不接入未经用户明确要求的车辆信号或厂商私有 API。
- 新增用户可见行为时，先依据已确认需求实现，不以占位内容冒充真实功能。

## 架构职责

- `launcher` 包负责 Android Activity 和桌面入口生命周期。
- `ui` 包负责 Views 展示与交互，不直接访问 Android 系统服务或数据源。
- `domain` 包放置业务模型与仓储接口，不依赖 Android Framework。
- `data` 包实现领域接口并协调数据源，不在 UI 中暴露平台细节。
- `system` 包封装 Android Framework 系统访问，例如 `PackageManager`。
- 保持依赖方向从界面和数据实现指向领域接口。避免为单次调用引入无必要的抽象层。

## Android Launcher 约定

- 默认桌面 Activity 必须通过 Manifest 的 `MAIN`、`HOME` 和 `DEFAULT` Intent 分类暴露，并显式设置 `android:exported`。
- 系统应用发现、启动等操作应通过 `system` 层封装。
- 在执行应用信息查询或启动的位置处理失败。单个应用异常不能导致桌面崩溃。
- 生命周期相关资源在对应回调中安全初始化和释放。

## Kotlin 与构建约定

- 使用 4 空格缩进、明确类型和可读名称。避免单字母业务变量、过长函数及无必要的全局状态。
- Activity 不承载业务规则。业务逻辑放在合适的领域或数据类型中。
- 依赖使用固定版本并通过版本目录声明。新增依赖前确认已有 Android SDK 或 AndroidX 能力不能满足需求。
- 改动后至少确保 Gradle 配置可同步。提交前检查 Manifest、资源引用、包名和最低 API 设置一致。
- 不新增自动生成文件、凭据、机器本地路径或无关格式化改动。

## 验收约定

- 项目应可构建并安装到 Android 10 / API 29 设备或模拟器。
- 系统应能将应用列为可选默认桌面，Home Activity 能启动。
- 触及的行为应验证正常、空数据和系统调用失败路径。
- 按用户提供的 UI 设计实现界面。没有设计稿时不以自行设计的 UI 作为验收结果。
