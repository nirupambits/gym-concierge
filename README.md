# Gym Concierge

A single-user Android workout execution app. It holds one static training block -
a 4-day upper-body hypertrophy push/pull split - and runs it as a step-by-step
guide during the session: one exercise on screen at a time, animated line-art
pictogram, rest timer, and a queue you can skip forward and jump back through.

No backend, no account, no network dependency. Everything persists locally in
Room. The only outbound call is opening a tutorial search in your browser.

## Status

This is v1 of the PRD scope. What is built and what is not:

| PRD section | State |
|---|---|
| 2. Onboarding & plan generation | **Not built.** The plan is hardcoded in `data/plan/Plan.kt`. |
| 3. Data architecture | Built. Room schema for sessions + per-exercise logs. |
| 4. In-workout experience | Built. Day recognition, focus screen, pictogram, QR + tutorial link, rest timer, check-off. |
| 5. Queue management | Built. Skip-to-end, previous, jump-to, queue tray with statuses. |
| 6. Completion & analytics | Built. Duration, completion rate, total and average rest, 12-week heat map. |
| 7. Tech stack | Built as specified: Kotlin, Compose, MVVM, StateFlow, Room, forced dark, sideloadable debug APK. |

The generator in section 2 is the natural next increment. The data model already
separates `Exercise` from `TrainingDay`, so a generator only has to emit those.

## Getting the APK

The repo does not ship a prebuilt APK. Two ways to get one:

### Option A - GitHub Actions (no local toolchain needed)

Pushing to `main` triggers `.github/workflows/build.yml`, which builds a debug
APK on a GitHub runner. Go to the **Actions** tab, open the latest run, and
download the `gym-concierge-debug` artifact. Unzip it and you have the APK.

You can also trigger it manually from the Actions tab with **Run workflow**.

### Option B - Android Studio

1. Open the project folder in Android Studio (Ladybug or newer).
2. Let it sync. It will download the Gradle wrapper and the SDK components.
3. **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. The APK lands in `app/build/outputs/apk/debug/app-debug.apk`.

Or from the command line once the Android SDK is installed and `ANDROID_HOME`
is set:

```bash
./gradlew assembleDebug
```

### Sideloading

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Or copy the APK to the phone and open it. You will need to allow install from
unknown sources for whichever app you opened it with. The debug APK is signed
with the local debug keystore, which is fine for personal sideloading but cannot
be published to Play.

## Architecture

```
com.niru.gymconcierge
├── MainActivity.kt          route switching, no nav library
├── GymApp.kt                Application, owns the DB + repository
├── data/
│   ├── plan/Plan.kt         the static training block
│   ├── db/                  Room entities, DAO, database
│   └── repo/                repository over the DAO
├── pictogram/
│   ├── Shapes.kt            shape primitives on a 120x120 canvas
│   ├── Pictograms.kt        25 generated exercise diagrams
│   └── PictogramView.kt     Compose renderer + one-shot animation
├── ui/
│   ├── theme/               forced dark Material 3 palette
│   ├── screens/             Today, Session, Summary, History
│   └── vm/SessionViewModel  queue state machine + rest timer
└── util/Qr.kt               offline QR encoding, time formatting
```

**State.** One `SessionViewModel` holds the live queue in a `StateFlow`. The
queue is only written to Room at session end, in a single transaction - an
in-progress session that gets killed is simply not logged, which is the right
trade for a personal app.

**Pictograms.** Each diagram is a list of primitives with an optional start
pose. The renderer linearly interpolates between start and finish, so the
concentric plays once and freezes on the finish frame. Dashed strokes mark the
start position and stay put as a reference. Equipment that travels with the
hands (barbells, dumbbells, machine handles) sits in a `Grp` with its own offset.

**Tutorial links.** These are YouTube *search* URLs built from the exercise name,
not hardcoded video ids. Search URLs do not rot and nothing points at a video
that has not been vetted.

## Adjusting the plan

Everything lives in `data/plan/Plan.kt`. Sets, reps, rest seconds, day-of-week
mapping, and the pictogram key per exercise. Changing rest from 180 to 150
seconds is a one-line edit. The pictogram key must match a key in
`Pictograms.byKey` - the 25 available keys are the ones already referenced.

## Version pinning

`gradle/libs.versions.toml` pins AGP 8.5.2, Kotlin 2.0.21, KSP 2.0.21-1.0.28,
Compose BOM 2024.10.00, Room 2.6.1. If Android Studio flags a newer AGP, take
its upgrade suggestion - but bump Kotlin and KSP together, since KSP versions
are tied to a specific Kotlin release.

## License

MIT. Personal project.
