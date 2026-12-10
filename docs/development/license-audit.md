# 离线发行版依赖许可证核查

核查日期：2026-12-10。本记录是工程许可证核查，不是法律意见或商业授权保证。

## 结论与处理

- 本仓库整体沿用 GPL-3.0。发布二进制时必须保留许可证与版权声明，并提供与产物对应的源码、修改和构建资料。保留上游 Feelime 及 CyIME 移植代码署名。
- ochwpro 代码采用 MIT，但上游说明使用 CASIA-OLHWDB 训练，现有材料不足以证明模型权重商业分发授权已解决。按维护者决定，排除模型与词表，并关闭手写入口；代码许可证保留。这不是对模型违法与否的结论。
- 普通输入依赖的 native/data 来源、固定版本、哈希与许可证见 `third_party/manifest.json`。Hunspell 源码提供多许可证选择，本 GPLv3 发行版选用 GPL-2.0-or-later 中的 GPLv3 路径，补齐原始版权声明。
- 已记录 51 个解析后的运行时 Maven 产物及其 SHA-256、POM 许可证证据，见 `third_party/runtime-dependencies.json`。这些 POM 声明为 Apache-2.0 或 MIT；POM 声明不能替代对每个内部组件的完整审计。
- 补充 ONNX Runtime 1.27.0 MIT/ThirdPartyNotices、sherpa-onnx Apache-2.0 和依赖内 LICENSE/NOTICE。构建将完整许可证目录、根 LICENSE/NOTICE 及运行时清单打入 assets/third-party/。
- 语音权重不随默认商店包或本仓库分发。下载指南指向上游官方归档，本地导入按固定哈希校验。相关来源与许可声明见 `third_party/model-archive.json`、`third_party/xasr-models.json`。

## 仍待发布前核实

- 自定义 sherpa AAR 使用的静态 ONNX Runtime 1.27.1，其精确二进制内第三方声明仍需与上游归档逐项核实；1.27.0 的声明不能自动替代它。
- 本轮没有独立重建全部 native 依赖。历史来源闭包记录是上游工程证据，不代表本次重新验证完成。
- 公开源码不等于已完成商店发版。发布前仍需对应源码快照、最终包验证、设备冒烟及完整门禁证据。Windows 上现有 KeyboardHistory/KeyboardActivationRecovery 测试存在文件替换相关失败，不能将测试状态标为全绿。

## 证据与来源

- [来源索引](../../third_party/SOURCE_INDEX.md)
- [完整第三方声明](../../third_party/THIRD_PARTY_NOTICES.md)
- [ochwpro](https://github.com/ximeiorg/ochwpro) 与 [CASIA 数据申请说明](https://www.nlpr.ia.ac.cn/databases/handwriting/Application_form.html)
- [Hunspell 固定源码许可证头](https://github.com/hunspell/hunspell/blob/f143a42a0b95578c39f8657101624ed44dea6514/src/hunspell/hunspell.hxx)
- [ONNX Runtime 1.27.0](https://github.com/microsoft/onnxruntime/tree/v1.27.0)

后续发版应重新核对新增依赖、许可证、来源及产物实际内容。
