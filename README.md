# Maze Game — Lab 5 (Android, Java)

- **Course:** Introduction to Mobile Systems
- **Lab number:** 5
- **Student:** Duygu Toplu
- **Student ID:** 57206

**Description:** A maze game (Java) where the maze is a 2D integer grid and each room stores its open doors as a bitmask (1 left, 2 right, 4 up, 8 down), with bit 16 marking the start room. Four direction buttons turn green or grey to show the allowed one-way moves with boundary checks, so illegal moves cannot be made. Reaching the room with value 0 opens a result screen with Play again and Main menu, and a small map tracks the explored rooms.

## How it works

- The maze and the player live in one model class, [`MazeGame`](app/src/main/java/com/duygutoplu/lab5/MazeGame.java): the mandatory 4×4 example grid, a `Dir` enum carrying each direction's door bit and row/column delta, and `canGo`/`go` for movement.
- **Bits:** `LEFT=1, RIGHT=2, UP=4, DOWN=8`; the start marker `16` is masked off (`value & 15`) before any door check. The start room is `(1,0) = 28 = 16 + UP|DOWN`; the exit is `(1,2) = 0`.
- Doors are **one-way** (only the current room's bits matter) and out-of-grid moves are refused.
- Screens: `HomeActivity` (start) → `PlayActivity` (room, re-drawn each move) → `DoneActivity` (result). Player state survives rotation via `onSaveInstanceState`.

## Build &amp; run

```bash
./gradlew assembleDebug
# APK: app/build/outputs/apk/debug/app-debug.apk
```

compileSdk/targetSdk 36, minSdk 26, Java 11, AGP 8.11, Gradle 8.14.3. Only AndroidX AppCompat is used.
