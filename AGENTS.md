# 本地构建与协作指南

本文档面向开发者与自动化代理，说明本仓库（Forge 1.20.1）的本地环境要求、与 GitHub Actions CI 对齐的验证命令以及分支协作规范。

## 1. 仓库与分支边界

- **目标仓库与基准分支**：`TeR1R1/bakery` 仓库的 `stitch/network-multiplayer-audit` 分支（Minecraft 1.20.1 / Forge 47.3.11，模组 ID 为 `bakeries`）。
- **严禁越界推送**：禁止向源仓库 `Renyigesai/bakery` 推送代码或创建 PR。
- **不触碰其他版本分支**：暂不修改 `NeoForge-1.21.1` 及其他版本分支。
- **合并规范**：CI 工作流仅负责只读构建校验与产物归档，所有 PR 均须经人工审核后合并。

## 2. 本地环境要求

- **JDK 版本**：Java 17（推荐使用 Eclipse Temurin 17，对应 `build.gradle` 中的 `JavaLanguageVersion.of(17)` 配置）。
- **Gradle 版本**：项目通过 Gradle Wrapper 固定使用官方 **Gradle 8.8**，并启用了 `distributionSha256Sum` 完整性校验。
- **JVM 构建参数**：统一在仓库根目录 `gradle.properties` 中维护（`-Xmx3G -Dfile.encoding=UTF-8` 且 `org.gradle.daemon=false`），请勿在 `gradle/wrapper/gradle-wrapper.properties` 中写入 JVM 参数。
- **国内网络镜像说明**：请勿将镜像源硬编码提交至仓库的 `gradle-wrapper.properties` 或 `build.gradle`。若访问官方分发源较慢，可在本地个人目录 `~/.gradle/init.d/` 中配置初始化脚本或使用个人环境变量按需覆写。

## 3. 本地构建与验证命令（与 CI 一致）

在提交代码或发起 PR 前，请在仓库根目录执行与 `.github/workflows/ci.yml` 完全一致的验证命令：

```bash
# 1. 验证 Gradle Wrapper 版本与校验和（可选）
./gradlew --version --no-daemon

# 2. 执行完整编译、资源属性替换、Mixin 处理与 reobfJar 重混淆打包
./gradlew build --no-daemon --stacktrace
```

构建成功后，重混淆模组产物位于 `build/libs/` 目录下（例如 `build/libs/bakeries-1.20.1-forge-1.3.5.jar`）。

> **注意**：在 Windows 环境下编辑脚本时，请确保 `gradlew` 保持 LF 换行符与可执行权限位（Git 索引模式为 `100755`），避免破坏 Linux CI 环境执行。

## 4. 提交与 PR 规范

- 保持每个 PR 改动聚焦，不在无关改动中随意修改 `build.gradle` 的外部依赖列表。
- PR 标题、PR 正文、新增代码注释与文档统一使用简体中文。
- 提交前务必通过本地 `./gradlew build --no-daemon --stacktrace` 验证，并在 PR 中核对 GitHub Actions `Forge 1.20.1 构建校验` 工作流状态。
