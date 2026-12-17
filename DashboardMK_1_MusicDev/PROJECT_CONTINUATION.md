# DashboardMK_1 continuation — Step 5.1 refinement

## Release identity
- Parent baseline: supplied Step 5 Music project (`0.7.0-music`).
- This is an in-place update of the existing Step 5 development installation.
- Application ID remains `com.mk.dashboardmk1.musicdev` (unchanged).
- Version is `0.7.1-refinement`, versionCode 2.
- The stable Step 4 application (`com.mk.dashboardmk1`) remains separate and untouched.
- Room remains at database version 2. No migration or schema change was needed.

## Refinements
- Fixed orientation preference in Settings: Landscape default or Portrait; no sensor/auto-rotate mode. Fuel route always forces portrait. Ride screen no longer overrides the app-level setting with sensor-landscape orientation.
- GPS speed correction and filtering are unchanged.
- Music library widget no longer truncates to 30 tracks.
- Music source folders can be selected using Android's Storage Access Framework folder picker. Multiple selected folders are persisted in DataStore. Selecting folders filters MediaStore results by relative path; with no folders selected, the existing `IS_MUSIC` filter is retained.
- Music library screen and widget highlight the current Media3 media item. A shared refresh signal updates the widget after permission grant/manual refresh.
- Analogue speedometer uses a fixed 0–200 km/h scale, with zero at 6 o'clock and the upper endpoint at approximately 2 o'clock. Integrated E/F sub-gauge uses a bounded 0–100% needle sweep and clearer markings.
- Fuel bar uses green for normal, amber for low, and red for critical fuel.

## Device test checklist
1. Open in Android Studio, sync Gradle and run `./gradlew test` (if wrapper scripts are present; otherwise use Android Studio's Gradle test task).
2. Install over the existing `com.mk.dashboardmk1.musicdev` app using the same signing key. Do not uninstall first unless app data has been backed up.
3. In Settings, switch between Landscape and Portrait; verify it stays fixed despite auto-rotate and phone tilt.
4. Open Fuel; verify it is portrait. Leave Fuel and verify the selected orientation is restored.
5. Grant audio permission, add one or more folders (e.g. Internal Storage/Download/Songs), refresh and verify all eligible songs in those folders appear.
6. Verify voice/call recordings outside selected folders are excluded; test subfolders and multiple folder sources.
7. Add the Music Library widget, play different tracks, and verify the current track highlight follows playback. Verify libraries larger than 30 tracks are not truncated.
8. Verify analogue gauge zero at 6 o'clock, 200 at the upper-right endpoint, E/F labels and fuel needle bounds.
9. Verify fuel bar green/amber/red transitions.
10. Recheck background playback, notification controls and the existing Step 4 fuel/odometer records.

## Verification limitation
No Android SDK or Gradle build environment is available in the authoring sandbox. XML validation and Kotlin parser-level syntax checks were performed, but a real Android Gradle build and device tests must still be completed in Android Studio.


## Step 6 — Sensor extras (0.8.0-sensors)
- Added a Compass dashboard widget using Android TYPE_ROTATION_VECTOR; it does not depend on GPS movement. It reports device heading and may be affected by magnetic interference.
- Added fixed Landscape left, Landscape right, and Portrait options. Fuel remains portrait-only. Existing stored `LANDSCAPE` values are interpreted as Landscape left; no Room migration.
- Other sensor widgets and gesture controls are intentionally deferred to Step 6.1 / Step 7.
- Validation limitation: this environment has no Android SDK/Gradle installation, so Android Studio sync/build and on-device compass/orientation checks are required.

## Step 6.1 — Gesture controls and GPS heading (0.9.0-gestures)

- Version bumped to `versionCode 4`, `versionName 0.9.0-gestures`; application ID unchanged (`com.mk.dashboardmk1.musicdev`). Room remains unchanged (v2); no database migration.
- Moved Display/orientation controls to the top of Settings so the orientation selector is immediately visible instead of being buried below the long settings list. Existing DataStore values and left/right/portrait selection retained; Fuel continues to force portrait in navigation.
- Removed rotation-vector/magnetic sensor dependency from the compass widget. The saved `compass` widget ID remains valid and now renders GPS course-over-ground from the existing live heading field. Heading is cleared below 5 km/h so it does not misleadingly show a stale direction while stopped.
- Added persisted DataStore toggles for touch gestures and proximity/palm gestures (both enabled by default; no Room change).
- Touch gestures are installed only on the RIDE dashboard surface: swipe left/right = next/previous track; swipe up/down = volume up/down; double-tap = play/pause; long-press = previous track. They are disabled when the RIDE overlay is open and are attached at the parent surface so child widgets that consume their own touch input (library, buttons, sliders and controls) retain their interactions.
- Added proximity-sensor Air Gestures while RIDE is started and its overlay is closed: short cover/uncover (80–649 ms) = play/pause; continuous cover (650 ms) = next track. No double-cover action. Listener unregisters when RIDE stops, the feature is disabled, or the overlay opens. A 900 ms cooldown reduces repeated triggers. No pocket-mode logic and no call control.
- Gesture settings are visible in Settings and independently enable/disable touch and air gestures.
- Call accept/reject remains future scope.

### Verification status / known limitations
- Source and manifest were inspected; Room schema and application ID are unchanged; version metadata and DataStore keys were checked statically.
- This environment cannot run an Android Gradle build: the supplied project ZIP does not contain `gradlew` / `gradle-wrapper.jar`, and no system Gradle executable is installed. No Android SDK/device is available here. Therefore this update is **not build-verified or device-tested**.
- Proximity gesture timings are initial values and must be tested on the target phone. If the proximity sensor reports only coarse near/far values or has unusual debounce behaviour, tune the 650 ms threshold and cooldown after a real-device test.
- Touch gesture routing relies on Compose child controls consuming their pointer events; verify with the song library, sliders and all interactive widgets on device.
- Orientation controls were moved to the top of Settings because the existing selector was already wired to DataStore and the navigation host, but runtime rotation and Fuel return behaviour still require device verification.
