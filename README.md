# Metrics Collector BOS1

Safe Kotlin/Android laboratory implementation. The app has no launcher UI, schedules a background WorkManager job, dynamically loads a pinned DEX payload when configured, collects non-sensitive system information, and uploads JSON to a local FTPS server.

## Safety and Android limitations

This repository intentionally does **not** implement covert collection of SMS, call logs, photos, contacts, or synchronized accounts. On current Android releases these datasets require dangerous permissions, default app roles, user-visible consent flows, scoped storage access, or privileged/system-app capabilities. A lab report should describe these platform restrictions instead of bypassing them.

## Build in Android Studio

Open this directory in Android Studio and run the `app` configuration. Configure `BuildConfig.DEX_URL` and `BuildConfig.DEX_SHA256` in `app/build.gradle.kts` after building your own harmless payload.

## Local FTPS server

```bash
python3 -m venv .venv
. .venv/bin/activate
pip install pyftpdlib
openssl req -new -x509 -days 365 -nodes -out server/cert.pem -keyout server/cert.pem -subj "/CN=localhost"
python server/ftps_server.py
```

Android emulator reaches the host machine as `10.0.2.2`, which is already used by the app defaults.
