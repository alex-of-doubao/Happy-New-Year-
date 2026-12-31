# Happy New Year!

Minecraft **1.20.1 / Forge 47.4.10** 的新年主题模组：一套「新年版 / 平时版」双形态的年货内容，外加一个《流浪地球》风格的新年倒计时。

![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1-informational)
![Forge](https://img.shields.io/badge/Forge-47.4.10-orange)
![License](https://img.shields.io/badge/license-All%20Rights%20Reserved-lightgrey)

## 功能

### 七件内容，双形态

每件物品/方块都有「平时版」和「新年版」两种形态，切换后名称、附魔光效、悬停提示同步变化。切换入口有 **F9 控制台** 和 **Cloth Config 配置页** 两套，写同一份配置。

| 注册名 | 类型 | 平时版 | 新年版 |
| --- | --- | --- | --- |
| `red_lantern` | 方块 | 光照 3 | 右键点亮，光照 15 |
| `spring_couplet` | 方块 | 单条红纸 | 上下联可切（`SECOND`） |
| `fu_sign` | 方块 | 正贴 | 倒贴「福到了」（`UPSIDE_DOWN`） |
| `gift_box` | 方块 | 不可开 | 右键开盒爆年货（`OPENED`） |
| `firecracker` | 物品 | 无效果 | 点燃：烟花音效 + 火焰/暴击粒子 + 20 秒移速，40 tick 冷却 |
| `red_envelope` | 物品 | 普通纸包 | 右键随机压岁礼，6 选 1 |
| `nian_gao` | 食物 | 6 饱食 / 0.8 饱和度 | 额外再生 200 tick + 伤害吸收 600 tick |

### 流浪地球风格新年倒计时

以**本机系统时间**为准，目标是下一个 `1 月 1 日 00:00:00`。

- 只在画面**左上角 / 右下角**出现，不遮挡屏幕中央。
- 每进入一个阶段**随机挑一个角**放播报图（PNG 原比例缩放，宽 ≤ 屏宽 26%、高 ≤ 屏高 30%）；信息条（阶段大字 + `T- 02:50:42` + 进度条）放另一个角。
- 播报序列：`3 HOURS` `2 HOURS` `1 HOURS` `30 MINUTES` `20 MINUTES` `10 MINUTES` `1 MINUTES` `30 SECONDS` `20 SECONDS` `10 SECONDS` `3 SECONDS` `2 SECONDS` `1 SECONDS` `ZORE...` `2027`
- 跨 0 点：先出 `0second` 图，1.2 秒后换成 `2027 has arrived`，12 秒后整块收起。
- **F10** 临时开关；配置项 `countdown.hud` 永久开关。阶段跳变时响原版钟琴音，动作栏同步打一行字幕。
- 缺图的那一档自动退回文字，不会开天窗。

## 安装

1. 装好 Minecraft 1.20.1 + Forge 47.4.10。
2. 把 `Happy New Year!-1.0.0.jar` 丢进 `.minecraft/mods/`。
3. 启动游戏。

**不需要另装 Cloth Config**：已通过 JAR-IN-JAR 内置（`cloth-config-11.1.136-forge.jar`），没装也能进游戏，只是配置页走 F9 控制台。MTR / 机械动力都不是前置。

## 从源码构建

需要 JDK 17。

```
cd project
gradlew.bat build      # Windows
./gradlew build        # macOS / Linux
```

产物在 `dist/` 目录。

仓库里带着 `project/libs/cloth-config-11.1.136-forge.jar`（编译期 `compileOnly` 用），所以不用额外下载。

## 配置

配置文件：`config/newyear-common.toml`

| 字段 | 说明 |
| --- | --- |
| `enabled` | 总开关，关掉后所有内容按平时版运行 |
| `countdown.hud` | 新年倒计时悬浮窗开关 |
| `styles.<注册名>NewYear` | 七件内容各自的形态 |

改完即时生效，F9 控制台和 Cloth 页面改的都是这个文件。

## 目录结构

```
├── asstes/            倒计时各阶段原稿 PNG（800×500 透明，15 张）
├── project/
│   ├── src/main/java/com/newyear/mc/
│   │   ├── block/     四种方块
│   │   ├── item/      物品与双形态基类
│   │   ├── registry/  注册表
│   │   ├── config/    配置
│   │   └── client/    客户端：F9 控制台 / F10 倒计时 / Cloth 配置页 / HUD
│   ├── src/main/resources/
│   │   ├── META-INF/  mods.toml + jarjar 声明
│   │   └── assets/newyear/  贴图、模型、语言、倒计时图
│   ├── libs/          Cloth Config（编译期）
│   └── gen_assets.ps1 贴图生成脚本
└── README.md
```

### 倒计时素材命名

`asstes/*.png` 在构建时会自动收进 `assets/newyear/textures/gui/countdown/`，文件名自动转小写、空格换下划线。文件名需与阶段对应：

`3hours` `2hours` `1hours` `30minutes` `20minutes` `10minutes` `1minute` `30seconds` `20seconds` `10seconds` `3seconds` `2seconds` `1second` `0second` `2027 has arrived`

统一 **800×500 透明 PNG**。

## 许可

All Rights Reserved。想改许可（比如 MIT）直接改 `LICENSE` 和 `mods.toml` 里的 `license` 字段。
