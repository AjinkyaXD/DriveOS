# DashboardMK-3 — 0.9.0-gestures

## Included
- Orientation selector surfaced at the top of Settings: Left Landscape, Right Landscape, Portrait.
- GPS course-over-ground compass; removed magnetic rotation-vector heading.
- GPS heading is blank below 5 km/h rather than retaining a stale direction.
- RIDE-only touch gestures: left/right track navigation, up/down volume, double-tap play/pause, long-press previous track.
- RIDE-only proximity gestures: short palm cover/uncover toggles playback; sustained cover skips to the next track.
- Independent Settings toggles for touch and proximity gestures.
- Existing app ID, Room v2 database and music service retained.

## Not included
- Call accept/reject gestures (future scope).
- Double-cover gesture.

## Important test note
This source update has not been built with Gradle or tested on a physical Android device in the authoring environment. Test orientation switching, Fuel portrait override/restoration, child widget touch interactions and proximity sensor timing on the target phone before relying on it while riding.
