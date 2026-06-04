# LegitKeepAlive Android Library v0.1.0 Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build a reusable `keepalive-core` Android library, retain `app` as a
sample consumer, and publish release-ready `v0.1.0` artifacts.

**Architecture:** Move OEM rules and non-UI behavior into a library with one
public facade. Keep the sample dependent only on the public API. Publish the
release variant through Maven Publish and attach built artifacts to GitHub.

**Tech Stack:** Kotlin, Android SDK, Kotlin Serialization, Gradle Kotlin DSL,
Maven Publish, JUnit 4, GitHub Releases.

---

### Task 1: Add the library module and rule-resolution tests

**Files:**
- Create: `keepalive-core/build.gradle.kts`
- Create: `keepalive-core/src/main/AndroidManifest.xml`
- Create: `keepalive-core/src/test/java/io/github/ityulong/legitkeepalive/internal/RuleResolverTest.kt`
- Modify: `settings.gradle.kts`
- Modify: `build.gradle.kts`
- Modify: `gradle/libs.versions.toml`

- [ ] Add the Android Library, Kotlin serialization, and Maven Publish plugin
  configuration.
- [ ] Write tests that require version matching, fallback behavior, duplicate
  ID validation, and valid navigation instructions.
- [ ] Run `./gradlew :keepalive-core:testDebugUnitTest` and confirm the tests
  fail because the internal resolver and models do not exist.

### Task 2: Implement the reusable core and public API

**Files:**
- Create: `keepalive-core/src/main/java/io/github/ityulong/legitkeepalive/LegitKeepAlive.kt`
- Create: `keepalive-core/src/main/java/io/github/ityulong/legitkeepalive/KeepAliveRecommendation.kt`
- Create: `keepalive-core/src/main/java/io/github/ityulong/legitkeepalive/OpenSettingsResult.kt`
- Create: `keepalive-core/src/main/java/io/github/ityulong/legitkeepalive/internal/ConfigModels.kt`
- Create: `keepalive-core/src/main/java/io/github/ityulong/legitkeepalive/internal/RuleResolver.kt`
- Create: `keepalive-core/src/main/java/io/github/ityulong/legitkeepalive/internal/SettingsRepository.kt`
- Create: `keepalive-core/src/main/java/io/github/ityulong/legitkeepalive/internal/StatusChecker.kt`
- Create: `keepalive-core/src/main/java/io/github/ityulong/legitkeepalive/internal/SettingsIntentFactory.kt`
- Create: `keepalive-core/src/main/java/io/github/ityulong/legitkeepalive/internal/SystemPropertyReader.kt`
- Move: `app/src/main/assets/*.json` to `keepalive-core/src/main/assets/legitkeepalive/`

- [ ] Implement the minimum internal models and resolver required by the tests.
- [ ] Run `./gradlew :keepalive-core:testDebugUnitTest` and confirm the resolver
  tests pass.
- [ ] Implement the Android-facing facade, status checks, repository, and
  settings navigation.

### Task 3: Convert the app into a public-API sample

**Files:**
- Modify: `app/build.gradle.kts`
- Modify: `app/src/main/java/com/ght/keepalive/MainActivity.kt`
- Modify: `app/src/main/java/com/ght/keepalive/adapt/KeepAliveAdapter.kt`
- Modify: `app/src/main/AndroidManifest.xml`
- Delete: app-only copies of core models, repository, status helpers, and
  permission sample code.

- [ ] Make `app` depend on `project(":keepalive-core")`.
- [ ] Replace all internal implementation usage with `LegitKeepAlive` public
  API calls.
- [ ] Remove dependencies and files no longer needed by the sample.
- [ ] Run `./gradlew :app:assembleDebug` and confirm the sample builds.

### Task 4: Add release documentation and automation

**Files:**
- Modify: `README.md`
- Create: `CHANGELOG.md`
- Create: `CONTRIBUTING.md`
- Create: `.github/workflows/android.yml`
- Create: `docs/releases/v0.1.0.md`

- [ ] Document Gradle/JitPack integration and public API usage.
- [ ] Document supported OEM coverage and known limitations.
- [ ] Add CI for tests, lint, and release builds.
- [ ] Add `v0.1.0` release notes and changelog.

### Task 5: Verify and publish

- [ ] Run:
  `./gradlew clean test lint assembleRelease publishReleasePublicationToMavenLocal`
- [ ] Confirm the AAR, sources JAR, sample APK, and Maven Local publication
  exist.
- [ ] Generate SHA-256 checksum files for the AAR and sample APK.
- [ ] Commit and push the release changes.
- [ ] Create tag and GitHub Release `v0.1.0` with release notes and artifacts.

