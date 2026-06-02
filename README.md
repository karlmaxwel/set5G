# ⚡ 5G RadioInfo Quick Tile

A hyper-minimalist, **headless** Android utility that adds a custom Quick Settings Tile to instantly launch Android's hidden telephony configuration menu (`RadioInfo`). Designed for power users who want a 1-click shortcut to check signal diagnostics or force network modes like **5G Only (NR)** or **4G Only (LTE)**.

Vastly superior to bloated Play Store alternatives that plague your notification shade with tracking scripts and unskippable video ads.

---

## ✨ Features

* **Headless Architecture:** Has no user interface, zero layout overhead, and no launcher icon. It will not clutter your home screen or app drawer.
* **Featherweight Footprint:** Compiles to **under 100 KB** (approx. 50-80 KB depending on build optimizations).
* **Zero Background Drain:** Consumes absolute zero RAM or battery. The app only wakes up for a fraction of a second when you tap the tile, passes the intent to the system, and immediately terminates.
* **100% Secure & Private:** Contains no internet permissions, no telemetry, no analytics SDKs, and no advertisements. **Root is not required.**

---

## 🛠️ How It Works

The app utilizes the native Android `TileService` API. When you tap the Quick Settings tile, it programmatically collapses the status bar panel and fires a low-level explicit `Intent` directly targeting the phone's native telephony hardware configuration package:

```text
[User Taps Tile] ──> Collapse Notification Shade ──> Launch com.android.settings/.RadioInfo
