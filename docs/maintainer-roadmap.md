# Maintainer Roadmap

This roadmap focuses on turning `LegitKeepAlive` into a stronger public maintenance project for Android OEM compatibility work.

## Near Term

- Expand support beyond Xiaomi and Honor.
- Add clearer version-specific matching for vendor settings changes.
- Improve status-check coverage for OEM-specific permissions.
- Standardize bug reports around device model, ROM version, screenshots, and logs.

## Mid Term

- Build a public compatibility matrix backed by issue reports and verification notes.
- Add maintainer tooling for grouping similar OEM issues.
- Propose JSON rule candidates faster for unsupported vendors and ROM versions.
- Improve documentation for embedding the toolkit into existing Android apps.

## Longer Term

- Add release notes centered on compatibility changes.
- Provide sample datasets for OEM issue reproduction.
- Build safer automation around issue triage, documentation drafting, and support-matrix updates.

## Non-Goals

This project does not aim to:

- bypass Android platform policy
- use private or hidden APIs
- keep apps alive through abusive or deceptive background techniques
- replace proper Android background architecture
