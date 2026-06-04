# Contributing

Contributions that improve real-device compatibility, correctness, tests, or documentation are welcome.

## Before Opening An Issue

Include:

- device manufacturer and model
- Android version and OEM ROM version
- the affected recommendation
- whether navigation, status detection, or both failed
- screenshots and relevant logs when available

Do not include private user data or propose techniques that bypass Android platform policy.

## Development

1. Create a focused branch.
2. Add or update tests for behavioral changes.
3. Update `docs/oem-support-matrix.md` when OEM coverage changes.
4. Run:

```bash
./gradlew clean test lint assembleRelease
```

## OEM Rule Changes

OEM rules live in `keepalive-core/src/main/assets/legitkeepalive/`.

- Prefer configuration changes over new OEM-specific code.
- Preserve the generic fallback behavior.
- Confirm settings components on real hardware where possible.
- Mark a recommendation as checkable only when its state can be determined reliably.
- Explain the validation device and ROM version in the pull request.

## Pull Requests

Keep pull requests focused and describe:

- the problem and affected devices
- the chosen implementation
- verification performed
- compatibility or API impact

By contributing, you agree that your contribution is licensed under the Apache License 2.0.
