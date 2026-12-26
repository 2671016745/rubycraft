# RubyCraft 红宝石工艺

[![Build](https://github.com/2671016745/rubycraft/actions/workflows/build.yml/badge.svg)](https://github.com/2671016745/rubycraft/actions/workflows/build.yml)

一个面向 **Minecraft 1.21.1 + NeoForge 21.1.176** 的开源示例模组，附带完整的中文开发教程。

## 功能

- 💎 **红宝石**：全新矿物物品
- ⛏️ **红宝石矿石 / 深层红宝石矿石**：主世界地下 -64 ~ 32 层自然生成，支持时运、精准采集
- 🟥 **红宝石块**：可合成、可反向分解为 9 颗红宝石
- 🗡️ **全套红宝石工具**：剑、镐、斧、锹、锄（耐久 1200，挖掘等级与钻石同级）
- 🔥 矿石可熔炼 / 高炉烧制为红宝石
- 🎨 独立创造模式物品栏「红宝石工艺」，中英文本地化
- 🧩 贴图全部复用原版材质 + 客户端染色实现，仓库零二进制资源，克隆即构建

## 下载安装

1. 安装 [NeoForge 1.21.1](https://neoforged.net/)（21.1.x 任意版本）
2. 从 [Releases](https://github.com/2671016745/rubycraft/releases) 下载 `rubycraft-1.0.0.jar`
3. 放入 `.minecraft/mods` 文件夹，启动游戏

## 从源码构建

需要 JDK 21 与 Gradle 8.14+：

```bash
gradle build
# 产物位于 build/libs/rubycraft-1.0.0.jar
```

也可以直接推送代码，GitHub Actions 会自动构建并把 jar 发布到 Release（见 `.github/workflows/build.yml`）。

开发调试：`gradle runClient` 启动开发客户端。

## 教程

完整的中文开发教程见 **[教程.md](教程.md)**，涵盖环境搭建、注册机制、工具材质、客户端染色、模型/战利品表/配方/矿物生成等全部知识点。

## 项目结构

```
src/main/java/com/rubycraft/      Java 源码（主类 + 客户端染色）
src/main/templates/META-INF/      neoforge.mods.toml 模板
src/main/resources/assets/        模型、方块状态、语言文件
src/main/resources/data/          战利品表、配方、标签、矿物生成
.github/workflows/build.yml       CI 自动构建 + 发布
```

## 许可证

[MIT](LICENSE)
