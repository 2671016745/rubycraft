# RubyCraft 红宝石工艺

[![Build](https://github.com/2671016745/rubycraft/actions/workflows/build.yml/badge.svg)](https://github.com/2671016745/rubycraft/actions/workflows/build.yml)

一个面向 **Minecraft 1.21.1 + NeoForge 21.1.176** 的开源示例模组，附带完整的中文开发教程。

## 功能（v1.1.0）

- 💎 **红宝石 / 红宝石粒**：基础材料，9 粒 ↔ 1 颗互转
- ⛏️ **红宝石矿石 / 深层红宝石矿石**：主世界地下 -64 ~ 32 层自然生成，支持时运、精准采集
- 🟥 **红宝石块 / 红宝石砖**：建筑方块，4 个红宝石块合成 4 块红宝石砖
- 💡 **红宝石灯**：恒定亮度 15 的照明方块
- 🗡️ **全套红宝石工具**：剑、镐、斧、锹、锄（耐久 1200，钻石级挖掘）
- 🛡️ **全套红宝石盔甲**：头盔/胸甲/护腿/靴子，钻石级防御 + 1.5 韧性，支持完整附魔，**可用任意染料重新染色**
- 🍎 **红宝石苹果**：生命恢复 II + 伤害吸收，随时可食用
- 🔥 矿石可熔炼 / 高炉烧制为红宝石
- 🎨 独立创造模式物品栏，中英文本地化
- 🧩 贴图全部复用原版材质 + 客户端染色实现，仓库零二进制资源，克隆即构建

## 下载安装

1. 安装 [NeoForge 1.21.1](https://neoforged.net/)（21.1.x 任意版本）
2. 从 [Releases](https://github.com/2671016745/rubycraft/releases) 下载最新版 `rubycraft-x.y.z.jar`
3. 放入 `.minecraft/mods` 文件夹，启动游戏

## 从源码构建

需要 JDK 21 与 Gradle 8.14+：

```bash
gradle build
# 产物位于 build/libs/
```

推送代码或提交 PR 时，GitHub Actions 会自动构建；合并到 main 后自动把 jar 发布到对应版本的 Release。注意：同一版本号的重复合并不会更新已发布的 Release，要发布新 jar 请先升 `gradle.properties` 的 `mod_version`。

开发调试：`gradle runClient` 启动开发客户端。

## 教程

完整的中文开发教程见 **[教程.md](教程.md)**，涵盖环境搭建、注册机制、工具材质、盔甲与染色、食物、客户端染色、模型/战利品表/配方/矿物生成等全部知识点。

## 协作流程

所有改动走 **分支 → PR → CodeRabbit + Sourcery AI 双审查 + CodeQL 安全扫描 + CI 构建 → 合并** 的流程。审查配置见 `.coderabbit.yaml` 与 `.sourcery.yaml`。

## 许可证

[MIT](LICENSE)
