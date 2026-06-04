# OEM Support Matrix

This matrix documents the current public compatibility coverage in `LegitKeepAlive`.

| OEM | ROM / System | Coverage Status | Notes |
| --- | --- | --- | --- |
| Xiaomi | MIUI 12 | Implemented | Includes OEM-specific navigation rules and helper logic. |
| Honor | Magic OS 9.x | Implemented | Includes OEM-specific navigation rules and helper logic. |
| Generic Android | Default fallback | Implemented | Used when no vendor-specific configuration is available. |

## Coverage Definitions

- `Implemented`: repository contains explicit JSON rules and code paths.
- `Partial`: some flows work, but more verification is needed.
- `Planned`: not yet implemented, tracked for future work.

## Validation Expectations

For each supported OEM, maintainers should verify:

- the settings page can still be opened on a real device
- labels and descriptions remain accurate
- status checks still reflect actual system state
- screenshots or issue reports exist when behavior changes

## Candidate OEMs For Expansion

The following vendors are strong candidates for future support:

- Huawei
- OPPO
- vivo
- Samsung
- OnePlus
- Meizu

## How To Update This Matrix

When adding or changing support:

1. update the corresponding JSON under `keepalive-core/src/main/assets/legitkeepalive/`
2. update any status-check helper logic if needed
3. validate on real hardware where possible
4. update this matrix with the latest status and notes
