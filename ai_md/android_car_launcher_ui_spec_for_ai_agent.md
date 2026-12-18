# Android Automotive Launcher — 1:1 Pixel-Perfect UI Spec for AI Agent

> **Target**: Android Automotive OS / Android Head Unit (`1920 × 1080 px`, 16:9 Landscape, `1dp = 1px` baseline at `mdpi/160dpi`).
> **Strict Rule**: Follow every measurement, color hex, opacity, corner radius, spacing, and constraint below **EXACTLY** for a 1:1 visual reproduction of the finalized mockup.

---

## 1. Non-Negotiable Visual Constraints (Do NOT violate)

1. **Top Status Bar**:
   - **NO battery icon** on the right side (only `5G`, `Bluetooth`, `Wi-Fi`).
   - Transparent overlay sitting directly on top of the full-bleed night highway wallpaper.
2. **Floating Widget Cards (4 Equal Columns)**:
   - In Card 4 (App Shortcuts `2×4` grid): **NO Chinese or English text labels below any icon**.
3. **Bottom Dock Bar**:
   - **NO steering wheel heating icon**.
   - **NO text labels under any icon** (ONLY keep `"A/C"` directly below `ac_fan.svg`, and the temperature numbers `L 22.0°C` / `R 22.5°C`).
   - Rightmost 4 icons MUST be **Option D**: `360° Camera`, `Bluetooth Phone`, `Quick Control Panel`, `Notification Center`.

---

## 2. Exact Canvas & Global Layout Dimensions (`1920 × 1080`)

| Region | Width | Height | Position / Margin |
| :--- | :--- | :--- | :--- |
| **Root Canvas** | `1920dp` | `1080dp` | Full-bleed background image (`ContentScale.Crop`) |
| **Top Status Bar** | `1920dp` | `64dp` | Anchored top, horizontal padding `32dp` |
| **Open Scenic Area** | `1920dp` | `660dp` | `Spacer(Modifier.weight(1f))` showing highway light trails |
| **Widget Card Row** | `1856dp` | `208dp` | Horizontal padding `32dp`, 4 cards, `16dp` gap between cards |
| **Gap (Cards → Dock)** | `1920dp` | `20dp` | Vertical spacer |
| **Bottom Dock Bar** | `1920dp` | `96dp` | Anchored bottom, full width, frosted dark glass |

*(Card width calculation: `(1920 - 32×2 - 16×3) / 4 = 452dp` per card)*

---

## 3. Design Tokens (Copy-Paste into `Theme.kt`)

```kotlin
object LauncherColors {
    // Surfaces & Glassmorphism
    val BackgroundFallback = Color(0xFF060B12)
    val CardSurface        = Color(0xB3161E29) // 70% alpha + 24dp blur
    val CardBorder         = Color(0x26FFFFFF) // 15% alpha, 1dp stroke
    val DockSurface        = Color(0xCC0D141D) // 80% alpha + 30dp blur
    val DockTopBorder      = Color(0x1FFFFFFF) // 12% alpha, 1dp top hairline
    val DockDivider        = Color(0x26FFFFFF) // 15% alpha, 1dp × 36dp vertical line
    val ChipSurface        = Color(0x33FFFFFF) // 20% alpha ("COMFORT" pill)

    // Typography Colors
    val TextPrimary        = Color(0xFFFFFFFF)
    val TextSecondary      = Color(0xFFA0AEC0)
    val TextMuted          = Color(0xFF718096)

    // Accents & Semantic
    val AccentBlue         = Color(0xFF2B8CFF) // Navigation route arrow
    val AccentCyan         = Color(0xFF00D2FF) // Media progress bar & waveform
    val AccentGreen        = Color(0xFF2ECC71) // EV range progress bar
    val SpeedLimitRed      = Color(0xFFE53935) // Speed limit sign ring
    val WeatherSunny       = Color(0xFFFFC107) // Sun icon
}

object LauncherDimens {
    val ScreenPaddingH     = 32.dp
    val StatusBarHeight    = 64.dp
    val CardRowHeight      = 208.dp
    val CardGap            = 16.dp
    val CardCornerRadius   = 24.dp
    val CardPadding        = 20.dp
    val CardsToDockGap     = 20.dp
    val DockHeight         = 96.dp
    val AppIconSize        = 56.dp
    val AppIconRadius      = 16.dp
    val DockIconSize       = 30.dp
}
```

### Typography Rules
- Use `fontFeatureSettings = "tnum"` (tabular numerals) for clock, speed, tire pressure, media timestamps, and temperatures.
- **Clock (`10:24`)**: `30sp`, `FontWeight.SemiBold`, `TextPrimary`
- **Speed (`68`) & Range (`520`)**: `40sp`, `FontWeight.Bold`, `TextPrimary`
- **Units (`km/h`, `km`)**: `14sp`, `FontWeight.Normal`, `TextSecondary`
- **Song Title / Temp (`22.0°C`)**: `22sp`, `FontWeight.Medium`, `TextPrimary`
- **Nav Instruction (`500m后右转`)**: `18sp`, `FontWeight.SemiBold`, `TextPrimary`
- **Secondary Labels (`Nova Echo`, `进入科技大道`, `FL 2.4`)**: `13sp–14sp`, `FontWeight.Normal`, `TextSecondary`

---

## 4. Exact Component Specs

### 4.1 Top Status Bar (`height = 64dp`, `paddingHorizontal = 32dp`)
- **Left Group** (`Row`, `Arrangement.spacedBy(16.dp)`, `Alignment.CenterVertically`):
  1. `Text("10:24")`
  2. `Icon(weather_sunny.svg, size = 22.dp, tint = Color.Unspecified)`
  3. `Text("24°C 晴 · 空气优 | 北京市", 16sp, TextPrimary)`
- **Right Group** (`Row`, `Arrangement.spacedBy(24.dp)`, `Alignment.CenterVertically`):
  1. `Icon(signal_5g.svg, size = 22.dp, tint = TextPrimary)`
  2. `Icon(bluetooth.svg, size = 22.dp, tint = TextPrimary)`
  3. `Icon(wifi.svg, size = 22.dp, tint = TextPrimary)`
  - *(No battery icon, no avatar, no volume icon)*

### 4.2 Floating Card Row (`4 × 452dp × 208dp`, `RoundedCornerShape(24.dp)`)

#### Card 1: Navigation Card
- **Background**: Dark vector map tile with blue route polyline (`AccentBlue`).
- **Top-Left**: `Row` containing `68` (`40sp Bold`) + `km/h` (`13sp`), followed `12dp` right by a `38dp` circular speed limit badge (white fill, `3dp` `SpeedLimitRed` stroke, black text `80` `16sp Bold`).
- **Bottom-Left**: `Row` containing `turn_right.svg` (`28dp`, white) + `Column`:
  - `"500m后右转"` (`18sp Bold`, white)
  - `"进入科技大道"` (`14sp`, `TextSecondary`)
  - `"10:48 · 12km"` (`13sp`, `TextMuted`)

#### Card 2: Media Player Card (`padding = 20dp`)
- **Top Row**:
  - Album art: `72×72dp`, `RoundedCornerShape(12.dp)`
  - Spacer `16dp`
  - `Column`: `"City Lights - Horizon"` (`18sp SemiBold`, maxLines=1) + `"Nova Echo"` (`14sp`, `TextSecondary`)
- **Middle Section**:
  - Progress bar: height `4dp`, track `0x33FFFFFF`, active `AccentCyan`, circular thumb `12dp`.
  - Timestamps row below bar: `"02:14"` (start) and `"03:45"` (end), `12sp`, `TextSecondary`.
- **Bottom Row** (`Arrangement.SpaceBetween`, `Alignment.CenterVertically`):
  - Left controls (`spacedBy(24.dp)`): `media_prev.svg`, `media_pause.svg`, `media_next.svg` (`26dp`, white).
  - Right visualizer: `waveform.svg` (`48×24dp`, `AccentCyan`).

#### Card 3: Vehicle Status Card (`padding = 20dp`)
- **Left Column** (`weight(0.42f)`):
  - `"续航"` (`13sp`, `TextSecondary`)
  - `Row`: `"520"` (`38sp Bold`) + `"km"` (`15sp`, `TextSecondary`)
  - Horizontal bar: height `6dp`, width `120dp`, `AccentGreen` fill, pill ends (`CircleShape`)
  - Spacer `16dp`
  - Mode chip: `"COMFORT"` (`12sp Medium`, `TextPrimary`), padding `h=14dp, v=6dp`, `ChipSurface`, `RoundedCornerShape(12.dp)`
- **Right Area** (`weight(0.58f)`):
  - Top-down wireframe car silhouette centered vertically.
  - 4 Tire pressure labels around car: `FL 2.4`, `FR 2.4`, `RL 2.5`, `RR 2.5` (`13sp`, `TextSecondary` label, `15sp SemiBold` `TextPrimary` value).

#### Card 4: App Shortcuts Card (`padding = 20dp`)
- **Layout**: `2 rows × 4 columns`, evenly distributed (`Arrangement.SpaceBetween` both horizontally and vertically).
- **Icon spec**: `56×56dp`, full color SVG, **NO text title underneath**.
  - Row 1: `amap_nav.svg`, `music_netease.svg`, `phone.svg`, `car_settings.svg`
  - Row 2: `video_play.svg`, `dashcam.svg`, `app_store.svg`, `voice_assistant.svg`

### 4.3 Bottom Dock Bar (`height = 96dp`, `DockSurface`)
3 horizontal zones separated by `1dp × 36dp` vertical `DockDivider` lines:

1. **Left Zone (Navigation)** — `width = 240dp`, evenly spaced:
   - `home.svg` (`32dp`, white `#FFFFFF`)
   - `all_apps.svg` (`32dp`, white 80%)
2. **Center Zone (Climate / HVAC)** — `weight(1f)`, evenly spaced:
   - Driver Temp: `L` (`TextSecondary`) `22.0°C` (`24sp Medium`, white) `>` (`TextSecondary`)
   - Fan / A/C: `Column` centered → `ac_fan.svg` (`28dp`, white) + `"A/C"` (`11sp`, `TextSecondary`)
   - `air_recirculation.svg` (`28dp`, white)
   - `defrost_front.svg` (`28dp`, white)
   - `defrost_rear.svg` (`28dp`, white)
   - Passenger Temp: `R` (`TextSecondary`) `22.5°C` (`24sp Medium`, white) `>` (`TextSecondary`)
3. **Right Zone (Option D: All-Rounder Utility)** — `width = 360dp`, evenly spaced:
   - `camera_360.svg` (`30dp`, white)
   - `bluetooth_phone.svg` (`30dp`, white)
   - `quick_control.svg` (`30dp`, white)
   - `notifications.svg` (`30dp`, white)

---

## 5. Exact SVG Asset Mapping (`android_auto_launcher_icons_svg.zip`)

Map all 27 SVGs from the ZIP archive to `res/drawable/` (convert via Android Studio Vector Asset or `svg2android`):

| Zone | ZIP Path | Size (`dp`) | Tint |
| :--- | :--- | :--- | :--- |
| Status Bar | `status_bar/weather_sunny.svg` | `22dp` | Original (`#FFC107`) |
| Status Bar | `status_bar/signal_5g.svg` | `22dp` | `#FFFFFF` |
| Status Bar | `status_bar/bluetooth.svg` | `22dp` | `#FFFFFF` |
| Status Bar | `status_bar/wifi.svg` | `22dp` | `#FFFFFF` |
| Nav Card | `media_nav/turn_right.svg` | `28dp` | `#FFFFFF` |
| Media Card | `media_nav/media_prev.svg` | `26dp` | `#FFFFFF` |
| Media Card | `media_nav/media_pause.svg` | `26dp` | `#FFFFFF` |
| Media Card | `media_nav/media_next.svg` | `26dp` | `#FFFFFF` |
| Media Card | `media_nav/waveform.svg` | `48×24dp` | Original (`#00D2FF`) |
| App Grid | `app_icons/amap_nav.svg` | `56dp` | None (Full Color) |
| App Grid | `app_icons/music_netease.svg` | `56dp` | None (Full Color) |
| App Grid | `app_icons/phone.svg` | `56dp` | None (Full Color) |
| App Grid | `app_icons/car_settings.svg` | `56dp` | None (Full Color) |
| App Grid | `app_icons/video_play.svg` | `56dp` | None (Full Color) |
| App Grid | `app_icons/dashcam.svg` | `56dp` | None (Full Color) |
| App Grid | `app_icons/app_store.svg` | `56dp` | None (Full Color) |
| App Grid | `app_icons/voice_assistant.svg` | `56dp` | None (Full Color) |
| Dock Bar | `dock/home.svg` | `32dp` | `#FFFFFF` |
| Dock Bar | `dock/all_apps.svg` | `32dp` | `#CCFFFFFF` |
| Dock Bar | `dock/ac_fan.svg` | `28dp` | `#FFFFFF` |
| Dock Bar | `dock/air_recirculation.svg` | `28dp` | `#FFFFFF` |
| Dock Bar | `dock/defrost_front.svg` | `28dp` | `#FFFFFF` |
| Dock Bar | `dock/defrost_rear.svg` | `28dp` | `#FFFFFF` |
| Dock Bar | `dock/camera_360.svg` | `30dp` | `#FFFFFF` |
| Dock Bar | `dock/bluetooth_phone.svg` | `30dp` | `#FFFFFF` |
| Dock Bar | `dock/quick_control.svg` | `30dp` | `#FFFFFF` |
| Dock Bar | `dock/notifications.svg` | `30dp` | `#FFFFFF` |

---

## 6. Copy-Paste Prompt for Your AI Coding Agent

```text
You are a senior Android Automotive Jetpack Compose engineer.
Implement the Home Screen UI strictly 1:1 according to `android_car_launcher_ui_spec.md` for a 1920x1080 landscape screen.

Requirements:
1. Use the exact Color hex values, opacity, corner radii, padding, and dimensions defined in Sections 2 & 3.
2. Strictly enforce Section 1 constraints: NO battery icon in top status bar, NO steering wheel heating icon, NO text labels under any icons (except "A/C" under ac_fan.svg).
3. Render the frosted glass effect on the 4 floating cards (208dp height) and bottom dock bar (96dp height) with 1dp hairline borders.
4. Load all 27 icons from the exact names in Section 5 (assuming they are converted to VectorDrawables in res/drawable/).
5. Use tabular numerals ("tnum") for clock, speed, tire pressure, timestamps, and temperatures.
```