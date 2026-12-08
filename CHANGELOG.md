# AntiGem changelog

Every change in every AntiGem release, newest first: the stable releases and the betas before them (marked *beta*).
This file is made from the history of `version.json` by `scripts/changelog_history.py` after each release: don't
edit it by hand.

For what the app can do today, see the [README](README.md) and the [docs](https://antigem.github.io/docs/). The whole
documentation as one text file, for AI tools: [llms-full.txt](https://antigem.github.io/llms-full.txt).

## 2.0.8-beta.1 (beta) · 2026-12-08

1. New way of loading chats, made so long chats open fast and can't crash the app by running out of memory: a chat now opens on its newest messages and loads older ones as you scroll up, for every agent (Antigravity, Claude Code, Codex, OpenCode and DeepSeek Harness). Chats you opened recently show at once while they load, and once you are back at the end of a chat its older part is let go again. This is a big change and it may bring new bugs: if a chat looks or behaves oddly, please report it
2. Big tool outputs in a chat come in shortened, and the full text loads when you open the tool's card. Opening a chat no longer flashes or jumps up and down while it loads
3. Chats always open at their end (the remembered scroll position is gone). Whenever you have scrolled up, a ↓ button in the middle takes you back to the end; the ↑ button is gone
4. Scrolling very far up a huge chat now stops loading older messages before the app could run out of memory, with a note saying so. Going back to the end of the chat frees that memory again
5. Fixed "Loading earlier messages" spinning forever in some long chats: Claude Code chats whose process is still running (also after Stop), and Claude Code, Codex and OpenCode chats with very big turns (for Claude Code over Connect to PC, the PC side needs updating too)
6. Custom AntiGem Plugins: a plugin now has a details page before you install it: who made and listed it, its source, license, size and links, and in plain words what it can do (the websites it can act on, its permissions, tools and skills). An update shows what it asks for that is new
7. Developer options (tap the version in Settings → About 7 times): always get beta updates, the app's live log with a filter (shared logs hide keys, e-mail and IP addresses), runtime info (memory, threads, open ports, folder sizes), a CPU & processes pill, a pseudo-language to check translations, replay the first-run setup, show one-time notices again and restart the app. And a small surprise
8. TalkBack: small buttons all over the app (chat, agents, Settings, Teams) are at least 48dp while TalkBack is on, every row with a switch, checkbox or radio button is one item with its name and state, and Settings search reads the number of results and keeps your place when you go back
9. Teams: approvals now judge a member's whole command, not just its first line (a commit message followed by git push on a later line now asks first), the Needs you row shows all of it, and Always remembers chained or multi-line commands exactly
10. Connect to PC: the PC lists each paired app by phone and app ("… · AntiGem" or "… · AntiGem Dev"), so both apps on one phone can be paired and told apart
11. Settings search: Clear recent searches
12. Fixed Jarvis reporting an error after it had changed a setting successfully

## 2.0.7 · 2026-12-08

1. Added Teams (page switcher → Teams): AI members you work with like colleagues. Each member has a name, a face, a role, a personality, its own agent and model, and its own memory. Members belong to teams, talk with you one to one, in groups and team chats, hand each other work and slowly learn from your feedback. Start from a template (Dev squad, Research desk, Review pair) or make your own. Nothing in Teams runs on its own: members only work when you write to them, give them a task or set up a routine. Its settings are in Settings → Teams
2. Added DeepSeek Harness (dsh), DeepSeek's coding agent, as a new chat agent. Use DeepSeek or any other provider: 24 are built in, or add your own OpenAI, Anthropic or Gemini compatible endpoint. The app installs it for you (about half a minute, 0.7 GB) in Settings → DeepSeek Harness, which also has providers and models, MCP servers, plugins and skills. For now it is only in the normal build, not yet in the Ubuntu chroot or x86_64 builds
3. Browser access for DeepSeek Harness and Antigravity (off by default): the Browser chip in a chat opens the agent's own web page, with the same chats, in a browser on this phone. For Antigravity, turn it on in Settings → Antigravity → Account & CLI → Browser access. Only a browser that opened the app's one-time link gets in
4. Chat notifications for all the agents: when a chat needs your approval or an answer (with Approve and Deny right in the notification), and when a chat finishes or stops with an error (with the start of its answer and a Reply field). While AntiGem is open, a small banner at the top shows it instead; swipe it away to the left, right or up. Settings → Agents → Chat notifications turns them on or off
5. Your pet can now leave the app: Settings → Pets → Outside AntiGem shows it over the home screen and other apps, always or only while an agent works. It needs the "Display over other apps" permission, and Hide on its menu puts it away until you open AntiGem again
6. Your pet shows how many chats wait for you with a badge, and reacts when another chat needs you, finishes or fails. Over other apps, Settings → Pets → Outside AntiGem → Double-tap can open the chat that needs you most in a floating window or in AntiGem, and its long-press menu has Open chat and Float
7. Long-press the pet over other apps for a glance panel without leaving the app you are in: the chats that are waiting, working or just finished, with their status, current step or the start of their answer. Approve, Deny or answer a simple question right there, or open, float or stop the chat
8. Picture pets: import pet packs (dsh-Go zips and Codex pets) or let an AI agent make one, in Settings → Pets → Picture pets. Each pack has its own page to try every state and change its name, looks, colors, speed and size, or export it. While an agent works they can move Full, Calm or Still, and they keep still on Battery Saver
9. AI agents can create, change and play pets through the new Pets MCP (a Pets preset on every agent's MCP page), from pixel grids, SVG, pictures, sprite sheets, GIF or APNG
10. Added the Pet Store (Settings → Pets → Pet Store): get community pets from the AntiGem Pets repository on GitHub (6 new pets to start: Pip, Inky, Sprout, Hoot, Capy and Nibble), update them when a new version is out, or add other pet repositories by link. Make your own and share it there
11. Community plugins, pets and mini apps: Custom AntiGem Plugins, the Pet Store and Get apps can now list items that stay in their makers' GitHub repositories, reviewed and pinned to one version. The app downloads them from the maker's repository and refuses any file that differs from the reviewed one. Community plugins show who made them
12. Codex: Settings → Codex → Custom providers runs Codex chats on other OpenAI-compatible APIs (Sail, OpenRouter, Ollama, LM Studio or your own endpoint). Their models show in the Codex model picker next to ChatGPT's. Presets, Fetch models, Test connection, and import of a provider set up by hand in config.toml. A chat can also move to another provider. For relays that only accept the official Codex app, turn on Official Codex client identity (edit a provider → Advanced)
13. Android Automation: added Virtual screen (Settings → Android Automation, Android 11 and newer, needs ADB, Shizuku or root). The AI opens and uses apps on a hidden second screen while you keep using your phone. Watch it live, touch it, type into it, and move an app to your screen or back. Works best on Android 14 and newer
14. Added a one-time Security Review: a short quiz on the risks of AI agents (destructive commands, secrets and unknown free APIs, untrusted MCP servers, plugins and prompt injection), with a Safety Guide to read if you miss some answers
15. Added an expand button to the chat's text box: from the third line of text, a button in its top-right corner makes the box fill the screen for long prompts, and shrinks it again
16. Added a Chat menu (⋮) to the chat header, with the same actions as a long press on the chat in the sidebar (rename, pin, share, export, delete…). Turn it on in Settings → Appearance → Chat Header Icons
17. Browser: an Automation endpoint in the browser's menu lets Playwright, Puppeteer and other DevTools scripts drive its tabs, in the terminal or from a computer over adb. A secret token in its URL keeps other apps out
18. Browser MCP: agents can read a page as Markdown (headings, lists, links, tables and code) or as a list of its links, and can skip loading images, media, fonts and trackers on pages they only read
19. REA: the browser connection for website analysis now uses a secret URL that only the agent gets, so other apps on the phone can no longer reach the browser's tabs through it
20. REA: installing it can show its terminal (Show terminal), so you can follow each step. A step that hangs is stopped, and its output stays in the terminal
21. OpenCode: custom providers can use the OpenAI Responses API, for gateways that only serve /responses
22. OpenCode installed by the app now also runs in the terminal: type opencode
23. ripgrep (rg) is now installed in the built-in environment, so agents can search code faster. If you remove it, it stays removed
24. The theme wallpaper now also shows on Notes, Private Space, Files, the Network Interceptor, Settings, the sidebar and the terminal (following Settings → Themes → Chat wallpaper). It is drawn once for the whole app, so it uses less memory
25. Theme cards in Settings → Themes now show the theme's wallpaper, your own picture too
26. Floating App Switcher: the first switcher's arrow pill is back as a pill icon, and while you type in a chat the pills stay just above the keyboard again. Keep above the input box (Settings → Appearance → Floating App Switcher) moves them above the input box instead
27. If the installed agy is older than 1.5.20, AntiGem asks once to update the Antigravity CLI
28. The Context Memory card (after /compact) has a copy button when it is open
29. An Antigravity step that read a picture shows the picture badge on its card before you open it
30. ADB Connect now tells you when the Shizuku app is frozen or disabled, and opens its App info
31. The app update, Beta off, shared files, settings reset and IDE bridge update dialogs no longer close from a stray tap outside them
32. If the phone turns off while AntiGem saves its settings and the file gets damaged, the app no longer crashes at every start: it rebuilds the settings, brings back the ones it has a copy of, and tells you which to check
33. AntiGem moved to the antigem organization on GitHub (github.com/antigem): the update check, downloads and links in the app now use it. Old links keep working. Rebuilt for ZHAEVIK branding (com.zhaevik.ai) on devlopersadik1/ZHAEVIK
34. Fixed a crash on some phones when the app showed a notification
35. Fixed the keyboard closing in chat or Jarvis while an agent or a plugin used the browser in the background
36. Fixed voice dictation repeating the text twice when you stop it
37. Fixed a crash in the file explorer when Android lists the same file twice (seen with the Android folder in internal storage)
38. Fixed a crash when the phone refuses AntiGem's Wi-Fi search for wireless debugging: it now says which permission to allow
39. Fixed a crash when termux-open or xdg-open opened a file from a folder Android doesn't let AntiGem share: it now says to copy the file to Download first
40. Fixed On-device models saying a link is invalid when adding your own model, and the Hugging Face token not being saved
41. Fixed the home-screen Terminal window shortcut doing nothing
42. Fixed agents failing to run system commands like which, toybox and wm in Termux mode
43. Search in Settings: find any setting by its name, what it does or another word for it. A result opens its page with the setting scrolled into view and flashed. Works with TalkBack too
44. Select text across several messages and blocks at once in chats: long-press a word, drag on or move the handles, then Copy or Select all. A selection started in a tool card stays in it, thinking isn't selected, and line numbers are left out when you copy. With a mouse: drag, double or triple click, Shift+click, right-click, Ctrl+C and Ctrl+A
45. New installs get one full-screen setup (welcome and language, permissions, the Linux environment, agents, the look and the Security Review) instead of separate pop-ups. Other start-up notices now come one at a time after it
46. Vibrate when a chat needs you (Settings → Agents, on by default): two short buzzes when any agent asks a question or waits for an approval, on any screen
47. Floating App Switcher: a lock button next to the collapse arrow keeps both pills in place, so dragging them moves nothing. Also in Settings → Appearance → Floating App Switcher → Lock the pills in place
48. Add to home screen (pages, chats, scripts, browser, mini apps, Jarvis, Voice call) now lets you pick the icon first: the default one, one of 17 built-in icons in a color you choose, or your own picture
49. Settings → Home screen → Scripts: sort scripts by name, date or size, ascending or descending
50. Files: add files and folders to Favorites from their menu; they show at the top of Places
51. termux-toast now supports -b, -c and -g (background color, text color, top / middle / bottom), like Termux:API
52. Shizuku mode now works when a root manager (like FolkPatch) runs the Shizuku service without the Shizuku app
53. The Update button of the Antigravity CLI update prompt now starts the update right away
54. TalkBack: the floating switcher's pill is read as a button, its buttons are big enough to tap, the page under the page overview is hidden, and numbered and task list items in chats are read as one item
55. Fixed terminal text that was hard to read in some themes: the light themes with a wallpaper now have a light terminal, and ls no longer draws colored boxes behind some folder and file names
56. Fixed a Claude Code chat staying on "Claude Code is starting…" after the bridge restarted, until the chat was opened again
57. Ubuntu chroot: fixed internet lookups hanging or failing after switching between Wi-Fi, mobile data and a VPN, until the Linux environment was restarted
