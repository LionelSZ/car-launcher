# Android Car Launcher

面向 Android 10 车机的全屏桌面 Launcher 原型。项目以普通 APK 运行，可由用户在系统设置中选择为默认桌面；不依赖系统签名、车辆信号或厂商私有接口。

## 当前内容

- Kotlin、Android Views、单一 `app` Gradle 模块
- Android 10 起：`minSdk 29`，`targetSdk 29`
- HOME 桌面入口通过 `MAIN`、`HOME`、`DEFAULT` Intent filter 暴露
- 全屏首页布局、快捷应用图标和底部 Dock
- 图标与首页文档位于 APK 本地资源中，页面无需联网加载
- 未接入车载数据源；卡片数据区域当前留空，不展示虚构的车速、导航、续航或空调状态
- 车辆数据领域模型与仓储接口已预留，等待明确的车厂 SDK 或系统服务
- Debug 构建提供诊断入口与受限命令；Release 不包含该入口
- 支持简体中文和英文资源；主题偏好可设置为系统、深色或浅色

### Debug 自测

Debug APK 安装后，在应用列表中打开“开发者自测”，可输入以下命令：

- `help`：查看命令列表
- `vehicle.status`：确认当前尚未配置车辆数据提供方
- `apps.list`：查询系统可启动应用
- `demo.assets`：检查 APK 中的本地图标资源
- `theme.dark`、`theme.light`、`theme.system`：设置桌面主题，重新打开桌面后生效

命令由固定白名单处理，不会执行 Shell 命令或车辆控制操作。Release 包不包含诊断 Activity。

## 构建

使用 Android Studio 打开项目，安装 Android SDK 29 或更新版本，并使用 JDK 17 同步和构建。也可以在 Windows PowerShell 中运行：

```powershell
.\gradlew.bat assembleDebug
```

安装生成的 APK 后，可在 Android 设置中选择默认桌面。目标设备为 Android 10 / API 29 或更新版本。

## 项目结构

- `app/src/main/java/com/example/carlauncher/launcher/`：HOME Activity
- `app/src/main/assets/launcher.html`：本地首页布局
- `app/src/main/assets/icons/`：首页使用的 SVG 图标
- `ai_md/`：界面规格文档
- `svgs/`：原始 SVG 图标与资源压缩包

项目标识 `com.example.carlauncher` 和名称 `Car Launcher` 为临时占位值。当前 UI 仍是原型，真实车载数据、应用启动交互及最终视觉稿尚未接入。
