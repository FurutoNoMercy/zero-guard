# Zero Guard — Android starter project

This is **source code**, not a ready-to-install APK.

## Included
- Basic dark-themed Zero Guard screen.
- Android VPN permission consent flow.
- User-selected file reading and SHA-256 hashing.

## Not implemented / important
- Network Protect is a **nonfunctional skeleton**: it does not tunnel, inspect, or block traffic. The service intentionally stops rather than presenting a fake protection status.
- File hashing is not malware detection. No threat-intelligence database or APK static analysis is included.
- There is no full-device protection, account login, password collection, or system-wide antivirus capability.

## Build
Open this folder in Android Studio (current stable), allow Gradle sync, then use **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
You may need to install Android SDK Platform 35 and a compatible JDK through Android Studio.

Package: `com.izcoo.zeroguard`
Minimum Android: 8.0 (API 26)

Before distributing, implement and test the VPN packet engine and foreground-service notification, verify current Android target-SDK requirements, and add a real scanner with a maintained threat database. Never describe this prototype as providing active network blocking or guaranteed malware detection.

## Build APK with GitHub Actions (no Android Studio required locally)

1. Create a GitHub repository and upload the contents of this folder to its `main` branch.
2. Open the repository's **Actions** tab. If prompted, enable Actions.
3. Select **Build Zero Guard APK** and click **Run workflow** (or wait for the first push build).
4. Open the completed workflow run, then download the **Zero-Guard-debug-apk** artifact.

The downloaded artifact is a debug APK for testing, not a Play Store release. This project is still a starter: the VPN service intentionally does not inspect/block traffic, and file hashing is not malware detection.
