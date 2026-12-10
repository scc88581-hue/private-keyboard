# 离线键盘隐私说明

更新日期：2026-12-10

本说明适用于 [scc88581-hue/private-keyboard](https://github.com/scc88581-hue/private-keyboard)
提供的无网络权限发行版，不代表上游 Feelime 的其他版本。

运营与维护者：GitHub 用户 scc88581-hue。应用名称：离线键盘（Offline Keyboard），包名：com.tools123.keyboard。

本政策自 2026-12-10 起生效，适用于 1.5.5 及后续保持上述离线行为的发行版。

## 数据处理

日常按键、候选、词库和语音识别均在设备本机处理。本发行版不声明
Android INTERNET 或 ACCESS_NETWORK_STATE 权限，键盘进程不能访问互联网。
不提供 AI 联网服务、WebDAV 云端备份、应用内更新或模型下载。
不含广告、分析统计或自动崩溃上报。

设置、常用语、用户词库、剪贴板历史和导入模型保存在应用私有存储。
卸载或通过系统清除应用数据会移除这些本机数据。

## 外部浏览器与文件

点击 GitHub、隐私说明或资源下载入口会打开外部浏览器。浏览器自行联网，
相应网站可能接收 IP 地址等连接信息，适用浏览器和网站的隐私政策；
键盘不会把输入内容或语音附加到这些固定链接中。

语音资源由用户下载后通过系统文件选择器导入，导入过程在本机验证模型
大小与 SHA-256。普通打字无需导入语音资源。

本地导出、分享或通过系统文件提供程序选择云端目录时，所选外部应用
可能自行上传文件。导出文件由用户管理，不会因卸载键盘而自动删除。

## 诊断与用户控制

启用诊断功能后，应用可在本机保存运行日志；日志可能包含输入或识别相关信息。诊断文件不会自动上传，只有用户主动导出或分享时才会交给所选外部应用。分享前请检查并删除敏感内容。

您可以在应用设置中管理可用的数据项目，通过 Android 设置撤销麦克风权限，或清除应用数据、卸载应用以删除本机数据。撤销麦克风权限后仍可使用普通打字。

## 政策网页

本隐私政策网页与离线键盘应用的数据处理不同。访问网页时，网站服务器及 CDN 服务商 Cloudflare 可能处理 IP 地址、访问时间、请求地址和浏览器信息，用于提供页面与网络安全。网站的 Cloudflare 服务也可能通过浏览器脚本收集页面访问和性能统计；这些网站访问数据不包含键盘应用中的输入内容或录音。本页面不设置广告追踪。

## 政策更新

功能或数据处理方式发生变化时，我们会更新本页及更新日期；涉及需要授权的新数据处理时，将在相关功能中告知并按需取得授权。

## 权限

- 麦克风：用户使用语音输入时录音，识别在本机执行。
- 振动：按键与语音就绪反馈。
- 输入法服务：通过 Android 的输入连接向当前编辑框提交文字。
- 前台服务：用于耗时的本地词典编译任务。

## 联系

隐私或数据处理问题请在本仓库 [Issues](https://github.com/scc88581-hue/private-keyboard/issues) 提交。
请勿公开提交私人录音、密码、输入内容或未经检查的诊断文件。

## English

This policy covers this repository's offline distribution, not other upstream
Feelime builds. The app requests no INTERNET or ACCESS_NETWORK_STATE permission.
Typing, suggestions and speech recognition run locally. Online AI,
WebDAV, in-app updates and model downloads are unavailable. There are no ads,
analytics or automatic crash uploads.

Opening a fixed GitHub or documentation link launches your external browser,
which uses its own network permissions and privacy policy. No keystrokes or voice
recordings are attached to those links. Download voice resources separately and
import them through Android's file picker; checksums are verified locally.

Preferences, dictionaries, clipboard history and models stay in private app
storage. Uninstalling or clearing app data removes them. Exported files remain
where you saved them; an external file provider or sharing app may upload files
you explicitly select. Contact the repository's Issues page for privacy questions.

The operator is GitHub user scc88581-hue. This policy is effective December 10, 2026, for Offline Keyboard (com.tools123.keyboard), version 1.5.5 and later builds with the same offline behavior. Microphone access is used for voice input; vibration provides feedback, and a foreground service supports local dictionary compilation. You may revoke microphone permission and continue typing.

If you enable diagnostics, local logs may contain input or recognition-related information. Logs are not uploaded automatically. Inspect any file before choosing to export or share it.

Visiting this policy website is separate from using the offline app. The web server and Cloudflare CDN may process your IP address, request time and URL, and browser information to deliver and protect the website. The website's Cloudflare service may also collect page visit and performance metrics through a browser script. These website metrics do not include typing or recordings from the keyboard app. This page does not use advertising trackers. We update this page and its date when our practices change, and provide notice and obtain permission where required for new processing.
