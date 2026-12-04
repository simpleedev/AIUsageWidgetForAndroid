# Changelog

All notable changes to AI Usage Widget are documented here.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

Released APKs are attached to each [GitHub release](https://github.com/john-gitdev/AIUsageWidgetForAndroid/releases).

**From 1.0.9 on, releases install over each other normally.** They are signed with a
stable release key, so updating is just a matter of installing the new APK.

**Upgrading from 1.0.8 or earlier needs one uninstall.** Every release up to and
including 1.0.8 was debug-signed, and because each CI run generated a throwaway debug
key, *no two of those releases shared a certificate*. Android keys upgrades off the
signing certificate, so installing 1.0.9 over an older build fails until the old copy is
removed. Uninstalling clears app data, so you will need to sign in to Claude and ChatGPT
again — once.

## [1.3.2] - 2026-12-03

### Added
- **Settings → Refresh on App Open** (on by default). Opening or returning to the app refreshes
  every signed-in account, the Usage tab, all home screen widgets and enabled quota notifications,
  regardless of which tab opens. Screen rotation keeps an existing refresh rather than starting another.
- **Settings → Usage Tab Layout** offers scrolling cards, **Fit to screen · List** and
  **Fit to screen · Cards**. Fitted layouts keep every signed-in account and quota row visible,
  scaling to the available space without scrolling.

### Changed
- Opening the app requests a refresh even if quota was updated recently. A refresh already running or
  waiting to retry is allowed to finish. The Usage tab timer remains a separate setting; choose
  **No timed refresh** to disable that timer.
- The card widget is named **All Accounts Card Widget** to distinguish it from the list widget.
- The Usage tab account tap setting applies to both scrolling and fitted layouts.

## [1.3.1] - 2026-11-17

### Added
- **Settings → Usage Tab Card Tap.** Uncheck **Tap a card to open that account** to keep the Usage
  tab in place when you tap a card. The card's refresh button still works. On by default.

## [1.3.0] - 2026-11-17

### Added
- **Usage tab.** The app now opens on a Usage tab showing every signed-in account as the same
  card as its home screen widget. It refreshes when the app opens and every minute while the tab
  stays open; **Settings → Usage Tab Refresh** changes the interval (30 seconds to 5 minutes, or
  only when the app opens). Tap a card to open that account, or **Refresh** to refresh now.
- **Multiple accounts.** Add up to 10 Claude and 10 ChatGPT accounts with **+ Add account** on the
  Claude or ChatGPT tab, rename them ("Work", "Personal"), and remove the ones you no longer need.
  Each account has its own saved sign-in, readings and optional quota notification.
- Each added account logs in with its own browser cookies, so "Continue with Google" can use a
  different Google account instead of signing straight back into the first one, and its re-login
  keeps its own Google session. The first Claude and ChatGPT accounts still share one, as before.
  On devices whose Android System WebView is too old for separate cookies, every login starts
  signed out of Google once you have more than one account.
- When a service has more than one account, adding its widget asks which account to show, and the
  widget title names it (for example `Claude · Work`). On Android 12 and later, reconfigure a
  widget to change its account.
- **All Accounts widgets.** Two new widgets show every signed-in account at once, starting at 4x4:
  the **All Accounts Widget** with a card for each account, and the **All Accounts List Widget**
  with all of them in one evenly spaced list, each limit on a single line. The list's bars get
  taller when there are fewer accounts, and it can be shrunk to 4x2. Both rearrange to fit their
  size, drop Fable rows before they'd cut an account off, and show "+N more" for accounts that
  still don't fit. Accounts with a refresh problem say so ("Session expired — tap to log in",
  "Offline · 2:10 PM"), and readings stay up while refreshing.

### Changed
- Your existing Claude and ChatGPT sign-ins become each service's first account ("Account 1")
  with their readings, settings, notifications and widgets unchanged. Nothing needs to be redone.
- Tapping a widget or notification opens the app on the account it shows.

## [1.2.1] - 2026-11-09

### Fixed
- Claude weekly usage now reads the all-models limit independently of model-specific limits.

### Added
- The Claude widget and quota notification show weekly Fable usage when Claude reports it.

### Changed
- Session, Weekly and Fable are evenly spaced in the Claude widget, and Fable uses the same text
  and bar size as the rows above it.
- New Claude and ChatGPT widgets start at 4x2 and can't be shrunk below it. Widgets already on
  the home screen keep their current size.
- On Android 12 and later, the Claude widget picks its layout separately for portrait and
  landscape, so a 4x2 widget shows Fable in portrait instead of sizing everything for its much
  shorter landscape height.
- New README screenshots of the 4x2 Claude and ChatGPT widgets.

## [1.2.0] - 2026-11-02

### Changed
- **The `Updated` timestamp now sits under the widget title in the wide layout.** It used to share
  a line with the large `Claude` / `ChatGPT` title, and it got cut off when a 2x2 widget was wide
  enough to switch to the wide layout. It now has its own line, lined up with the title.

## [1.1.9] - 2026-10-05

### Security
- Encrypt saved Claude and ChatGPT sessions with AES-GCM and Android Keystore, migrating existing
  credentials only after a verified encrypted write. Damaged records and missing keys fail closed.
- Exclude app data, WebView sessions, and logs from cloud backups and device transfers.
- Disable release WebView debugging, mixed HTTP content, and local file/content access. Restrict
  login navigation and popups to explicit HTTPS authentication hosts.
- Remove the ChatGPT JavaScript token bridge and retrieve tokens through a fixed native session
  request. Credential-bearing native requests no longer follow redirects.
- Route widget refresh actions through a private receiver and reject stale refresh results after
  logout or re-login. Clear the logged-out service's quota readings.
- Remove raw HTTP error bodies, webpage console output, and exception details from diagnostics;
  clear logs from previous versions once on upgrade.
- Add unit and Android instrumentation tests; verify them before building signed APKs in CI.

## [1.1.8] - 2026-10-05

### Changed
- **Reset countdowns omit zero hours when less than an hour remains.** Claude session and
  weekly countdowns now show `Resets in 25m` instead of `Resets in 0h 25m`, matching ChatGPT.

## [1.1.7] - 2026-09-29

### Fixed
- **Claude fresh sessions no longer show `Unknown` just because `resets_at` is omitted.** If the
  Claude usage response explicitly contains a session limit at 0% used and weekly quota remains,
  the session row now shows `Ready` even when Claude does not provide a session reset timestamp.
- **The same explicit-window rule is used for ChatGPT.** A present 0%-used primary window is
  `Ready`; a genuinely absent/indeterminate session window is not silently treated as ready.
- **Notification reset time remains honest when the timestamp is missing.** If the widget is
  `Ready` but the service did not supply a reset timestamp, the notification's `Next Reset` value
  is `Unknown` rather than inventing a time.

## [1.1.6] - 2026-09-29

### Changed
- **Weekly exhaustion now controls the session reset display.** For both Claude and ChatGPT, when
  weekly usage reaches 100%, the session reset row mirrors the weekly reset countdown/timestamp
  instead of showing an otherwise-irrelevant session-window reset. This keeps both rows focused on
  the next reset that can actually restore usable quota.
- **`Ready` still applies only while weekly quota remains.** With weekly capacity available, a fresh
  0%-used session continues to show `Ready`; genuine `Unknown` and `Error` states remain unchanged.

## [1.1.5] - 2026-09-29

### Changed
- **Fresh unused session windows now show `Ready`.** For both Claude and ChatGPT, when session
  usage is 0%, weekly quota is still available, and the service supplied a valid session reset,
  the session reset row shows `Ready` instead of a countdown such as `Resets in 4h 59m`.
- **Unknown and error states stay explicit.** A missing or unparseable reset remains `Unknown`
  rather than being converted to `Ready`. Failed refreshes show `Error`, clear stale reset
  timestamps, and quota notifications show `Next Reset: Error` or `Next Reset: Unknown` instead
  of continuing to display an old reset time.

## [1.1.4] - 2026-09-28

### Changed
- **Quota notifications now show the next relevant reset in the title** instead of the last refresh time.
  If weekly quota is exhausted (100% used), the title shows the weekly reset; otherwise it shows
  the session reset. Same-day resets show only the local time, while later resets show the abbreviated weekday before the time (for example `Tue 3:45 PM`).
- **Reset timestamps are saved directly from each service response** so notification reset times remain
  exact instead of being reconstructed from relative strings such as `Resets in 4h 12m`. Enabled
  notifications automatically request one refresh after upgrading from older saved data.
- **Refresh when screen turns on uses a neutral gray checkmark** instead of the green checked state.

## [1.1.3] - 2026-09-28

### Added
- **Shared Settings tab.** The former Log tab is now a Settings tab containing the shared
  auto-refresh interval, widget tap action, screen-on refresh option, and the View Log button.
- **Optional refresh when the screen turns on.** When enabled, the app dynamically listens for
  screen-on events while Android keeps the app process alive and triggers the same one-shot refresh
  used by manual refresh. A two-minute cooldown avoids redundant wake refreshes after a recent
  successful update.

### Changed
- **Notification timestamps moved into the title**, for example
  `Claude Quota - Refreshed: 10:26 AM`.
- **Notification opt-ins are service-specific in the UI.** The Claude tab shows only the Claude
  ongoing-notification checkbox; the ChatGPT tab shows only the ChatGPT checkbox.
- **Tapping a quota notification now opens the app on that service's tab.** Refreshing remains an
  explicit **Refresh** notification action.
- **Auto refresh is now clearly shared by widgets and enabled notifications.** Both are updated by
  the same WorkManager refresh worker.

## [1.1.2] - 2026-09-28

### Changed
- **Ongoing notifications are now an explicit Settings opt-in.** The Settings screen shows
  separate Claude and ChatGPT checkboxes at the same time. Both default to off; unchecking one
  immediately removes that service's notification, and denying Android's notification permission
  leaves the checkbox off.
- **Manual GitHub Actions builds now upload the signed release APK as an artifact.** This gives
  test builds the same release signature as installed 1.0.9+ versions, avoiding Android's
  "package conflicts with an existing package" error caused by installing a locally debug-signed APK.

## [1.1.1] - 2026-09-28

### Added
- **Optional ongoing quota notifications for Claude and ChatGPT.** Each service has its own
  setting and its own low-priority notification showing the same session/weekly usage and
  reset information as the widget. Tapping the notification or its **Refresh** action runs
  a manual refresh. On Android versions that allow ongoing notifications to be swiped away,
  an enabled notification posts itself again after dismissal.

### Fixed
- **Manual refresh no longer gets stuck behind Android's network state after Wi-Fi → mobile
  handoff.** Manual taps now start the worker immediately and let the actual HTTP request use
  the current default network. Periodic work still requires a connected network. A real
  handoff failure still keeps the last readings and uses the existing retry/backoff path.

## [1.1.0] - 2026-09-22

### Changed
- **New app icon:** an hourglass with "AI" across it, on a navy background. The artwork
  is centered on the hourglass itself, so it sits in the middle of the launcher's circle or
  rounded-square mask; the old gauge icon rode low. Themed (monochrome) icons on Android 13+
  get a matching single-color hourglass.

### Fixed
- **Widgets no longer show "Error" when the connection drops for a moment**, such as
  moving from Wi-Fi to mobile data. Refreshes used to run with or without a connection, so
  a run that landed mid-handover failed with `UnknownHostException` and replaced the
  readings with "Error" until the next refresh. Now:
  - Refreshes wait for a working connection before they run.
  - If the server still can't be reached, the refresh is retried a few times with backoff
    (15 s, 30 s, 60 s).
  - After that, the widget keeps its last readings and shows `Offline · 5:35 PM` (the time
    those readings are from). "Error" appears only if there were no readings to keep.
  - Tapping refresh with no connection shows "Waiting for network..." and refreshes by
    itself once the connection is back. Repeated taps no longer queue up extra refreshes.
  - The log records retries as warnings, and gives up with an error after the last try.
- **ChatGPT no longer says "Session expired" when the connection drops while it's
  renewing its access token.** A network failure there is now handled like any other
  offline refresh.

## [1.0.9] - 2026-09-22

### Changed
- **Releases are signed with a stable release key**, so from this version on updates
  install over each other without uninstalling. Builds are now `assembleRelease` rather
  than `assembleDebug`, and CI verifies the signing certificate against a pinned
  fingerprint before publishing, so a lost or swapped keystore fails the build instead of
  shipping a release that silently orphans every install.
- **Application ID moved from `com.example.claudewidget` to `dev.johngitdev.aiusagewidget`.**
  `com.example.*` is a placeholder namespace that app stores reject. This was done in the
  same version as the signing change so that both would cost only the single uninstall
  that the signing change already required.

### Upgrading
Uninstall any earlier version first, then install this one. Your home screen widgets will
need to be added again, and you will need to log in to Claude and ChatGPT once more.
Updates after this one will not need any of that.

## [1.0.8] - 2026-09-22

### Added
- **In-app log.** Refresh results, HTTP errors (status plus the start of the error
  body, which reveals things like a Cloudflare challenge page) and login events are
  appended to `files/app_log.txt`, capped at 128 KB. Open it with **Log** in the tab
  bar to read it newest-first, with Copy and Clear. Cookies, tokens and the bodies of
  successful responses are never written to it.

### Changed
- **One login browser per service.** Claude and ChatGPT each get their own WebView,
  Google sign-in popup and login poller, tied to the service rather than to whichever
  tab is open. Switching tabs only changes which browser is visible, so a half-finished
  login is still there when you come back. Once a login is detected that browser loads
  `about:blank`, so the site's scripts stop running in the background.
- **"Log out completely" is now scoped to the current service.** The other service stays
  signed in, since its widget and tab read the session saved in preferences.
- Widgets open the app through `MainActivity.openTabIntent()`
  (`NEW_TASK | CLEAR_TOP | SINGLE_TOP`), so an already-running app switches tabs via
  `onNewIntent` instead of just coming to the front.

### Fixed
- **Re-login left the old ChatGPT session in place.** Deleting a `__Secure-` or `__Host-`
  prefixed cookie (such as `__Secure-next-auth.session-token`) requires the `Secure`
  attribute; without it the browser silently ignored the deletion. Expiry strings now
  include it.
- **Widgets opened the wrong tab.** The Claude widget never said which tab to open, and
  because it sent a plain launcher intent a running app simply came to the front.
- The success screen claimed "Connected!" even when the last refresh had failed. It now
  reports the failure, for example "Claude Session Expired".

## [1.0.7] - 2026-09-22

### Added
- **Show Usage As** setting — display how much you have used, or how much is left.
- Option to link **Show Usage As** across Claude and ChatGPT so both widgets match.

### Changed
- Refresh state is kept in sync between the app and its widgets.

> **Note on versioning.** An intermediate commit briefly set the version to `1.1.0`
> before it was walked back to `1.0.7`. That number was never tagged or released, so no
> build was ever published as 1.1.0. Both commits shared `versionCode` 10; only the
> 1.0.7 build shipped with it.

## [1.0.6] - 2026-09-21

### Added
- **ChatGPT widget**, alongside the existing Claude widget.
- Tabbed in-app UI to switch between the two services, each with its own login flow.

### Changed
- Project renamed to **AI Usage Widget** to reflect multi-service support.

## [1.0.5] - 2026-09-21

### Changed
- The Google session is cached on re-login, so signing back in is a single tap.

## [1.0.4] - 2026-09-12

### Fixed
- Google login now works by supporting multiple windows (the sign-in popup) and polling
  for the session cookie, which single-page apps do not surface synchronously.

### Added
- Privacy & Security section in the README.

## [1.0.3] - 2026-09-11

### Changed
- Revamped the 4x2 wide widget layout.

### Fixed
- Widget resize detection.

## [1.0.2] - 2026-09-11

### Changed
- Larger text throughout the widget; all widget text is now white.

## [1.0.1] - 2026-09-11

### Added
- Configurable widget tap action.

## [1.0] - 2026-09-11

Initial release.

[1.3.1]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.3.0...v1.3.1
[1.3.0]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.2.1...v1.3.0
[1.2.1]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.2.0...v1.2.1
[1.2.0]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.1.9...v1.2.0
[1.1.9]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.1.8...v1.1.9
[1.1.8]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.1.7...v1.1.8
[1.1.7]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.1.6...v1.1.7
[1.1.6]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.1.5...v1.1.6
[1.1.5]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.1.4...v1.1.5
[1.1.4]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.1.3...v1.1.4
[1.1.3]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.1.2...v1.1.3
[1.1.2]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.1.1...v1.1.2
[1.1.1]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.1.0...v1.1.1
[1.1.0]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.0.9...v1.1.0
[1.0.9]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.0.8...v1.0.9
[1.0.8]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.0.7...v1.0.8
[1.0.7]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.0.6...v1.0.7
[1.0.6]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.0.5...v1.0.6
[1.0.5]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.0.4...v1.0.5
[1.0.4]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.0.3...v1.0.4
[1.0.3]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.0.2...v1.0.3
[1.0.2]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.0.1...v1.0.2
[1.0.1]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/compare/v1.0...v1.0.1
[1.0]: https://github.com/john-gitdev/AIUsageWidgetForAndroid/releases/tag/v1.0
