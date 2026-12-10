# 语音资源：浏览器下载，本地导入

离线键盘不申请网络权限，也不在应用内下载文件。普通打字无需语音资源。
要使用语音，请用浏览器从下面的 GitHub 链接下载原始归档，**不要解压**，
然后回到「设置 → 语音识别 → 管理模型 → 导入单个模型」。

## 标准版

| 设置中的模型 | GitHub 下载 | 用途 |
| --- | --- | --- |
| 流式语音识别（中英） | [Zipformer 原始 tar.bz2](https://github.com/k2-fsa/sherpa-onnx/releases/download/asr-models/sherpa-onnx-streaming-zipformer-bilingual-zh-en-2023-02-20-mobile.tar.bz2) | 边说边显示文字 |
| 整句纠错识别 | [Paraformer 原始 tar.bz2](https://github.com/k2-fsa/sherpa-onnx/releases/download/asr-models/sherpa-onnx-paraformer-zh-small-2024-03-09.tar.bz2) | 整句识别与修正 |
| 中英标点恢复 | [标点模型原始 tar.bz2](https://github.com/k2-fsa/sherpa-onnx/releases/download/punctuation-models/sherpa-onnx-punct-ct-transformer-zh-en-vocab272727-2024-04-12-int8.tar.bz2) | 恢复标点 |

1. 选择「标准版」。流式＋整句模式需要三个归档；仅流式只需要第一项；
   仅整句需要第二项和第三项。
2. 点「去 GitHub 下载」，浏览器打开本页。下载对应归档并保存在手机上。
3. 返回应用，展开「管理模型」，点「导入单个模型」，在对应模型旁选文件。
4. 等待校验与安装完成，所有需要的模型显示就绪后，即可断网使用语音。

归档会比安装后的模型更大，因为上游归档还包含其他精度、示例或说明文件；
应用只提取当前模型所需的文件。导入时逐文件验证大小与 SHA-256，不能用
名称相似的其他模型替代。手机需为下载归档、暂存文件和已安装模型预留空间。

若 GitHub 暂时无法访问，可在电脑下载后通过 USB 复制到手机再导入。
下载由浏览器完成，浏览器自身会联网；键盘进程没有网络权限。

## X-ASR（可选，较大）

默认不需要安装 X-ASR。若切换到该引擎，请下载对应的上游原始归档，
然后在 X-ASR 模型卡片中按成员导入：

- [X-ASR 流式原始 tar.bz2](https://github.com/k2-fsa/sherpa-onnx/releases/download/asr-models/sherpa-onnx-x-asr-960ms-streaming-zipformer-transducer-zh-en-punct-int8-2026-06-05.tar.bz2)
- [X-ASR 整句原始 tar.bz2](https://github.com/k2-fsa/sherpa-onnx/releases/download/asr-models/sherpa-onnx-x-asr-zipformer-transducer-zh-en-punct-int8-2026-06-03.tar.bz2)

来源与文件指纹记录于 [third_party/xasr-models.json](../third_party/xasr-models.json)。
仅流式需要第一项，仅整句需要第二项，两段式需要两项。X-ASR 自带标点，
不需要标准版的独立标点模型。请勿下载分片或单个 `.gz` 后直接尝试导入。
本次真实归档导入验证覆盖标准版三个模型；X-ASR 原始归档仍需设备验证。

## Standard voice models — English

The keyboard has no network permission. Use your browser to download the original
archives linked in the table above. Do not extract them. Return to Settings →
Voice recognition → Manage models → Import one model, and select each archive
beside the matching model. Streaming-only needs Zipformer; final-only needs
Paraformer and punctuation; two-pass needs all three. Every imported model is
verified against the bundled SHA-256 manifest. Recognition then works offline.

Resources are provided by their upstream projects. Licenses and attribution are
recorded in [third_party](../third_party/); this repository does not commit model
binaries into Git history.
