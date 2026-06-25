# Notes for the laboratory report

The application is intentionally implemented as a safe laboratory collector rather than covert spyware.

## Implemented

- Kotlin Android application without a launcher activity.
- Periodic background execution through WorkManager with a network connectivity constraint.
- Rescheduling after device reboot through `BOOT_COMPLETED`.
- FTPS upload to a local server using explicit TLS and protected data channel.
- Dynamic DEX loading through `DexClassLoader` with SHA-256 pinning and a built-in safe fallback.
- Collection of non-sensitive system information: model, manufacturer, Android version, SDK level, and installed package names.

## Not implemented and why

- SMS and call logs: current Android versions restrict these permissions to apps that satisfy default SMS/phone roles or pass strict user-visible permission review.
- Photos and photo contents: scoped storage and the system photo picker are designed around explicit user selection rather than silent full-device access.
- Contacts and synchronized accounts: these require dangerous permissions and user consent; account visibility is also restricted by account type and authenticator policy.
- Reliable hidden background execution at all times: Android applies Doze, App Standby, background execution limits, and OEM battery policies. WorkManager is the supported API for deferrable periodic work, but it does not guarantee exact timing.
