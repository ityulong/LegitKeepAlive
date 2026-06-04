# LegitKeepAlive Android Library v0.1.0 Design

## Goal

Turn LegitKeepAlive from a standalone Android demo into a reusable Android
library with a small sample application, then publish the first formal
`v0.1.0` release.

## Architecture

The repository will contain two Android modules:

- `keepalive-core`: the reusable Android library. It owns OEM configuration
  assets, configuration parsing, ROM rule selection, status checks, settings
  intent creation, and the public API.
- `app`: a sample application. It owns only presentation code and demonstrates
  how an external application integrates the library.

The public entry point is `LegitKeepAlive.create(context)`. Consumers use it to
retrieve recommendations, check a recommendation's current state when
supported, create a settings intent, or open the settings page.

## Public API

```kotlin
val keepAlive = LegitKeepAlive.create(context)
val recommendations = keepAlive.recommendations()
val enabled: Boolean? = keepAlive.isEnabled(recommendation)
val intent: Intent? = keepAlive.createSettingsIntent(recommendation)
val result: OpenSettingsResult = keepAlive.openSettings(context, recommendation)
```

`Boolean?` distinguishes an enabled/disabled setting from a setting that
cannot be checked programmatically. `OpenSettingsResult` distinguishes opened,
unsupported, and failed navigation attempts without throwing into consumer
code.

## Configuration

OEM JSON files move into the library under
`keepalive-core/src/main/assets/legitkeepalive/` to avoid asset-name collisions
in consuming applications. The library falls back to `default.json` when no
OEM-specific file exists.

Configuration IDs remain strings in the public model so adding new OEM rules
does not require a binary-breaking enum change.

## Publishing

The library uses `maven-publish` with:

- Group: `io.github.ityulong`
- Artifact: `legitkeepalive`
- Version: `0.1.0`

The release build produces a sources JAR and AAR. GitHub release `v0.1.0`
includes the release AAR, sample APK, SHA-256 checksums, integration
instructions, supported OEM coverage, and known limitations.

## Testing

Local unit tests cover:

- default rules when no version-specific match exists
- version-specific rules when a ROM version matches
- duplicate setting ID rejection
- invalid or empty settings intent rejection

The final verification command builds the library and sample, runs unit tests
and Android lint, and publishes the release artifact to Maven Local.

