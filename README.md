# 马卡巴卡（Makkabaka）

独立 Android 离线科学学习应用。与 `YoungScienceLab / 奶牛哞哞` 完全独立。

## 当前基础版本
- Android 原生壳 + 本地 WebView 页面
- 中文首页与四个功能入口
- 不请求网络、不含广告、不含账号或付费墙
- `minSdk 24`，应用 ID：`com.john20260615.makkabaka`

## 下一阶段
1. 逐个核验并接入开源科学实验模块。
2. 接入万物工作原理的离线图解/动画内容。
3. 接入机械搭建和物理模拟。
4. 增加收藏、实验记录、进度本地保存。

## 构建
在 GitHub Actions 手动运行 `Build Makkabaka APK`。工作流使用 GitHub Actions 安装 Gradle 8.9，并以调试证书签署个人测试 APK（适合自用安装，不适合作为公开发行签名）。

## 许可说明
本仓库当前自编基础壳代码为项目自有代码。后续引入第三方项目时，必须在 `THIRD_PARTY_NOTICES.md` 中记录来源、许可证和修改内容，并保留对应版权声明与许可证全文。
