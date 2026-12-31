# Happy New Year! · HNY（新年）

Minecraft **1.20.1 / Forge 47.4.10** 的新年主题模组：七件「新年版 / 平时版」双形态年货，外加一个《流浪地球》风格的新年倒计时。

A Chinese New Year themed mod for **Minecraft 1.20.1 / Forge 47.4.10**: seven items and blocks with a "festive / plain" dual form, plus a *Wandering Earth* style New Year countdown on the HUD.

**简称 / Short name：`HNY`**　·　mod id：`newyear`　·　显示名 / Display name：`Happy New Year!`

![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1-informational)
![Forge](https://img.shields.io/badge/Forge-47.4.10-orange)
![License](https://img.shields.io/badge/license-MIT-green)
![Release](https://img.shields.io/github/v/release/alex-of-doubao/Happy-New-Year-)

**下载 / Download**：https://github.com/alex-of-doubao/Happy-New-Year-/releases
---

## 中文

### 安装

1. 装好 Forge **47.4.10**（或 47.x 任意版本）。
2. 把 `Happy-New-Year-x.x.x.jar` 丢进 `.minecraft/mods/`。
3. 启动客户端，模组列表里能看到 “Happy New Year!” 即可。

不用另装 Cloth Config——已经内嵌在包里。单人和服务器都可用（纯装饰与食物内容，没有网络包）。

### 七件内容，双形态

每件物品/方块都有「平时版」和「新年版」两种形态，切换后名称、附魔光效、悬停提示同步变化。

| 注册名 | 类型 | 平时版 | 新年版 |
| --- | --- | --- | --- |
| `red_lantern` | 方块 | 光照 3 | 右键点亮，光照 15 |
| `spring_couplet` | 方块 | 单条红纸 | 上下联可切（`SECOND`） |
| `fu_sign` | 方块 | 正贴 | 倒贴「福到了」（`UPSIDE_DOWN`） |
| `gift_box` | 方块 | 不可开 | 右键开盒爆年货（`OPENED`） |
| `firecracker` | 物品 | 无效果 | 点燃：烟花音效 + 粒子 + 20 秒移速 |
| `red_envelope` | 物品 | 普通纸包 | 右键随机压岁礼 6 选 1 |
| `nian_gao` | 食物 | 6 饱食 | 额外再生 200t + 吸收 600t |

### 新年倒计时（流浪地球风格）

以**本机系统时间**为准，目标是下一个 `1 月 1 日 00:00:00`（当前是 2027-01-01，跨年后自动顺延）。

- 只在切换阶段时**闪一张播报图**，位置随机挑**左上角**或**右下角**，不铺全屏、不压准星。
- 每张图**停留 2 秒**，随后约 0.6 秒**透明度淡出**，之后屏幕上什么都不留——倒计时在后台跑，不常驻、不挡视线。
- 不显示文字条、计时和进度条。
- 跨 0 点：先闪 `ZORE...` 1.2 秒，再闪「2027 has arrived」2 秒后淡出。
- 播报序列：`3 HOURS` `2 HOURS` `1 HOURS` `30 MINUTES` `20 MINUTES` `10 MINUTES` `1 MINUTES` `30 SECONDS` `20 SECONDS` `10 SECONDS` `3 SECONDS` `2 SECONDS` `1 SECONDS` `ZORE...` `2027！`
- **F10** 临时开关悬浮窗；配置项 `countdown.hud` 可永久关闭。
- 阶段跳变时响原版钟琴音，动作栏同步打一行字幕。

### 配置

两套入口写同一份 `config/newyear-common.toml`：

1. **F9 新年控制台**——内置，无前置依赖：总开关 + 七件内容逐项切换。里面还有个 **「临时调出倒计时（2 秒）」** 按钮：点一次换下一张播报图并关掉菜单，图上照样停留 2 秒后淡出，随时想看效果就按它，不用等到真跨年。
2. **Cloth Config 图形页**——模组列表里的「配置」，分「总开关」和「每件内容的版本」两页。

### Cloth Config 已内置

JAR-IN-JAR 打包，玩家不用另装：

- 内嵌：`META-INF/jarjar/cloth-config-11.1.136-forge.jar`
- 声明：`META-INF/jarjar/metadata.json`（`me.shedaniel.cloth:cloth-config-forge:11.1.136`）
- `mods.toml` 里 `cloth_config` 为 `mandatory=false, side="CLIENT", type="JARJAR"`

该组件是 LGPL-3.0，详见 `THIRD-PARTY-NOTICES.md`。

### 构建

需要 JDK 17。

```
cd project
./gradlew build          # Windows: gradlew.bat build
```

产物在 `project/build/libs/`。没有网时，如果同级存在 `Forge/maven-repo` 离线仓库会自动使用；否则从 `maven.minecraftforge.net`、阿里云、Maven Central 拉依赖。

### 美术素材

倒计时原稿在 `asstes/*.png`，**800×500 透明 PNG**，构建时自动收进包并规范化为小写：

```
asstes/2027 has arrived.png → assets/newyear/textures/gui/countdown/2027_has_arrived.png
```

有图就画图，没图自动退回文字，删掉某张也不会开天窗。

### 许可

MIT，见 `LICENSE`（含中文译文）。允许转载、整合包收录、二次分发与修改，保留版权声明即可。

---

## English

### Install

1. Install Forge **47.4.10** (any 47.x works).
2. Drop `Happy-New-Year-x.x.x.jar` into `.minecraft/mods/`.
3. Launch the game — you should see "Happy New Year!" in the mod list.

Cloth Config is bundled (JAR-IN-JAR), so no extra dependency is needed. Works in single player and on servers; purely decorative and food content, no networking.

### Seven items, two forms

Every item and block has a "plain" and a "festive" form. Switching changes the display name, the enchantment glint and the tooltip together.

| Registry name | Type | Plain | Festive |
| --- | --- | --- | --- |
| `red_lantern` | Block | light level 3 | right-click to light up, level 15 |
| `spring_couplet` | Block | single red strip | switchable upper/lower scroll (`SECOND`) |
| `fu_sign` | Block | upright | upside-down "fortune has arrived" (`UPSIDE_DOWN`) |
| `gift_box` | Block | cannot open | right-click to burst out goodies (`OPENED`) |
| `firecracker` | Item | no effect | ignite: firework sound + particles + 20s speed |
| `red_envelope` | Item | plain paper packet | right-click for 1 of 6 random lucky gifts |
| `nian_gao` | Food | 6 hunger | extra Regeneration 200t + Absorption 600t |

### New Year countdown (Wandering Earth style)

Driven by your **local system time**, targeting the next `January 1st, 00:00:00` (currently 2027-01-01, rolls over automatically each year).

- Rendered only as a **short flash** on each stage change, in the **top-left** or **bottom-right** corner (picked at random) — never full screen, never over the crosshair.
- Each artwork **holds for 2 seconds**, then **fades out** over ~0.6s; nothing stays on screen afterwards — the countdown keeps running in the background.
- No text strip, clock or progress bar.
- At midnight: `ZORE...` flashes for 1.2s, then "2027 has arrived" for 2s before fading out.
- Stage sequence: `3 HOURS` `2 HOURS` `1 HOURS` `30 MINUTES` `20 MINUTES` `10 MINUTES` `1 MINUTES` `30 SECONDS` `20 SECONDS` `10 SECONDS` `3 SECONDS` `2 SECONDS` `1 SECONDS` `ZORE...` `2027!`
- **F10** toggles the overlay temporarily; the `countdown.hud` config option disables it permanently.
- Each stage change plays a vanilla chime and prints one action-bar line.

### Configuration

Both entry points write the same `config/newyear-common.toml`:

1. **F9 console** — built in, no dependencies: master switch plus a toggle per item. It also has a **"Preview countdown (2s)"** button: each click advances to the next stage artwork and closes the screen, and the image holds 2s then fades out — handy for checking the look without waiting for midnight.
2. **Cloth Config screen** — the "Config" button in the mod list, with a "Master" page and a "Per item" page.

### Cloth Config is bundled

Shipped via JAR-IN-JAR, players install nothing extra:

- Bundled: `META-INF/jarjar/cloth-config-11.1.136-forge.jar`
- Declared: `META-INF/jarjar/metadata.json` (`me.shedaniel.cloth:cloth-config-forge:11.1.136`)
- In `mods.toml`: `cloth_config` is `mandatory=false, side="CLIENT", type="JARJAR"`

That component is LGPL-3.0 — see `THIRD-PARTY-NOTICES.md`.

### Build

JDK 17 required.

```
cd project
./gradlew build          # Windows: gradlew.bat build
```

Output lands in `project/build/libs/`. When offline, a sibling `Forge/maven-repo` local repository is used automatically if present; otherwise dependencies come from `maven.minecraftforge.net`, Aliyun and Maven Central.

### Art assets

Countdown artwork lives in `asstes/*.png` as **800×500 transparent PNGs** and is packed at build time, lowercased and sanitized:

```
asstes/2027 has arrived.png → assets/newyear/textures/gui/countdown/2027_has_arrived.png
```

Missing artwork falls back to text, so removing one file never breaks the overlay.

### License

MIT — see `LICENSE` (Chinese translation included). Redistribution, modpack inclusion, modification and re-upload are all allowed as long as the copyright notice is kept.
