# pickup-compose-app

A small Compose app that walks a guardian through pick, check and result, with the state held in one ViewModel.

Still being filled in. The roadmap below is what I intend to do next.

## Recipes

### 1. Run it

- [ ] The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`.
- [ ] Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`.
- [ ] Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
- [ ] Run it on a real arm64 phone. The emulator camera is not good enough for liveness.
- [ ] Pick a photo of someone already enrolled (enrol with the gallery project first, or add records another way).

### 2. Change the threshold

Edit `Policy.kt`. The match limit is 0.85 and liveness is 0.60. Move them in small steps and re-test with the same photos each time.

### 3. Adapt it to your own guardian flow

Staff at the gate scan whoever arrives to collect a child and see whether they are on the approved list. Change the strings and the decision callback; the engine calls stay the same. A false accept here is the expensive mistake, so the threshold is deliberately high and any doubt goes to a staff member.

### 4. Hook it up to something

The decision comes back as plain Kotlin, so wiring it to a door, a server or another screen is a few lines. For a complete verification service with documents, see https://github.com/faceonlive/idv-agent.

## Credit

The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.
