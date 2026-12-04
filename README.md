# AI Usage Widget

Android home screen widgets that track and display your real-time [Claude](https://claude.ai/) and [ChatGPT](https://chatgpt.com/) usage and remaining limits.
### Widget Previews
| Claude Widget | ChatGPT Widget |
| :---: | :---: |
| <img src="widget-claude-4x2.png" height="250"/> | <img src="widget-chatgpt-4x2.png" height="250"/> |

| All Accounts Card Widget | All Accounts List Widget |
| :---: | :---: |
| <img src="widget-all-accounts-4x4.png" height="400"/> | <img src="widget-all-accounts-list-4x4.png" height="400"/> |

## Features
- The **Usage** tab shows every signed-in account. Choose **Fit to screen · List** or **Fit to screen · Cards** in **Settings → Usage Tab Layout** to see all accounts without scrolling, using the corresponding All Accounts widget layout. Opening or returning to the app refreshes all signed-in accounts, the Usage tab, all home screen widgets and enabled quota notifications, regardless of which tab opens. **Settings → Refresh on App Open** turns this off (on by default). Usage also refreshes every minute while the tab stays open (adjustable in **Settings → Usage Tab Refresh**, including **No timed refresh**). Tap an entry to open that account, or turn that off in **Settings → Usage Tab Account Tap**.
- **Multiple Accounts**: Add more than one Claude or ChatGPT account (up to 10 each) with **+ Add account** on the Claude or ChatGPT tab, and give each a name like "Work" or "Personal". Each added account logs in with its own browser cookies, so it can use a different Google account than your first one. When you add a widget, you pick which account it shows; on Android 12 and later you can change it later by reconfiguring the widget. Each account has its own optional quota notification.
- The **All Accounts Card Widget** and **All Accounts List Widget** show every signed-in account at once, starting at **4x4**. The card widget gives each account its own card. The list widget stacks them all in one list, with each limit on a single line and evenly spaced. Its bars get taller when there are fewer accounts, and it can be shrunk to 4x2. Both rearrange to fit their size (larger or denser, one column or several), leave out Fable rows before they'd cut an account off, and sum up any accounts that still don't fit as "+N more". Tap an account to refresh (or open it, per the tap action setting), or the refresh button to refresh them all.
- **Real-Time Usage Tracking**: Displays your current Session limit usage and Weekly limit usage natively on your Android home screen, plus weekly Fable usage on the Claude widget when Claude reports it.
- **Responsive Widget Layouts**: Widgets start at **4x2**, the smallest supported size, and can be made larger. The layout adapts to the space the widget gets, switching to a more compact layout when it is tight.
- **Auto-Refresh Integration**: Configurable shared background sync (via Android `WorkManager`) updates both widgets and any enabled quota notifications every 15m, 30m, 1h, 2h, 4h, or can be set to "Never" for manual-only refreshes.
- **Instant Manual Refresh**: Tapping anywhere on the widget instantly triggers a one-shot sync and provides immediate "Refreshing..." visual feedback, including across Wi-Fi → mobile-data handoffs.
- **Ongoing Quota Notifications**: Optionally keep a quota notification for any account in the notification shade. Each shows session and weekly usage/reset text, includes the next reset time in its title, opens that account in the app when tapped, and has a separate **Refresh** action.
- **Smart Error Redirect**: If your session expires or encounters a network error, tapping the widget opens the app on that account so you can log back in.
- The **Settings** tab contains the auto-refresh interval, Usage tab layout, refresh and account tap options, shared widget tap action, refresh on app open, optional screen-on refresh, and the app log. Screen-on refresh is best-effort while Android keeps the app process alive and uses a two-minute cooldown after recent updates.
- **Error Log**: Open **Settings → View Log** to see recent refreshes, errors, and logins (newest first). You can copy it to share when reporting a problem.
- **Cloudflare & Google Auth Bypass**: Leverages a secure, in-app `WebView` for Google OAuth login. It dynamically extracts the required cookies (`cf_clearance`, `sessionKey`) and exact `User-Agent` to silently authenticate background API requests. Features a custom multi-window popup implementation to natively support Google Sign-In and smart session polling for instant login detection on Single Page Applications.

## Privacy & Security (Open Source)
Because this app requires you to log in to your Claude and/or ChatGPT account (which may have access to billing or private conversations), **security and trust are paramount.** 
- **100% Open Source:** The entire codebase is public. You are encouraged to audit the code (specifically `MainActivity.kt` and `UpdateWidgetWorker.kt`) to verify exactly how your credentials and cookies are handled.
- **No Third-Party Servers:** Your cookies and session data are stored **only** locally on your device using Android's private `SharedPreferences`. The app communicates *directly* with `claude.ai` and `chatgpt.com` to fetch your usage. It does not send your data, telemetry, or credentials anywhere else.

## Installation
For normal installs and upgrades, use the APK attached to a GitHub release. Releases from
1.0.9 onward use the same pinned signing key and install over each other normally.

A locally built **debug** APK uses the separate `dev.johngitdev.aiusagewidget.securitytest`
application ID and Android's debug key, so security tests can run beside an installed release
without changing its accounts or settings. To upgrade an installed release, build `assembleRelease`
with the same release keystore by setting
`RELEASE_STORE_FILE`, `RELEASE_STORE_PASSWORD`, `RELEASE_KEY_ALIAS`, and
`RELEASE_KEY_PASSWORD`. The build log prints whether release signing is enabled.

From 1.1.9, saved sessions are encrypted using a device-bound Android Keystore key. App data is
excluded from cloud backup and device transfers; a new phone or reinstall requires sign-in again.
Existing installations migrate their saved sessions during an ordinary upgrade. Google sign-in
still uses the embedded browser, with its compatibility and service-policy limitations.

To work on the source locally:
1. Clone this repository:
   ```bash
   git clone https://github.com/john-gitdev/AIUsageWidgetForAndroid.git
   ```
2. Open the project in **Android Studio**.

## Usage
1. Open the **AI Usage Widget** app from your app drawer.
2. Pick the **Claude** or **ChatGPT** tab and log in (or use Google OAuth) via the secure in-app browser.
3. Once you see the "Connected!" screen, your usage appears on the **Usage** tab. You can also go to your home screen and add the **Claude Widget** or **ChatGPT Widget**, or the **All Accounts Card Widget** or **All Accounts List Widget** to see every account at once.
4. To track another account, tap **+ Add account** on the Claude or ChatGPT tab and log in with it. **Rename** it on its tab so its widget and notification say which account they show. When a service has several accounts, adding its widget asks which one to show.
5. Use the **Settings** tab for shared refresh/log options. Account-specific notification options and service-specific display options remain on the Claude and ChatGPT tabs.

## Technical Notes
If you are interested in how the major technical hurdles were overcome (such as bypassing Cloudflare's bot protection, fixing Google OAuth WebView restrictions, or navigating Android's strict `RemoteViews` constraints), see the in-depth [Development Notes (notes.md)](notes.md) file.
