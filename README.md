# LegitKeepAlive

An open-source Android toolkit for lawful background reliability on fragmented OEM ROMs.

`LegitKeepAlive` helps apps keep notifications, location updates, sync jobs, and scheduled work running more reliably on heavily customized Android systems without private APIs, process abuse, or undocumented keep-alive tricks.

本项目面向 Android 碎片化厂商生态，提供一套“合法保活”方案：通过检测厂商与系统版本、加载配置化规则、检查权限状态，并引导用户跳转到正确的系统设置页面，提升后台运行相关能力的可用性。

## Why This Project Exists

Android developers often hit the same production problem on OEM ROMs:

- background tasks are throttled aggressively
- notifications become unreliable
- location, sync, and scheduled work stop after the app is killed
- every vendor exposes different settings pages and permission models

Most workarounds in the wild rely on undocumented behavior or user-hostile hacks. `LegitKeepAlive` takes the opposite path:

- no private APIs
- no hidden background execution tricks
- no fake foreground abuse
- no bypass of platform policy

Instead, it provides a reusable compatibility layer that helps developers guide users to the right settings in a transparent and maintainable way.

## What It Does

- Detects OEM and relevant system version details.
- Loads JSON-based vendor rules from `assets/`.
- Matches the most appropriate settings flow for the current device.
- Checks the status of standard and OEM-specific permissions where possible.
- Deep-links users into the correct settings pages.
- Keeps the adaptation layer configuration-driven, so new vendors and ROM versions can be added without rewriting the whole app.

## Project Highlights

- Configuration-driven OEM support
- MVVM-based Android app structure
- Deep-link navigation to vendor settings pages
- Permission and status inspection helpers
- Extensible vendor adaptation model
- Public base for future issue triage and compatibility tooling

## Supported OEM Coverage

Current public support is documented in [docs/oem-support-matrix.md](docs/oem-support-matrix.md).

At the moment, the repository includes:

- Xiaomi / MIUI flows
- Honor / Magic OS flows
- Default Android fallback flows

## Repository Structure

```text
.
├── app/
│   ├── src/main/assets/           # OEM JSON rules
│   ├── src/main/java/com/ght/
│   │   ├── keepalive/             # UI, models, utils, adapters
│   │   └── repository/            # config loading and data access
│   └── src/main/res/              # layouts, strings, themes, drawables
├── docs/                          # support matrix and maintainer docs
├── gradle/                        # wrapper and version catalog
└── README.md
```

## How It Works

1. The app identifies the current OEM using `Build.MANUFACTURER`.
2. `SettingsRepository` loads the matching JSON file from `assets/`.
3. `MainViewModel` resolves version-specific entries when present.
4. `MainActivity` renders the checklist-style UI through `RecyclerView`.
5. `StatusCheckerRegistry` evaluates what is already enabled.
6. Clicking an item builds an `Intent` from the JSON rule and opens the target settings page.

## Tech Stack

- Kotlin + Android SDK
- MVVM
- AndroidX Lifecycle
- Kotlin Serialization
- XXPermissions
- Timber

Minimum SDK is currently `26`.

## Running The Demo

1. Open the project in Android Studio.
2. Sync Gradle dependencies.
3. Run the `app` module on a physical Android device.
4. Test on OEM devices when possible, because vendor behavior differs significantly from emulators.

## Integrating Into Your Own App

If you want to reuse the approach in another Android project:

1. Copy the core modules related to models, repository, utilities, status checking, and UI flow.
2. Copy the JSON files under `app/src/main/assets/`.
3. Wire your own entry page to a `ViewModel` similar to `MainViewModel`.
4. Extend `StatusCheckerRegistry` for any new permission or OEM-specific check.
5. Add or refine vendor JSON configs as new devices are reported.

## Adding A New OEM Or ROM Version

The intended workflow is:

1. Create or extend an OEM JSON file in `app/src/main/assets/`.
2. Add version-specific settings entries if the ROM changes navigation paths.
3. Add or update status-check logic when the setting can be programmatically verified.
4. Validate the navigation path on real hardware.
5. Document the result in [docs/oem-support-matrix.md](docs/oem-support-matrix.md).

## Maintainer Workflow

This repository is being shaped toward a real maintainer workflow for fragmented Android compatibility work:

- structured OEM bug reports
- reproducible device metadata collection
- config-driven vendor adaptation
- public compatibility tracking
- future automation for issue triage and config proposal review

To support that, the repo now includes:

- bug report templates tailored for OEM / ROM debugging
- feature request templates for new vendor support
- a pull request template for compatibility changes

## Roadmap

The current roadmap is documented in [docs/maintainer-roadmap.md](docs/maintainer-roadmap.md).

Near-term priorities:

- expand OEM coverage beyond Xiaomi and Honor
- improve version-specific rule matching
- strengthen status-check coverage
- collect reproducible device reports in a consistent format
- add maintainer automation around compatibility triage

## Contributing

Contributions are welcome, especially for:

- OEM-specific settings paths
- ROM version verification
- permission status checks
- documentation improvements
- issue reproduction details from real devices

Before opening a PR:

- confirm the device brand and ROM version
- include screenshots when a settings path changes
- describe whether the setting was only navigable or also programmatically checkable
- update the support matrix when behavior changes

## Filing Issues

When reporting a compatibility problem, please include:

- device brand and model
- Android version
- OEM ROM version
- target settings page or screenshot
- whether navigation failed, status detection failed, or both
- any relevant logs

Using the included GitHub issue template will make triage much faster.

## Open Source Status

This repository is public and maintained as an open-source compatibility toolkit intended to reduce repeated OEM adaptation work across Android teams.

## License

Licensed under the [Apache License 2.0](LICENSE).
