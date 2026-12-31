# 第三方组件声明 / Third-Party Notices

本模组（`newyear` / Happy New Year!）本体的代码与美术素材采用 MIT 许可（见 `LICENSE`）。
包内附带的下列第三方组件不适用 MIT，各自保留原有许可。

The code and art assets of this mod itself are licensed under the MIT License (see `LICENSE`).
The third-party components bundled inside the jar keep their own licenses.

## Cloth Config API

| 项 / Item | 内容 / Value |
| --- | --- |
| 组件 / Component | Cloth Config API (Forge) |
| 版本 / Version | 11.1.136 |
| 作者 / Author | shedaniel and contributors |
| 许可 / License | GNU Lesser General Public License v3.0 (LGPL-3.0) |
| 源码 / Source | https://github.com/shedaniel/cloth-config |
| 许可全文 / License text | https://www.gnu.org/licenses/lgpl-3.0.html |
| 包内位置 / Bundled at | `META-INF/jarjar/cloth-config-11.1.136-forge.jar` |
| 用途 / Purpose | 提供图形配置界面（可选功能）；未安装时模组仍可正常使用 |

分发说明：本模组以内嵌（JAR-IN-JAR）方式随包分发 Cloth Config 的**未经修改**的官方构建产物，
版权归 shedaniel 及贡献者所有。如需替换该组件，删除上述 jar 并从其源码或 Maven
（`me.shedaniel.cloth:cloth-config-forge:11.1.136`）获取自己的副本即可，替换不会影响模组主体功能。

Distribution note: the unmodified official build of Cloth Config is bundled as-is (JAR-IN-JAR).
You may replace it by removing the jar above and using your own copy from the source repository
or Maven (`me.shedaniel.cloth:cloth-config-forge:11.1.136`); the mod works without it.

## 未包含的内容 / Not included

- Minecraft 客户端、服务端及任何原版游戏资源均未包含在本仓库或发布包中。
  No Minecraft client, server, or vanilla game assets are included in this repository or release.
- Forge 仅为编译期依赖，未随包分发。Forge is a build-time dependency only and is not redistributed.
